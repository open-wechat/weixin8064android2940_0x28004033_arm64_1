package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ip extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final ip f124407d = new ip();

    public ip() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Resources resources;
        int i16;
        Resources resources2;
        int i17;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                resources2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i17 = R.string.e7p;
            } else {
                resources2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i17 = R.string.e7n;
            }
            String string = resources2.getString(i17);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, gp.f124269a);
        } else {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7a);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string2);
            if (zBooleanValue2) {
                resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i16 = R.string.e7i;
            } else {
                resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i16 = R.string.e7o;
            }
            sb6.append(resources.getString(i16));
            tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, sb6.toString(), hp.f124330a);
        }
        return oh5.f0.f319900a;
    }
}
