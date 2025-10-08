package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(td2.a aVar) {
        super(0);
        this.f210486d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210486d;
        View viewFindViewById = aVar.findViewById(R.id.f41245f85);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new re2.f((ViewGroup) viewFindViewById, aVar);
    }
}
