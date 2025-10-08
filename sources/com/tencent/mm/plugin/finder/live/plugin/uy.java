package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class uy extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cz f108600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy(cz czVar) {
        super(2);
        this.f108600d = czVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        cz czVar = this.f108600d;
        if (zBooleanValue) {
            if (czVar.M) {
                aj0.c.e(czVar.f106286p, aj0.b.X1, null, 2, null);
            }
            ViewGroup viewGroup = czVar.f3734d;
            String string = zBooleanValue2 ? viewGroup.getContext().getResources().getString(R.string.ecr) : viewGroup.getContext().getResources().getString(R.string.ecq);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.h(viewGroup.getContext(), string);
        } else {
            String string2 = czVar.f3734d.getContext().getResources().getString(R.string.ecp);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            tw4.u7.g(czVar.f3734d.getContext(), string2);
        }
        return oh5.f0.f319900a;
    }
}
