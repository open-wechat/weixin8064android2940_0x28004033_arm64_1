package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f111887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f111888e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(String str, jb jbVar) {
        super(0);
        this.f111887d = str;
        this.f111888e = jbVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eib);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = this.f111887d;
        if (!(str == null || str.length() == 0)) {
            string = str;
        }
        tw4.u7.f(this.f111888e.f111497e, string, fb.f111792a);
        return oh5.f0.f319900a;
    }
}
