package cv;

import com.tencent.mm.ui.MMActivity;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class v1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ qo4.w1 f206338d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f206339e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f206340f;

    public v1(qo4.w1 w1Var, MMActivity mMActivity, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f206338d = w1Var;
        this.f206339e = mMActivity;
        this.f206340f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        MMActivity mMActivity = this.f206339e;
        kotlin.jvm.internal.o.d(mMActivity);
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f206338d).aa(mMActivity, g4Var, this.f206340f);
    }
}
