package de2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.h8;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.a f210562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(td2.a aVar) {
        super(0);
        this.f210562d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.a aVar = this.f210562d;
        View viewFindViewById = aVar.findViewById(R.id.elf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new h8((ViewGroup) viewFindViewById, aVar);
    }
}
