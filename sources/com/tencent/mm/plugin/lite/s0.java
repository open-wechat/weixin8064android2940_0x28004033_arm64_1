package com.tencent.mm.plugin.lite;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class s0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135539a;

    public s0(w wVar, String str) {
        this.f135539a = str;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.MMWxaLiteAppCenter", "createStore appId: %s fail.", this.f135539a);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "createStore appId: %s success.", this.f135539a);
    }
}
