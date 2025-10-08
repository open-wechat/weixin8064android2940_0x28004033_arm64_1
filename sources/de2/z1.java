package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(td2.a aVar) {
        super(0);
        this.f210577d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210577d;
        View viewFindViewById = aVar.findViewById(R.id.fqg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new cp2.e((ViewGroup) viewFindViewById, aVar);
    }
}
