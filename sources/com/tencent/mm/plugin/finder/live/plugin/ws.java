package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ws extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f108920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws(bu buVar) {
        super(2);
        this.f108920d = buVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        bu buVar = this.f108920d;
        if (zBooleanValue) {
            aj0.c.e(buVar.f106151q, aj0.b.X1, null, 2, null);
            String string = buVar.B.getString(zBooleanValue2 ? R.string.e7p : R.string.e7n);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.makeText(buVar.R0().getContext(), string, 0).show();
        } else {
            String string2 = buVar.B.getString(R.string.e7a);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = buVar.B.getString(zBooleanValue2 ? R.string.e7i : R.string.e7o);
            kotlin.jvm.internal.o.d(string3);
            tw4.u7.makeText(buVar.R0().getContext(), string2.concat(string3), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
