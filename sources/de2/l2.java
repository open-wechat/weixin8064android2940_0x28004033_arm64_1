package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.oz;

/* loaded from: classes3.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(td2.a aVar) {
        super(0);
        this.f210464d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210464d;
        View viewFindViewById = aVar.findViewById(R.id.fq5);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        return new oz((ViewGroup) viewFindViewById, aVar);
    }
}
