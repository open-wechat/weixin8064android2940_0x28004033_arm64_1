package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f62795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f62797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(di5.l lVar, String str, Context context) {
        super(0);
        this.f62795d = lVar;
        this.f62796e = str;
        this.f62797f = context;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        this.f62795d.invoke(Boolean.FALSE);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eib);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = this.f62796e;
        if (!(str == null || str.length() == 0)) {
            string = str;
        }
        u7.f(this.f62797f, string, c2.f62775a);
        return oh5.f0.f319900a;
    }
}
