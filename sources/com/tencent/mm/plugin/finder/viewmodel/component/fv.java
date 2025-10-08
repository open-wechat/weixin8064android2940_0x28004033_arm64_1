package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.Result;
import kotlin.ResultKt;
import wq4.eh2;

/* loaded from: classes2.dex */
public final class fv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final fv f126399d = new fv();

    public fv() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        eh2 eh2Var = new eh2();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_POPUP_CLIENT_FREQ_CONFIG_STRING_SYNC, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m311constructorimpl(eh2Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "initFinderPopupClientFreqConfig expose_quota=" + eh2Var.getInteger(0) + ",expose_interval=" + eh2Var.getInteger(1) + '!', null);
        return eh2Var;
    }
}
