package jq4;

import com.tencent.mm.R;
import pp4.b0;
import tw4.e1;

/* loaded from: classes.dex */
public final class q implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f282342a;

    public q(s sVar) {
        this.f282342a = sVar;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        int i17 = iArr[0];
        s sVar = this.f282342a;
        if (i17 == 0) {
            sVar.B3();
        } else {
            e1.B(sVar.getActivity(), sVar.getActivity().getString(R.string.hhp), sVar.getActivity().getString(R.string.hht), sVar.getActivity().getString(R.string.g6z), sVar.getActivity().getString(R.string.fic), false, new p(sVar), null);
        }
    }
}
