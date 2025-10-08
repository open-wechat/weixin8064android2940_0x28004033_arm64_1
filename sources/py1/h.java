package py1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class h implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public long f331825a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f331826b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f331827c;

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
        int i16 = this.f331826b;
        int i17 = this.f331827c;
        long jNanoTime = this.f331825a != -1 ? System.nanoTime() - this.f331825a : -1L;
        this.f331825a = -1L;
        this.f331826b = -1;
        this.f331827c = 0;
        if (i16 == -1 || jNanoTime == -1 || i17 == 0) {
            return;
        }
        if (m2.g() <= 1) {
            Objects.toString(obj);
            Objects.toString(obj2);
        }
        o oVar = o.f331843a;
        o.f331845c.add(new j("", jNanoTime, i17, i16));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    @Override // ie0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Object r5, java.lang.Object[] r6) {
        /*
            r1 = this;
            int r2 = com.tencent.mm.sdk.platformtools.m2.g()
            r4 = 1
            if (r2 > r4) goto L11
            java.util.Objects.toString(r5)
            py1.i r2 = py1.i.f331828a
            java.lang.String r5 = "a:"
            r2.a(r6, r5)
        L11:
            r2 = 0
            if (r6 == 0) goto L1f
            int r5 = r6.length
            if (r5 != 0) goto L19
            r5 = r4
            goto L1a
        L19:
            r5 = r2
        L1a:
            if (r5 == 0) goto L1d
            goto L1f
        L1d:
            r5 = r2
            goto L20
        L1f:
            r5 = r4
        L20:
            if (r5 == 0) goto L25
        L22:
            r4 = r2
            goto La6
        L25:
            if (r3 == 0) goto L22
            int r5 = r3.hashCode()
            r0 = 0
            switch(r5) {
                case -1249345311: goto L89;
                case -43291373: goto L6c;
                case 1268565932: goto L4e;
                case 1945326087: goto L30;
                default: goto L2f;
            }
        L2f:
            goto L22
        L30:
            java.lang.String r5 = "inflate"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L39
            goto L22
        L39:
            r3 = r6[r2]
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L42
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0
        L42:
            if (r0 == 0) goto L22
            int r2 = r0.intValue()
            r1.f331826b = r2
            r2 = 5
            r1.f331827c = r2
            goto La6
        L4e:
            java.lang.String r5 = "openRawResource"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L57
            goto L22
        L57:
            r3 = r6[r2]
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L60
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0
        L60:
            if (r0 == 0) goto L22
            int r2 = r0.intValue()
            r1.f331826b = r2
            r2 = 2
            r1.f331827c = r2
            goto La6
        L6c:
            java.lang.String r5 = "getDrawableForDensity"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L75
            goto L22
        L75:
            r3 = r6[r2]
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L7e
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0
        L7e:
            if (r0 == 0) goto L22
            int r2 = r0.intValue()
            r1.f331826b = r2
            r1.f331827c = r4
            goto La6
        L89:
            java.lang.String r5 = "getXml"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L92
            goto L22
        L92:
            r3 = r6[r2]
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L9b
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0
        L9b:
            if (r0 == 0) goto L22
            int r2 = r0.intValue()
            r1.f331826b = r2
            r2 = 3
            r1.f331827c = r2
        La6:
            if (r4 == 0) goto Lae
            long r2 = java.lang.System.nanoTime()
            r1.f331825a = r2
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: py1.h.b(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, java.lang.Object[]):void");
    }
}
