package kb3;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* loaded from: classes10.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f288201a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f288202b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f288203c;

    /* renamed from: d, reason: collision with root package name */
    public float f288204d;

    /* renamed from: e, reason: collision with root package name */
    public float f288205e;

    /* renamed from: f, reason: collision with root package name */
    public float f288206f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f288207g;

    /* renamed from: h, reason: collision with root package name */
    public final int f288208h;

    /* renamed from: i, reason: collision with root package name */
    public final int f288209i;

    /* renamed from: j, reason: collision with root package name */
    public float f288210j;

    /* renamed from: k, reason: collision with root package name */
    public float f288211k;

    /* renamed from: l, reason: collision with root package name */
    public int f288212l = 0;

    /* renamed from: m, reason: collision with root package name */
    public GestureDetector f288213m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f288214n;

    public g0(Context context, f0 f0Var) {
        this.f288201a = context;
        this.f288202b = f0Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f288208h = viewConfiguration.getScaledTouchSlop() * 2;
        this.f288209i = viewConfiguration.getScaledTouchSlop() * 4;
        if (context.getApplicationInfo().targetSdkVersion > 18) {
            this.f288203c = true;
            if (this.f288213m == null) {
                this.f288213m = new GestureDetector(context, new e0(this), null);
            }
        }
    }

    public final boolean a() {
        return this.f288212l != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kb3.g0.b(android.view.MotionEvent):boolean");
    }
}
