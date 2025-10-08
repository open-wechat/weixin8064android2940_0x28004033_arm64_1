package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ma;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(td2.a aVar) {
        super(0);
        this.f210502d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210502d;
        View viewFindViewById = aVar.findViewById(R.id.f41117eo0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ma((ViewGroup) viewFindViewById, aVar);
    }
}
