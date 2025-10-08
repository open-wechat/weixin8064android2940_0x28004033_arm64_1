package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lj0;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(td2.a aVar) {
        super(0);
        this.f210383d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210383d;
        View viewFindViewById = aVar.findViewById(R.id.frg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new lj0((ViewGroup) viewFindViewById, aVar);
    }
}
