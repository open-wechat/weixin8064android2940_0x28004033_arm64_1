package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import md2.n4;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(td2.a aVar) {
        super(0);
        this.f210476d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210476d;
        View viewFindViewById = aVar.findViewById(R.id.ibe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new yw((ViewGroup) viewFindViewById, n4.f304134d, aVar);
    }
}
