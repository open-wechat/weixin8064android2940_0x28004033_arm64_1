package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(td2.a aVar) {
        super(0);
        this.f210422d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210422d;
        View viewFindViewById = aVar.findViewById(R.id.fqh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new cp2.k0((ViewGroup) viewFindViewById, aVar);
    }
}
