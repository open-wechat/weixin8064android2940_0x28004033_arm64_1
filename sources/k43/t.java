package k43;

import com.tencent.mm.R;
import oh5.f0;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f286270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f286270d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f286270d;
        uVar.getActivity().finish();
        uVar.getActivity().overridePendingTransition(R.anim.p, R.anim.p);
        return f0.f319900a;
    }
}
