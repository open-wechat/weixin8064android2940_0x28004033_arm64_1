package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class jp extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f124457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(boolean z16) {
        super(2);
        this.f124457d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            String string = this.f124457d ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7p) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7n);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.h(com.tencent.mm.sdk.platformtools.a3.f181960a, string);
        } else {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ecp);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            tw4.u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, string2);
        }
        return oh5.f0.f319900a;
    }
}
