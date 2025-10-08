package uc2;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f372097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f372098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ViewGroup viewGroup, r rVar) {
        super(0);
        this.f372097d = viewGroup;
        this.f372098e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f372097d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new wc2.q(context, this.f372098e);
    }
}
