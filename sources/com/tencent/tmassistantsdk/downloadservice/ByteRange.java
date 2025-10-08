package com.tencent.tmassistantsdk.downloadservice;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class ByteRange {
    protected static final String BYTES_UNIT = "bytes";
    protected static final String INVALID_RANGE_HEADER_REGEX = "((?:\\s*,\\s*(?:\\d*)-(?:\\d*))*)";
    protected static final String UNIT_REGEX = "([^=\\s]+)";
    protected static final String VALID_CONTENT_RANGE_HEADER_REGEX = "bytes\\s+(\\d+)-(\\d+)/(\\d+)";
    protected static final String VALID_RANGE_HEADER_REGEX = "([^=\\s]+)\\s*=\\s*(\\d*)\\s*-\\s*(\\d*)";
    protected final Long end;
    protected final long start;
    protected static final Pattern RANGE_HEADER_PATTERN = Pattern.compile("^\\s*([^=\\s]+)\\s*=\\s*(\\d*)\\s*-\\s*(\\d*)((?:\\s*,\\s*(?:\\d*)-(?:\\d*))*)\\s*$");
    protected static final Pattern CONTENT_RANGE_HEADER_PATTERN = Pattern.compile("^\\s*bytes\\s+(\\d+)-(\\d+)/(\\d+)\\s*$");

    public ByteRange(long j16) {
        this(j16, (Long) null);
    }

    public static long getTotalSize(String str) {
        int iIndexOf = str.indexOf("/");
        if (iIndexOf != -1) {
            return x8.E1(str.substring(iIndexOf + 1));
        }
        throw new Resources.NotFoundException();
    }

    public static ByteRange parseContentRange(String str) throws Throwable {
        Matcher matcher = CONTENT_RANGE_HEADER_PATTERN.matcher(str);
        if (matcher.matches()) {
            return new ByteRange(x8.E1(matcher.group(1)), x8.E1(matcher.group(2)));
        }
        throw new Throwable("Invalid content-range format: " + str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ByteRange)) {
            return false;
        }
        ByteRange byteRange = (ByteRange) obj;
        if (this.start != byteRange.getStart() || hasEnd() != byteRange.hasEnd()) {
            return false;
        }
        if (hasEnd()) {
            return this.end.equals(Long.valueOf(byteRange.getEnd()));
        }
        return true;
    }

    public long getEnd() {
        if (hasEnd()) {
            return this.end.longValue();
        }
        throw new IllegalStateException("Byte-range does not have end.  Check hasEnd() before use");
    }

    public long getStart() {
        return this.start;
    }

    public boolean hasEnd() {
        return this.end != null;
    }

    public int hashCode() {
        int iHashCode = 629 + Long.valueOf(this.start).hashCode();
        Long l16 = this.end;
        return l16 != null ? (iHashCode * 37) + l16.hashCode() : iHashCode;
    }

    public String toString() {
        if (this.end != null) {
            return "bytes=" + this.start + "-" + this.end;
        }
        if (this.start < 0) {
            return "bytes=" + this.start;
        }
        return "bytes=" + this.start + "-";
    }

    public ByteRange(long j16, long j17) {
        this(j16, Long.valueOf(j17));
        if (j16 < 0) {
            throw new IllegalArgumentException("If end is provided, start must be positive.");
        }
        if (j17 < j16) {
            throw new IllegalArgumentException("end must be >= start.");
        }
    }

    public ByteRange(long j16, Long l16) {
        this.start = j16;
        this.end = l16;
    }
}
