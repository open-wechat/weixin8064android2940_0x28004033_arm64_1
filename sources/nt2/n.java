package nt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import d05.z;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f314631d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(1);
        this.f314631d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseMediaTabActivity baseMediaTabActivity = (BaseMediaTabActivity) obj;
        o oVar = this.f314631d;
        AppCompatActivity activity = oVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((f) z.f207384a.a(activity).a(f.class)).onPageSelected(oVar.I3());
        if (baseMediaTabActivity != null) {
            baseMediaTabActivity.M6(oVar.getActivity());
        }
        return f0.f319900a;
    }
}
