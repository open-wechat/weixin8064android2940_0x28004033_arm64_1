package vh;

import com.tencent.matrix.openglleak.hook.OpenGLHook;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a */
    public int f381599a;

    /* renamed from: b */
    public int f381600b;

    /* renamed from: c */
    public int f381601c;

    /* renamed from: d */
    public int f381602d;

    /* renamed from: e */
    public int f381603e;

    /* renamed from: f */
    public long f381604f;

    /* renamed from: g */
    public int f381605g;

    /* renamed from: h */
    public wh.e f381606h;

    /* renamed from: i */
    public long f381607i = 0;

    /* renamed from: j */
    public final d f381608j;

    /* renamed from: k */
    public long f381609k;

    /* renamed from: l */
    public final a[] f381610l;

    public b(d dVar) {
        this.f381608j = dVar;
        if (dVar == d.TEXTURE) {
            this.f381610l = new a[6];
        }
    }

    public String a() {
        long j16 = this.f381607i;
        return j16 != 0 ? OpenGLHook.dumpNativeStack(j16) : "";
    }

    public long b() {
        if (this.f381608j != d.TEXTURE) {
            return this.f381609k;
        }
        long j16 = 0;
        for (a aVar : this.f381610l) {
            if (aVar != null) {
                j16 += aVar.f381587a;
            }
        }
        return j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, long r20, wh.e r22, long r23) {
        /*
            r7 = this;
            r0 = r7
            r1 = r8
            r2 = 3553(0xde1, float:4.979E-42)
            r3 = -1
            r4 = 0
            if (r1 == r2) goto L21
            r2 = 32879(0x806f, float:4.6073E-41)
            if (r1 == r2) goto L21
            r2 = 35866(0x8c1a, float:5.0259E-41)
            if (r1 == r2) goto L21
            switch(r1) {
                case 34069: goto L21;
                case 34070: goto L1f;
                case 34071: goto L1d;
                case 34072: goto L1b;
                case 34073: goto L19;
                case 34074: goto L17;
                default: goto L15;
            }
        L15:
            r2 = r3
            goto L22
        L17:
            r2 = 5
            goto L22
        L19:
            r2 = 4
            goto L22
        L1b:
            r2 = 3
            goto L22
        L1d:
            r2 = 2
            goto L22
        L1f:
            r2 = 1
            goto L22
        L21:
            r2 = r4
        L22:
            if (r2 != r3) goto L3a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "setTexturesInfo faceId = -1, target = "
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r3 = "MicroMsg.OpenGLHook"
            vi.j.b(r3, r1, r2)
            return
        L3a:
            long r3 = r0.f381607i
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L45
            com.tencent.matrix.openglleak.hook.OpenGLHook.releaseNative(r3)
        L45:
            wh.e r3 = r0.f381606h
            if (r3 == 0) goto L4c
            r22.a()
        L4c:
            r3 = r22
            r0.f381606h = r3
            r3 = r23
            r0.f381607i = r3
            vh.a[] r3 = r0.f381610l
            r4 = r3[r2]
            if (r4 != 0) goto L5f
            vh.a r4 = new vh.a
            r4.<init>()
        L5f:
            r4.f381588b = r1
            r1 = r17
            r4.f381589c = r1
            r5 = r18
            r4.f381590d = r5
            r1 = r9
            r4.f381591e = r1
            r1 = r10
            r4.f381592f = r1
            r1 = r11
            r4.f381593g = r1
            r1 = r12
            r4.f381594h = r1
            r1 = r13
            r4.f381595i = r1
            r1 = r14
            r4.f381596j = r1
            r1 = r15
            r4.f381597k = r1
            r1 = r16
            r4.f381598l = r1
            r5 = r20
            r4.f381587a = r5
            r3[r2] = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vh.b.c(int, int, int, int, int, int, int, int, int, int, long, long, wh.e, long):void");
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("MemoryInfo{target=");
        sb6.append(this.f381599a);
        sb6.append(", internalFormat=");
        sb6.append(this.f381600b);
        sb6.append(", width=");
        sb6.append(this.f381601c);
        sb6.append(", height=");
        sb6.append(this.f381602d);
        sb6.append(", id=");
        sb6.append(this.f381603e);
        sb6.append(", eglContextId=");
        sb6.append(this.f381604f);
        sb6.append(", usage=");
        sb6.append(this.f381605g);
        sb6.append(", javaStack='");
        wh.e eVar = this.f381606h;
        sb6.append(eVar == null ? "" : eVar.f391948a);
        sb6.append("', nativeStack='");
        sb6.append(a());
        sb6.append("', resType=");
        sb6.append(this.f381608j);
        sb6.append(", size=");
        sb6.append(b());
        sb6.append(", faces=");
        sb6.append(Arrays.toString(this.f381610l));
        sb6.append('}');
        return sb6.toString();
    }
}
