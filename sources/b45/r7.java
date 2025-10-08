package b45;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r7 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12312a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f12313b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12314c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12315d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12316e;

    /* renamed from: f, reason: collision with root package name */
    public String f12317f;

    /* renamed from: h, reason: collision with root package name */
    public int f12319h;

    /* renamed from: j, reason: collision with root package name */
    public q7 f12321j;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12318g = false;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f12320i = new p7(this);

    public r7(Context context) {
        this.f12312a = context;
    }

    public void a() {
        this.f12315d = true;
        if (true && this.f12314c) {
            com.tencent.mm.sdk.platformtools.x3.l(this.f12320i);
            q7 q7Var = this.f12321j;
            if (q7Var != null) {
                q7Var.a(this.f12316e, this.f12317f, this.f12319h, this.f12318g);
            }
        }
    }

    public void b(boolean z16, String str, int i16, boolean z17) {
        this.f12314c = true;
        this.f12316e = z16;
        this.f12317f = str;
        this.f12319h = i16;
        this.f12318g = z17;
        if (true && this.f12315d) {
            q7 q7Var = this.f12321j;
            if (q7Var != null) {
                q7Var.a(z16, str, i16, z17);
                return;
            }
            return;
        }
        if (z16) {
            Context context = this.f12312a;
            this.f12313b = tw4.e1.P(context, "", context.getString(R.string.iij), false, true, null);
            com.tencent.mm.sdk.platformtools.x3.i(this.f12320i, 5000L);
        }
    }
}
