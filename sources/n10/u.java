package n10;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f308145d;

    /* renamed from: e */
    public final /* synthetic */ i0 f308146e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity appCompatActivity, i0 i0Var) {
        super(0);
        this.f308145d = appCompatActivity;
        this.f308146e = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f308145d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.vas.VASActivity");
        z3 z3Var = new z3(((VASActivity) appCompatActivity).getContainerActivity());
        z3Var.f197543b = this.f308146e;
        return z3Var;
    }
}
