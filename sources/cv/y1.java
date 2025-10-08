package cv;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareInfo;
import tw4.h4;
import tw4.t4;

/* loaded from: classes7.dex */
public final class y1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ qo4.w1 f206369d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f206370e;

    /* renamed from: f */
    public final /* synthetic */ BizShareInfo f206371f;

    /* renamed from: g */
    public final /* synthetic */ MMActivity f206372g;

    public y1(qo4.w1 w1Var, di5.l lVar, BizShareInfo bizShareInfo, MMActivity mMActivity) {
        this.f206369d = w1Var;
        this.f206370e = lVar;
        this.f206371f = bizShareInfo;
        this.f206372g = mMActivity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        x1 x1Var = new x1(this.f206370e, this.f206371f, this.f206372g);
        ((com.tencent.mm.pluginsdk.forward.m) this.f206369d).Fa((h4) menuItem, x1Var);
    }
}
