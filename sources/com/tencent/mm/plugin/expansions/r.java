package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class r implements lz.g {

    /* renamed from: a */
    public final /* synthetic */ s f94228a;

    public r(s sVar) {
        this.f94228a = sVar;
    }

    @Override // lz.g
    public void a(sv4.c cVar) {
        m2.j("MicroMsg.exp.ExpansionsGlobal", "#onSuccess, expansions is ready", null);
        this.f94228a.f94229d.apply(Boolean.TRUE);
    }
}
