package com.tencent.mm.plugin.fts;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.lc;

/* loaded from: classes9.dex */
public class e0 implements lc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f129205a;

    public e0(d0 d0Var) {
        this.f129205a = d0Var;
    }

    @Override // nt0.lc
    public boolean a() {
        m2.s("MicroMsg.FTS.PluginFTS", "HERE UninitForUEH is called! stg:%s ", this.f129205a.f129185f);
        d0.B = true;
        this.f129205a.sa();
        return true;
    }
}
