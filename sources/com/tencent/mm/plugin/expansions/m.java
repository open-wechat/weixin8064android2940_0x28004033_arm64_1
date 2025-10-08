package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class m implements lz.g {

    /* renamed from: a */
    public final /* synthetic */ n f94219a;

    public m(n nVar) {
        this.f94219a = nVar;
    }

    @Override // lz.g
    public void a(sv4.c cVar) {
        m2.j("MicroMsg.exp.ExpansionsGlobal", "#onSuccess, expansions is ready", null);
        this.f94219a.f94223d.apply(1);
    }
}
