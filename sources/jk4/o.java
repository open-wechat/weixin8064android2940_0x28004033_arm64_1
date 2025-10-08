package jk4;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f280753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar) {
        super(0);
        this.f280753d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f280753d;
        rVar.f280764f = null;
        ViewGroup viewGroup = (ViewGroup) rVar.findViewById(R.id.rrc);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
