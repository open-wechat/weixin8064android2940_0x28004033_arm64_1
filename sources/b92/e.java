package b92;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import wq4.dj1;

/* loaded from: classes3.dex */
public final class e implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa2.m0 f13271f;

    public e(KTVInteractiveWidget kTVInteractiveWidget, Context context, wa2.m0 m0Var) {
        this.f13269d = kTVInteractiveWidget;
        this.f13270e = context;
        this.f13271f = m0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ka2.w wVar = (ka2.w) this.f13271f;
        int i16 = KTVInteractiveWidget.f105771z;
        this.f13269d.e((dj1) obj, this.f13270e, wVar);
    }
}
