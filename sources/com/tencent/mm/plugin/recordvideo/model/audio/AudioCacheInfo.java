package com.tencent.mm.plugin.recordvideo.model.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.protocal.protobuf.FinderObject;
import ii3.f;
import ii3.g;
import ii3.q0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.ks;
import wq4.u54;
import wq4.v64;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "Landroid/os/Parcelable;", "Lii3/q0;", "ii3/g", "ii3/h", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class AudioCacheInfo implements Parcelable, q0 {
    public u54 A;
    public String D;
    public long E;
    public long F;
    public ks H;
    public boolean I;

    /* renamed from: e */
    public int f146496e;

    /* renamed from: f */
    public String f146497f;

    /* renamed from: g */
    public ArrayList f146498g;

    /* renamed from: i */
    public String f146500i;

    /* renamed from: m */
    public boolean f146501m;

    /* renamed from: n */
    public boolean f146502n;

    /* renamed from: o */
    public int f146503o;

    /* renamed from: p */
    public int f146504p;

    /* renamed from: q */
    public int f146505q;

    /* renamed from: s */
    public boolean f146507s;

    /* renamed from: y */
    public FinderObject f146513y;

    /* renamed from: z */
    public boolean f146514z;

    /* renamed from: J */
    public static final g f146494J = new g(null);
    public static final Parcelable.Creator<AudioCacheInfo> CREATOR = new f();

    /* renamed from: d */
    public v64 f146495d = new v64();

    /* renamed from: h */
    public ArrayList f146499h = new ArrayList();

    /* renamed from: r */
    public boolean f146506r = true;

    /* renamed from: t */
    public String f146508t = "";

    /* renamed from: u */
    public String f146509u = "";

    /* renamed from: v */
    public String f146510v = "";

    /* renamed from: w */
    public int f146511w = -1;

    /* renamed from: x */
    public long f146512x = -1;
    public boolean B = true;
    public String C = "";
    public int G = 0;

    public final String a() {
        return String.valueOf(this.f146496e);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b() {
        /*
            r4 = this;
            wq4.u54 r0 = r4.A
            if (r0 == 0) goto L7
            java.lang.String r0 = r0.f411343d
            goto L8
        L7:
            r0 = 0
        L8:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            int r3 = r0.length()
            if (r3 <= 0) goto L14
            r3 = r1
            goto L15
        L14:
            r3 = r2
        L15:
            if (r3 != r1) goto L19
            r3 = r1
            goto L1a
        L19:
            r3 = r2
        L1a:
            if (r3 == 0) goto L1d
            goto L3d
        L1d:
            wq4.v64 r0 = r4.f146495d
            int r0 = r0.f412285d
            if (r0 == 0) goto L28
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L3d
        L28:
            java.lang.String r0 = r4.C
            int r0 = r0.length()
            if (r0 <= 0) goto L31
            goto L32
        L31:
            r1 = r2
        L32:
            if (r1 == 0) goto L37
            java.lang.String r0 = r4.C
            goto L3d
        L37:
            int r0 = r4.f146496e
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo.b():java.lang.String");
    }

    public final Integer c() {
        return Integer.valueOf(this.f146503o);
    }

    public final boolean d() {
        long j16 = this.E;
        if (j16 >= 0) {
            long j17 = this.F;
            if (j17 > 0 && j17 > j16) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e() {
        String str = this.f146495d.f412293o;
        if (str == null) {
            str = "";
        }
        this.f146510v = str;
    }

    public String toString() {
        return "AudioCacheInfo(musicId=" + this.f146496e + ", itemType=" + this.G + " musicUrl=" + this.f146497f + ", source=" + this.f146504p + ", lyricsList=" + this.f146498g + ", cachePath=" + this.f146500i + ", cached=" + this.f146501m + ", failed=" + this.f146502n + ", type=" + this.f146503o + ", songName='" + this.f146508t + "', position=" + this.f146511w + ", request_id=" + this.f146512x + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f146496e);
        parcel.writeString(this.f146497f);
        parcel.writeString(this.f146500i);
        parcel.writeByte(this.f146501m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f146502n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f146511w);
        parcel.writeLong(this.f146512x);
        parcel.writeInt(this.f146503o);
        parcel.writeString(this.f146508t);
        parcel.writeString(this.f146509u);
        parcel.writeString(this.f146510v);
        parcel.writeByteArray(this.f146495d.toByteArray());
    }
}
