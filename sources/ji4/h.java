package ji4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f280271d;

    /* renamed from: e */
    public final /* synthetic */ mh4.l0 f280272e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, mh4.l0 l0Var) {
        super(0);
        this.f280271d = iVar;
        this.f280272e = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ki4.y yVar = (ki4.y) ((oh5.n) this.f280271d.f280276i).getValue();
        AppCompatActivity activity = this.f280272e.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new o0(yVar, (MMActivity) activity);
    }
}
