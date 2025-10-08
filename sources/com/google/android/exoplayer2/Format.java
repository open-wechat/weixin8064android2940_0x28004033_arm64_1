package com.google.android.exoplayer2;

import android.media.MediaFormat;
import android.os.Parcel;
import android.os.Parcelable;
import c8.r;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.wcdb.core.Database;
import j9.d0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new r();
    public final int A;
    public final int B;
    public final long C;
    public final int D;
    public final String E;
    public final int F;
    public int G;

    /* renamed from: d */
    public final String f25704d;

    /* renamed from: e */
    public final int f25705e;

    /* renamed from: f */
    public final String f25706f;

    /* renamed from: g */
    public final Metadata f25707g;

    /* renamed from: h */
    public final String f25708h;

    /* renamed from: i */
    public final String f25709i;

    /* renamed from: m */
    public final int f25710m;

    /* renamed from: n */
    public final List f25711n;

    /* renamed from: o */
    public final DrmInitData f25712o;

    /* renamed from: p */
    public final int f25713p;

    /* renamed from: q */
    public final int f25714q;

    /* renamed from: r */
    public final float f25715r;

    /* renamed from: s */
    public final int f25716s;

    /* renamed from: t */
    public final float f25717t;

    /* renamed from: u */
    public final int f25718u;

    /* renamed from: v */
    public final byte[] f25719v;

    /* renamed from: w */
    public final ColorInfo f25720w;

    /* renamed from: x */
    public final int f25721x;

    /* renamed from: y */
    public final int f25722y;

    /* renamed from: z */
    public final int f25723z;

    public Format(String str, String str2, String str3, String str4, int i16, int i17, int i18, int i19, float f16, int i26, float f17, byte[] bArr, int i27, ColorInfo colorInfo, int i28, int i29, int i36, int i37, int i38, int i39, String str5, int i46, long j16, List list, DrmInitData drmInitData, Metadata metadata) {
        this.f25704d = str;
        this.f25708h = str2;
        this.f25709i = str3;
        this.f25706f = str4;
        this.f25705e = i16;
        this.f25710m = i17;
        this.f25713p = i18;
        this.f25714q = i19;
        this.f25715r = f16;
        this.f25716s = i26;
        this.f25717t = f17;
        this.f25719v = bArr;
        this.f25718u = i27;
        this.f25720w = colorInfo;
        this.f25721x = i28;
        this.f25722y = i29;
        this.f25723z = i36;
        this.A = i37;
        this.B = i38;
        this.D = i39;
        this.E = str5;
        this.F = i46;
        this.C = j16;
        this.f25711n = list == null ? Collections.emptyList() : list;
        this.f25712o = drmInitData;
        this.f25707g = metadata;
    }

    public static Format a(String str, String str2, String str3, int i16, int i17, int i18, int i19, int i26, int i27, int i28, List list, DrmInitData drmInitData, int i29, String str4, Metadata metadata) {
        return new Format(str, null, str2, str3, i16, i17, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i18, i19, i26, i27, i28, i29, str4, -1, Database.DictDefaultMatchValue, list, drmInitData, metadata);
    }

    public static Format b(String str, String str2, String str3, int i16, int i17, int i18, int i19, int i26, List list, DrmInitData drmInitData, int i27, String str4) {
        return a(str, str2, str3, i16, i17, i18, i19, i26, -1, -1, list, drmInitData, i27, str4, null);
    }

    public static Format c(String str, String str2, String str3, int i16, int i17, int i18, int i19, List list, DrmInitData drmInitData, int i26, String str4) {
        return b(str, str2, str3, i16, i17, i18, i19, -1, list, drmInitData, i26, str4);
    }

    public static Format d(String str, String str2, String str3, int i16, List list, String str4, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i16, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, str4, -1, Database.DictDefaultMatchValue, list, drmInitData, null);
    }

    public static Format e(String str, String str2, long j16) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j16, null, null, null);
    }

    public static Format f(String str, String str2, String str3, int i16, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i16, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Database.DictDefaultMatchValue, null, drmInitData, null);
    }

    public static Format g(String str, String str2, String str3, String str4, int i16, int i17, String str5, int i18) {
        return new Format(str, str2, str3, str4, i16, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i17, str5, i18, Database.DictDefaultMatchValue, null, null, null);
    }

    public static Format h(String str, String str2, int i16, String str3, DrmInitData drmInitData) {
        return i(str, str2, null, -1, i16, str3, -1, drmInitData, Database.DictDefaultMatchValue, Collections.emptyList());
    }

    public static Format i(String str, String str2, String str3, int i16, int i17, String str4, int i18, DrmInitData drmInitData, long j16, List list) {
        return new Format(str, null, str2, str3, i16, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i17, str4, i18, j16, list, drmInitData, null);
    }

    public static Format l(String str, String str2, String str3, int i16, int i17, int i18, int i19, float f16, List list, int i26, float f17, DrmInitData drmInitData) {
        return m(str, str2, str3, i16, i17, i18, i19, f16, list, i26, f17, null, -1, null, drmInitData);
    }

    public static Format m(String str, String str2, String str3, int i16, int i17, int i18, int i19, float f16, List list, int i26, float f17, byte[] bArr, int i27, ColorInfo colorInfo, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i16, i17, i18, i19, f16, i26, f17, bArr, i27, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Database.DictDefaultMatchValue, list, drmInitData, null);
    }

    public static void p(MediaFormat mediaFormat, String str, int i16) {
        if (i16 != -1) {
            mediaFormat.setInteger(str, i16);
        }
    }

    public static String q(Format format) {
        int i16;
        if (format == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder("id=");
        sb6.append(format.f25704d);
        sb6.append(", mimeType=");
        sb6.append(format.f25709i);
        int i17 = format.f25705e;
        if (i17 != -1) {
            sb6.append(", bitrate=");
            sb6.append(i17);
        }
        int i18 = format.f25713p;
        if (i18 != -1 && (i16 = format.f25714q) != -1) {
            sb6.append(", res=");
            sb6.append(i18);
            sb6.append("x");
            sb6.append(i16);
        }
        float f16 = format.f25715r;
        if (f16 != -1.0f) {
            sb6.append(", fps=");
            sb6.append(f16);
        }
        int i19 = format.f25721x;
        if (i19 != -1) {
            sb6.append(", channels=");
            sb6.append(i19);
        }
        int i26 = format.f25722y;
        if (i26 != -1) {
            sb6.append(", sample_rate=");
            sb6.append(i26);
        }
        String str = format.E;
        if (str != null) {
            sb6.append(", language=");
            sb6.append(str);
        }
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Format.class == obj.getClass()) {
            Format format = (Format) obj;
            if (this.f25705e == format.f25705e && this.f25710m == format.f25710m && this.f25713p == format.f25713p && this.f25714q == format.f25714q && this.f25715r == format.f25715r && this.f25716s == format.f25716s && this.f25717t == format.f25717t && this.f25718u == format.f25718u && this.f25721x == format.f25721x && this.f25722y == format.f25722y && this.f25723z == format.f25723z && this.A == format.A && this.B == format.B && this.C == format.C && this.D == format.D && d0.a(this.f25704d, format.f25704d) && d0.a(this.E, format.E) && this.F == format.F && d0.a(this.f25708h, format.f25708h) && d0.a(this.f25709i, format.f25709i) && d0.a(this.f25706f, format.f25706f) && d0.a(this.f25712o, format.f25712o) && d0.a(this.f25707g, format.f25707g) && d0.a(this.f25720w, format.f25720w) && Arrays.equals(this.f25719v, format.f25719v)) {
                List list = this.f25711n;
                int size = list.size();
                List list2 = format.f25711n;
                if (size == list2.size()) {
                    for (int i16 = 0; i16 < list.size(); i16++) {
                        if (!Arrays.equals((byte[]) list.get(i16), (byte[]) list2.get(i16))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.G == 0) {
            String str = this.f25704d;
            int iHashCode = (u5.CTRL_INDEX + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f25708h;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f25709i;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f25706f;
            int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f25705e) * 31) + this.f25713p) * 31) + this.f25714q) * 31) + this.f25721x) * 31) + this.f25722y) * 31;
            String str5 = this.E;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.F) * 31;
            DrmInitData drmInitData = this.f25712o;
            int iHashCode6 = (iHashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f25707g;
            this.G = iHashCode6 + (metadata != null ? metadata.hashCode() : 0);
        }
        return this.G;
    }

    public final MediaFormat n() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", this.f25709i);
        String str = this.E;
        if (str != null) {
            mediaFormat.setString(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, str);
        }
        p(mediaFormat, "max-input-size", this.f25710m);
        p(mediaFormat, "width", this.f25713p);
        p(mediaFormat, "height", this.f25714q);
        float f16 = this.f25715r;
        if (f16 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f16);
        }
        p(mediaFormat, "rotation-degrees", this.f25716s);
        p(mediaFormat, "channel-count", this.f25721x);
        p(mediaFormat, "sample-rate", this.f25722y);
        p(mediaFormat, "encoder-delay", this.A);
        p(mediaFormat, "encoder-padding", this.B);
        int i16 = 0;
        while (true) {
            List list = this.f25711n;
            if (i16 >= list.size()) {
                break;
            }
            mediaFormat.setByteBuffer("csd-" + i16, ByteBuffer.wrap((byte[]) list.get(i16)));
            i16++;
        }
        ColorInfo colorInfo = this.f25720w;
        if (colorInfo != null) {
            p(mediaFormat, "color-transfer", colorInfo.f25794f);
            p(mediaFormat, "color-standard", colorInfo.f25792d);
            p(mediaFormat, "color-range", colorInfo.f25793e);
            byte[] bArr = colorInfo.f25795g;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        return mediaFormat;
    }

    public int o() {
        int i16;
        int i17 = this.f25713p;
        if (i17 == -1 || (i16 = this.f25714q) == -1) {
            return -1;
        }
        return i17 * i16;
    }

    public String toString() {
        return "Format(" + this.f25704d + ", " + this.f25708h + ", " + this.f25709i + ", " + this.f25705e + ", " + this.E + ", [" + this.f25713p + ", " + this.f25714q + ", " + this.f25715r + "], [" + this.f25721x + ", " + this.f25722y + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25704d);
        parcel.writeString(this.f25708h);
        parcel.writeString(this.f25709i);
        parcel.writeString(this.f25706f);
        parcel.writeInt(this.f25705e);
        parcel.writeInt(this.f25710m);
        parcel.writeInt(this.f25713p);
        parcel.writeInt(this.f25714q);
        parcel.writeFloat(this.f25715r);
        parcel.writeInt(this.f25716s);
        parcel.writeFloat(this.f25717t);
        byte[] bArr = this.f25719v;
        parcel.writeInt(bArr != null ? 1 : 0);
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f25718u);
        parcel.writeParcelable(this.f25720w, i16);
        parcel.writeInt(this.f25721x);
        parcel.writeInt(this.f25722y);
        parcel.writeInt(this.f25723z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.D);
        parcel.writeString(this.E);
        parcel.writeInt(this.F);
        parcel.writeLong(this.C);
        List list = this.f25711n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeByteArray((byte[]) list.get(i17));
        }
        parcel.writeParcelable(this.f25712o, 0);
        parcel.writeParcelable(this.f25707g, 0);
    }

    public Format(Parcel parcel) {
        this.f25704d = parcel.readString();
        this.f25708h = parcel.readString();
        this.f25709i = parcel.readString();
        this.f25706f = parcel.readString();
        this.f25705e = parcel.readInt();
        this.f25710m = parcel.readInt();
        this.f25713p = parcel.readInt();
        this.f25714q = parcel.readInt();
        this.f25715r = parcel.readFloat();
        this.f25716s = parcel.readInt();
        this.f25717t = parcel.readFloat();
        this.f25719v = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.f25718u = parcel.readInt();
        this.f25720w = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f25721x = parcel.readInt();
        this.f25722y = parcel.readInt();
        this.f25723z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readString();
        this.F = parcel.readInt();
        this.C = parcel.readLong();
        int i16 = parcel.readInt();
        this.f25711n = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            this.f25711n.add(parcel.createByteArray());
        }
        this.f25712o = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f25707g = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }
}
