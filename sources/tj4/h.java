package tj4;

import ah0.v;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.y0;
import gj4.y2;

/* loaded from: classes.dex */
public final class h implements com.tencent.mm.ui.widget.dialog.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f365075a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f365076b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f365077c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365078d;

    public h(int i16, y0 y0Var, y2 y2Var, z0 z0Var) {
        this.f365075a = i16;
        this.f365076b = y0Var;
        this.f365077c = y2Var;
        this.f365078d = z0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.h
    public final void a(boolean z16) {
        y0 y0Var = this.f365076b;
        y2 y2Var = this.f365077c;
        if (z16 && this.f365075a == 2) {
            v.T(1500L, new g(y2Var, this.f365078d, y0Var));
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(y2Var.f247564i);
        sb6.append(':');
        sb6.append(z16 ? "ok" : "fail");
        y0Var.j5(y2Var, sb6.toString(), null);
    }
}
