package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class my extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cz f107485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my(cz czVar) {
        super(2);
        this.f107485d = czVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Resources resources;
        int i16;
        Resources resources2;
        int i17;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        cz czVar = this.f107485d;
        if (zBooleanValue) {
            if (czVar.M) {
                aj0.c.e(czVar.f106286p, aj0.b.X1, null, 2, null);
            }
            ViewGroup viewGroup = czVar.f3734d;
            if (zBooleanValue2) {
                resources2 = viewGroup.getContext().getResources();
                i17 = R.string.e7p;
            } else {
                resources2 = viewGroup.getContext().getResources();
                i17 = R.string.e7n;
            }
            String string = resources2.getString(i17);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.h(viewGroup.getContext(), string);
        } else {
            String string2 = czVar.f3734d.getContext().getResources().getString(R.string.e7a);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            ViewGroup viewGroup2 = czVar.f3734d;
            if (zBooleanValue2) {
                resources = viewGroup2.getContext().getResources();
                i16 = R.string.e7i;
            } else {
                resources = viewGroup2.getContext().getResources();
                i16 = R.string.e7o;
            }
            String string3 = resources.getString(i16);
            kotlin.jvm.internal.o.d(string3);
            tw4.u7.g(viewGroup2.getContext(), string2.concat(string3));
        }
        return oh5.f0.f319900a;
    }
}
