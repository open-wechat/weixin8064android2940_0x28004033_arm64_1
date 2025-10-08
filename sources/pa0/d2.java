package pa0;

import android.app.Activity;
import android.view.View;
import f74.k8;
import gf5.jx;
import gf5.vc0;
import vj.ca;
import vj.d8;
import vj.h9;
import vj.i9;

/* loaded from: classes2.dex */
public final class d2 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ca f325941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f325942b;

    public d2(ca caVar, Activity activity) {
        this.f325941a = caVar;
        this.f325942b = activity;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() {
        ca caVar = this.f325941a;
        View.OnClickListener onClickListener = caVar.f382990e;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
        x74.e eVar = new x74.e(null, 0, caVar.f382987b.f243832q, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        jx jxVar = new jx();
        jxVar.j("1010");
        h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        Activity activity = this.f325942b;
        vc0 vc0VarI = vc0.i(caVar.f382987b.f243832q);
        kotlin.jvm.internal.o.f(vc0VarI, "forNumber(...)");
        h9.e(h9VarKa, activity, jxVar, vc0VarI, eVar, null, 16, null);
        d8 d8Var = (d8) bv4.n0.c(d8.class);
        ((q1) d8Var).fa(this.f325942b, vc0.TingScene_FinderListenLaterSnakeBarJump);
    }
}
