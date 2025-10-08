package d35;

import android.R;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s3 f207938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(s3 s3Var) {
        super(1);
        this.f207938d = s3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        s3 s3Var = this.f207938d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            ((TextView) s3Var.K3().j().findViewById(R.id.title)).setText(com.tencent.mm.R.string.ies);
            s3Var.K3().a().setTagSelectedBG(com.tencent.mm.R.drawable.b51);
            s3Var.K3().a().setTagSelectedTextColorRes(com.tencent.mm.R.color.a0c);
            s3Var.K3().j().setOnLabelContainerListener(new m3(s3Var));
            s3Var.K3().a().setCallBack(new n3(s3Var));
        }
        x25.u uVar = (x25.u) state.a(x25.u.class);
        if (uVar != null) {
            s3.J3(s3Var, uVar.f419645b, uVar.f419646c);
        }
        x25.w wVar = (x25.w) state.a(x25.w.class);
        if (wVar != null) {
            s3.J3(s3Var, true, wVar.f419654c);
        }
        return oh5.f0.f319900a;
    }
}
