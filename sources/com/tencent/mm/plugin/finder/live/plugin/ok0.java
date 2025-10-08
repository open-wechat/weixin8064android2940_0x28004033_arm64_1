package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ok0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f107738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin) {
        super(0);
        this.f107738d = finderVisitorRoleChooserPlugin;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f107738d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eho);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        k4Var.e3(context, string);
        return oh5.f0.f319900a;
    }
}
