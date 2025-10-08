package com.tencent.mm.plugin.facedetect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class FaceDetectReporter implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public long f94436d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f94437e;

    /* renamed from: f, reason: collision with root package name */
    public FaceDetectReportInfo f94438f;

    /* renamed from: g, reason: collision with root package name */
    public String f94439g;

    /* renamed from: h, reason: collision with root package name */
    public final int f94440h;

    /* renamed from: i, reason: collision with root package name */
    public int f94441i;

    /* renamed from: m, reason: collision with root package name */
    public int f94442m;

    /* renamed from: n, reason: collision with root package name */
    public long f94443n;

    /* renamed from: o, reason: collision with root package name */
    public long f94444o;

    /* renamed from: p, reason: collision with root package name */
    public long f94445p;

    /* renamed from: q, reason: collision with root package name */
    public int f94446q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f94447r;

    /* renamed from: s, reason: collision with root package name */
    public static FaceDetectReporter f94435s = new FaceDetectReporter();
    public static final Parcelable.Creator<FaceDetectReporter> CREATOR = new d0();

    public FaceDetectReporter(Parcel parcel) {
        this.f94436d = 0L;
        this.f94437e = false;
        this.f94438f = null;
        this.f94439g = "";
        this.f94440h = -1;
        this.f94441i = 0;
        this.f94442m = 0;
        this.f94443n = 0L;
        this.f94444o = -1L;
        this.f94445p = -1L;
        this.f94446q = 0;
        this.f94447r = false;
        this.f94436d = parcel.readLong();
        this.f94437e = parcel.readByte() != 0;
        this.f94438f = (FaceDetectReportInfo) parcel.readParcelable(FaceDetectReportInfo.class.getClassLoader());
        this.f94439g = parcel.readString();
        this.f94440h = parcel.readInt();
        this.f94441i = parcel.readInt();
        this.f94442m = parcel.readInt();
        this.f94443n = parcel.readLong();
        this.f94444o = parcel.readLong();
        this.f94445p = parcel.readLong();
        this.f94446q = parcel.readInt();
        this.f94447r = parcel.readByte() != 0;
    }

    public static FaceDetectReporter a() {
        FaceDetectReporter faceDetectReporter;
        FaceDetectReporter faceDetectReporter2 = f94435s;
        if (faceDetectReporter2 != null) {
            return faceDetectReporter2;
        }
        synchronized (FaceDetectReporter.class) {
            if (f94435s == null) {
                f94435s = new FaceDetectReporter();
            }
            faceDetectReporter = f94435s;
        }
        return faceDetectReporter;
    }

    public static void d(long j16, int i16, int i17) {
        m2.j("MicroMsg.FaceDetectReporter", "hy: report video: bioId: %d, errType: %d, errCode: %d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
        ql3.f.INSTANCE.c(14121, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r16, int r17) {
        /*
            r15 = this;
            r0 = r15
            long r1 = r0.f94444o
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r6 = "MicroMsg.FaceDetectReporter"
            if (r5 == 0) goto L19
            long r7 = r0.f94445p
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L19
            int r5 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r5 >= 0) goto L16
            goto L19
        L16:
            long r3 = r7 - r1
            goto L2c
        L19:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r7 = r0.f94445p
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "not set calledStartTime:%d or calledEndTime: %d, total time is not valid"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r2, r1)
        L2c:
            long r1 = r0.f94443n
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
            r1 = -1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r17)
            java.lang.Long r11 = java.lang.Long.valueOf(r3)
            boolean r2 = r0.f94447r
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            java.lang.String r13 = r0.f94439g
            int r2 = r0.f94446q
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            r8 = r16
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r8, r9, r10, r11, r12, r13, r14}
            java.lang.String r5 = "report face detect interface called result, sessionId: %d, functionName: %s, interfaceType: %d, businessType: %d, totalTime: %d, isSuccess: %b, appId: %s, faceDetectCount: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            ql3.f r2 = ql3.f.INSTANCE
            r5 = 8
            java.lang.Object[] r5 = new java.lang.Object[r5]
            long r6 = r0.f94443n
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r7 = 0
            r5[r7] = r6
            r6 = 1
            r5[r6] = r16
            r6 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5[r6] = r1
            r1 = 3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r17)
            r5[r1] = r6
            r1 = 4
            java.lang.String r6 = r0.f94439g
            r5[r1] = r6
            boolean r1 = r0.f94447r
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6 = 5
            r5[r6] = r1
            r1 = 6
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5[r1] = r3
            int r1 = r0.f94446q
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3 = 7
            r5[r3] = r1
            r1 = 14560(0x38e0, float:2.0403E-41)
            r2.c(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.facedetect.model.FaceDetectReporter.b(java.lang.String, int):void");
    }

    public void c(int i16, boolean z16, int i17, int i18, int i19) {
        int iLongValue;
        FaceDetectReportInfo faceDetectReportInfo = this.f94438f;
        if (faceDetectReportInfo == null || this.f94437e) {
            return;
        }
        faceDetectReportInfo.toString();
        this.f94437e = true;
        FaceDetectReportInfo faceDetectReportInfo2 = this.f94438f;
        int iLongValue2 = 0;
        faceDetectReportInfo2.f94432x = 0;
        int i26 = faceDetectReportInfo2.f94431w;
        if (i26 != 0) {
            faceDetectReportInfo2.f94434z = faceDetectReportInfo2.f94433y / i26;
        }
        if (faceDetectReportInfo2.A.containsKey(0) && this.f94438f.B.containsKey(0)) {
            iLongValue = (int) (((Long) this.f94438f.B.get(0)).longValue() - ((Long) this.f94438f.A.get(0)).longValue());
            m2.j("MicroMsg.FaceDetectReporter", "normalMotionTime : " + iLongValue + "  hashCode :" + hashCode(), null);
        } else {
            iLongValue = 0;
        }
        if (this.f94438f.A.containsKey(4) && this.f94438f.B.containsKey(4)) {
            iLongValue2 = (int) (((Long) this.f94438f.B.get(4)).longValue() - ((Long) this.f94438f.A.get(4)).longValue());
            m2.j("MicroMsg.FaceDetectReporter", "readNumberMotionTime : " + iLongValue2 + "  hashCode :" + hashCode(), null);
        }
        if (this.f94438f.A.containsKey(6) && this.f94438f.B.containsKey(6)) {
            iLongValue2 = (int) (((Long) this.f94438f.B.get(6)).longValue() - ((Long) this.f94438f.A.get(6)).longValue());
            m2.j("MicroMsg.FaceDetectReporter", "MOTION_REFLECTION : " + iLongValue2 + "  hashCode :" + hashCode(), null);
        }
        hashCode();
        ql3.f.INSTANCE.c(14006, Long.valueOf(this.f94436d), Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 0), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(this.f94438f.f94417f), Integer.valueOf(this.f94438f.f94418g), Integer.valueOf(this.f94438f.f94419h), Integer.valueOf(this.f94438f.f94416e), Integer.valueOf(this.f94438f.f94420i), Integer.valueOf(this.f94438f.f94421m), Integer.valueOf(this.f94438f.f94422n), Integer.valueOf(this.f94438f.f94423o), Integer.valueOf(this.f94438f.f94424p), Integer.valueOf(this.f94438f.f94425q), Integer.valueOf(this.f94438f.f94426r), Integer.valueOf(this.f94438f.f94427s), Integer.valueOf(this.f94438f.f94428t), Integer.valueOf(this.f94438f.f94432x), Integer.valueOf(this.f94438f.f94429u), Integer.valueOf(this.f94438f.f94430v), Integer.valueOf(this.f94438f.f94434z), Integer.valueOf(iLongValue), Integer.valueOf(iLongValue2), this.f94439g, Integer.valueOf(this.f94440h), Integer.valueOf(this.f94441i), Integer.valueOf(this.f94442m));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(int i16, long j16) {
        if (this.f94438f != null) {
            m2.j("MicroMsg.FaceDetectReporter", "hashCode :" + hashCode() + " endTime:" + j16, null);
            this.f94438f.B.put(Integer.valueOf(i16), Long.valueOf(j16));
        }
    }

    public void f(int i16, long j16) {
        if (this.f94438f != null) {
            m2.j("MicroMsg.FaceDetectReporter", "hashCode :" + hashCode() + " startTime" + j16, null);
            this.f94438f.A.put(Integer.valueOf(i16), Long.valueOf(j16));
        }
    }

    public void g(FaceDetectReporter faceDetectReporter) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        this.f94438f = faceDetectReporter.f94438f;
        this.f94437e = faceDetectReporter.f94437e;
        this.f94436d = faceDetectReporter.f94436d;
        this.f94441i = faceDetectReporter.f94441i;
        this.f94442m = faceDetectReporter.f94442m;
        FaceDetectReportInfo faceDetectReportInfo = this.f94438f;
        if (faceDetectReportInfo != null) {
            faceDetectReportInfo.toString();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f94436d);
        parcel.writeByte(this.f94437e ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f94438f, i16);
        parcel.writeString(this.f94439g);
        parcel.writeInt(this.f94440h);
        parcel.writeInt(this.f94441i);
        parcel.writeInt(this.f94442m);
        parcel.writeLong(this.f94443n);
        parcel.writeLong(this.f94444o);
        parcel.writeLong(this.f94445p);
        parcel.writeInt(this.f94446q);
        parcel.writeByte(this.f94447r ? (byte) 1 : (byte) 0);
    }

    public FaceDetectReporter() {
        this.f94436d = 0L;
        this.f94437e = false;
        this.f94438f = null;
        this.f94439g = "";
        this.f94440h = -1;
        this.f94441i = 0;
        this.f94442m = 0;
        this.f94443n = 0L;
        this.f94444o = -1L;
        this.f94445p = -1L;
        this.f94446q = 0;
        this.f94447r = false;
    }
}
