package ki3;

import android.content.Context;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class x3 implements r2, f50.j {

    /* renamed from: d, reason: collision with root package name */
    public final Context f290314d;

    /* renamed from: e, reason: collision with root package name */
    public final v63.d f290315e;

    /* renamed from: f, reason: collision with root package name */
    public int f290316f;

    /* renamed from: g, reason: collision with root package name */
    public f50.j f290317g;

    public x3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f290314d = context;
        v63.d dVar = new v63.d(context, 2);
        this.f290315e = dVar;
        dVar.f379358g = this;
    }

    public final boolean a() {
        return (this.f290316f + v2helper.VOIP_ENC_HEIGHT_LV1) % 180 != 0;
    }

    public final void b(int i16) {
        this.f290316f = i16;
        f50.j jVar = this.f290317g;
        if (jVar != null) {
            jVar.onOrientationChange(i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0067  */
    @Override // f50.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOrientationChange(int r9) {
        /*
            r8 = this;
            if (r9 >= 0) goto L3
            return
        L3:
            r0 = 180(0xb4, float:2.52E-43)
            r1 = 30
            r2 = 60
            r3 = 270(0x10e, float:3.78E-43)
            r4 = 90
            r5 = 1
            r6 = 0
            if (r9 <= r2) goto L67
            r7 = 300(0x12c, float:4.2E-43)
            if (r9 < r7) goto L17
            goto L67
        L17:
            if (r1 > r9) goto L1f
            r1 = 151(0x97, float:2.12E-43)
            if (r9 >= r1) goto L1f
            r1 = r5
            goto L20
        L1f:
            r1 = r6
        L20:
            if (r1 == 0) goto L2f
            if (r2 > r9) goto L2a
            r1 = 121(0x79, float:1.7E-43)
            if (r9 >= r1) goto L2a
            r9 = r5
            goto L2b
        L2a:
            r9 = r6
        L2b:
            if (r9 == 0) goto L67
            r9 = r4
            goto L68
        L2f:
            r1 = 120(0x78, float:1.68E-43)
            if (r1 > r9) goto L39
            r1 = 241(0xf1, float:3.38E-43)
            if (r9 >= r1) goto L39
            r1 = r5
            goto L3a
        L39:
            r1 = r6
        L3a:
            if (r1 == 0) goto L4b
            r1 = 150(0x96, float:2.1E-43)
            if (r1 > r9) goto L46
            r1 = 211(0xd3, float:2.96E-43)
            if (r9 >= r1) goto L46
            r9 = r5
            goto L47
        L46:
            r9 = r6
        L47:
            if (r9 == 0) goto L67
            r9 = r0
            goto L68
        L4b:
            r1 = 210(0xd2, float:2.94E-43)
            if (r1 > r9) goto L55
            r1 = 331(0x14b, float:4.64E-43)
            if (r9 >= r1) goto L55
            r1 = r5
            goto L56
        L55:
            r1 = r6
        L56:
            if (r1 == 0) goto L67
            r1 = 240(0xf0, float:3.36E-43)
            if (r1 > r9) goto L62
            r1 = 301(0x12d, float:4.22E-43)
            if (r9 >= r1) goto L62
            r9 = r5
            goto L63
        L62:
            r9 = r6
        L63:
            if (r9 == 0) goto L67
            r9 = r3
            goto L68
        L67:
            r9 = r6
        L68:
            java.lang.String r1 = "null cannot be cast to non-null type android.app.Activity"
            android.content.Context r2 = r8.f290314d
            kotlin.jvm.internal.o.e(r2, r1)
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.WindowManager r1 = r2.getWindowManager()
            android.view.Display r1 = r1.getDefaultDisplay()
            int r1 = r1.getRotation()
            if (r1 == r5) goto L89
            r2 = 2
            if (r1 == r2) goto L8a
            r0 = 3
            if (r1 == r0) goto L87
            r0 = r6
            goto L8a
        L87:
            r0 = r3
            goto L8a
        L89:
            r0 = r4
        L8a:
            int r9 = r9 + r0
            int r9 = r9 + 360
            int r9 = r9 % 360
            if (r9 == r4) goto L95
            if (r9 == r3) goto L95
            r4 = r9
            goto L9a
        L95:
            if (r9 != r3) goto L98
            goto L9a
        L98:
            r4 = -90
        L9a:
            int r9 = r8.f290316f
            if (r4 == r9) goto La1
            r8.b(r4)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.x3.onOrientationChange(int):void");
    }

    @Override // ki3.r2
    public void onPause() {
        this.f290315e.disable();
    }

    @Override // ki3.r2
    public void onResume() {
        this.f290315e.enable();
    }

    @Override // ki3.r2
    public void release() {
        v63.d dVar = this.f290315e;
        dVar.f379358g = null;
        dVar.disable();
    }
}
