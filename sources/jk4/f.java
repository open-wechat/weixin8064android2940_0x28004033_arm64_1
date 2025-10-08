package jk4;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f280701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar) {
        super(0);
        this.f280701d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f280701d;
        nVar.f280748h = null;
        ViewGroup viewGroup = (ViewGroup) nVar.findViewById(R.id.rr7);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
