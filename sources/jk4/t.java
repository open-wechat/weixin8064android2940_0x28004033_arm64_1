package jk4;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f280768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(0);
        this.f280768d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f280768d;
        wVar.f280782g = null;
        ViewGroup viewGroup = (ViewGroup) wVar.findViewById(R.id.s23);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
