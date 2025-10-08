package ka2;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f287945e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ViewGroup viewGroup, w wVar) {
        super(0);
        this.f287944d = viewGroup;
        this.f287945e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f287944d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new y92.w(context, this.f287945e);
    }
}
