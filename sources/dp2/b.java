package dp2;

import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ h f215277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar) {
        super(1);
        this.f215277d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        h hVar = this.f215277d;
        if (zBooleanValue) {
            hVar.B3().setBackground(hVar.getActivity().getResources().getDrawable(R.drawable.a0t));
            hVar.B3().setTextColor(hVar.getActivity().getResources().getColor(R.color.an));
            hVar.B3().setEnabled(true);
        } else {
            hVar.B3().setBackground(hVar.getActivity().getResources().getDrawable(R.drawable.a4c));
            hVar.B3().setTextColor(hVar.getActivity().getResources().getColor(R.color.BW_0_Alpha_0_2));
            hVar.B3().setEnabled(false);
        }
        return f0.f319900a;
    }
}
