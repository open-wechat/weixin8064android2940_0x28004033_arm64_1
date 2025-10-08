package nt2;

import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f314629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(1);
        this.f314629d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseMediaTabActivity baseMediaTabActivity = (BaseMediaTabActivity) obj;
        if (baseMediaTabActivity != null) {
            baseMediaTabActivity.N6(this.f314629d.getActivity());
        }
        return f0.f319900a;
    }
}
