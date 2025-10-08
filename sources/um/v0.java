package um;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w0 f374224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var) {
        super(0);
        this.f374224d = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        w0 w0Var = this.f374224d;
        if (w0Var.f374228f == 0) {
            w0Var.K3().q().setVisibility(8);
            w0Var.K3().s().setVisibility(8);
            w0Var.K3().g().setVisibility(8);
            w0Var.K3().p().setVisibility(0);
            w0Var.K3().r().setTextColor(w0Var.getActivity().getResources().getColor(R.color.a4h));
            w0Var.K3().r().setText(R.string.igk);
            w0Var.K3().n().setBackground(w0Var.getActivity().getResources().getDrawable(R.drawable.ayn));
        } else if (w0Var.f374232m || w0Var.f374236q) {
            w0Var.K3().q().setVisibility(8);
            w0Var.K3().s().setVisibility(0);
            w0Var.K3().g().setVisibility(8);
            w0Var.K3().p().setVisibility(8);
            w0Var.K3().r().setTextColor(w0Var.getActivity().getResources().getColor(R.color.Brand_100));
            w0Var.K3().r().setText(w0Var.getActivity().getString(R.string.igt, String.valueOf(w0Var.f374228f)));
            w0Var.K3().n().setBackground(w0Var.getActivity().getResources().getDrawable(R.drawable.ayo));
        } else if (w0Var.f374231i || w0Var.f374235p) {
            w0Var.K3().q().setVisibility(8);
            w0Var.K3().s().setVisibility(8);
            w0Var.K3().g().setVisibility(0);
            w0Var.K3().p().setVisibility(8);
            w0Var.K3().r().setTextColor(w0Var.getActivity().getResources().getColor(R.color.Brand_100));
            w0Var.K3().r().setText(w0Var.getActivity().getString(R.string.igt, String.valueOf(w0Var.f374228f)));
            w0Var.K3().n().setBackground(w0Var.getActivity().getResources().getDrawable(R.drawable.ayo));
        } else {
            w0Var.K3().q().setVisibility(0);
            w0Var.K3().s().setVisibility(8);
            w0Var.K3().g().setVisibility(8);
            w0Var.K3().p().setVisibility(8);
            w0Var.K3().r().setTextColor(w0Var.getActivity().getResources().getColor(R.color.Brand_100));
            w0Var.K3().r().setText(w0Var.getActivity().getString(R.string.igt, String.valueOf(w0Var.f374228f)));
            w0Var.K3().n().setBackground(w0Var.getActivity().getResources().getDrawable(R.drawable.ayo));
        }
        return oh5.f0.f319900a;
    }
}
