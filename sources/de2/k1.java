package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.j8;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(td2.a aVar) {
        super(0);
        this.f210421d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210421d;
        View viewFindViewById = aVar.findViewById(R.id.ely);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new j8((ViewGroup) viewFindViewById, aVar);
    }
}
