package k35;

import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f286083d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f286083d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f286083d;
        if (fVar.f286085q == 0) {
            fVar.I3().q().setVisibility(8);
            fVar.I3().p().setVisibility(0);
            fVar.I3().r().setTextColor(fVar.getActivity().getResources().getColor(R.color.a4h));
            fVar.I3().r().setText(R.string.igk);
            fVar.I3().n().setBackground(fVar.getActivity().getResources().getDrawable(R.drawable.ayn));
        } else {
            fVar.I3().q().setVisibility(0);
            fVar.I3().p().setVisibility(8);
            fVar.I3().r().setTextColor(fVar.getActivity().getResources().getColor(R.color.Brand_100));
            fVar.I3().r().setText(fVar.getActivity().getString(R.string.igt, String.valueOf(fVar.f286085q)));
            fVar.I3().n().setBackground(fVar.getActivity().getResources().getDrawable(R.drawable.ayo));
        }
        return f0.f319900a;
    }
}
