package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class eo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f106553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ no f106554e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(String str, no noVar) {
        super(0);
        this.f106553d = str;
        this.f106554e = noVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = this.f106553d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "showConsumeFailDialog, errMsg".concat(string == null ? "null" : string), null);
        Context context = this.f106554e.f3734d.getContext();
        if (string == null || string.length() == 0) {
            string = context.getResources().getString(R.string.ek7);
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(string);
        r1Var.n(context.getResources().getString(R.string.dhn));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
