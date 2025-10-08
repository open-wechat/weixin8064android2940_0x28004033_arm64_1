package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.z7;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210360d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(td2.a aVar) {
        super(0);
        this.f210360d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210360d;
        View viewFindViewById = aVar.findViewById(R.id.f7d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new z7((ViewGroup) viewFindViewById, aVar);
    }
}
