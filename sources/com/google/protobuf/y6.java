package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class y6 extends IOException {

    /* renamed from: d, reason: collision with root package name */
    public o8 f27355d;

    public y6(String str) {
        super(str);
        this.f27355d = null;
    }

    public static y6 a() {
        return new y6("Protocol message end-group tag did not match expected tag.");
    }

    public static y6 b() {
        return new y6("Protocol message contained an invalid tag (zero).");
    }

    public static y6 c() {
        return new y6("Protocol message had invalid UTF-8.");
    }

    public static x6 d() {
        return new x6("Protocol message tag had invalid wire type.");
    }

    public static y6 e() {
        return new y6("CodedInputStream encountered a malformed varint.");
    }

    public static y6 f() {
        return new y6("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static y6 g() {
        return new y6("Failed to parse the message.");
    }

    public static y6 h() {
        return new y6("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public static y6 i() {
        return new y6("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public IOException j() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public y6(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f27355d = null;
    }
}
