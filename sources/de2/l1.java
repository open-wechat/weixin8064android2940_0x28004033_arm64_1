package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.v9;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(td2.a aVar) {
        super(0);
        this.f210463d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210463d;
        View viewFindViewById = aVar.findViewById(R.id.em7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new v9((ViewGroup) viewFindViewById, aVar);
    }
}
