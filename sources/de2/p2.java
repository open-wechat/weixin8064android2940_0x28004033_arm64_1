package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(td2.a aVar) {
        super(0);
        this.f210497d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210497d;
        View viewFindViewById = aVar.findViewById(R.id.ej7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new com.tencent.mm.plugin.finder.live.plugin.w0((ViewGroup) viewFindViewById, aVar);
    }
}
