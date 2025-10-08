package com.tencent.mm.pluginsdk.ui.chat;

import nt0.kc;

/* loaded from: classes3.dex */
public final class w6 implements v9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n7 f180292a;

    public w6(n7 n7Var) {
        this.f180292a = n7Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v9
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", "fullTextWetypeGuideHolder onclick, hasRed:" + z16, null);
        zp4.a aVar = zp4.a.f446791a;
        n7 n7Var = this.f180292a;
        if (z16) {
            aVar.b(9, n7Var.f180120b.getChattingContext() != null ? n7Var.e() : null, n7Var.A, n7Var.j().b());
        } else {
            aVar.b(7, n7Var.f180120b.getChattingContext() != null ? n7Var.e() : null, n7Var.A, n7Var.j().b());
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v9
    public void b(boolean z16) {
        nq4.i iVar = nq4.i.f313373a;
        com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").putLong("mmkv_key_full_text_config_insert_last_time", kc.a());
        com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").putLong("mmkv_key_full_text_config_insert_count", com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").getLong("mmkv_key_full_text_config_insert_count", 0L) + 1);
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", "fullTextWetypeGuideHolder onExposure, hasRed:" + z16, null);
        zp4.a aVar = zp4.a.f446791a;
        n7 n7Var = this.f180292a;
        if (z16) {
            aVar.b(8, n7Var.f180120b.getChattingContext() != null ? n7Var.e() : null, n7Var.A, n7Var.j().b());
        } else {
            aVar.b(6, n7Var.f180120b.getChattingContext() != null ? n7Var.e() : null, n7Var.A, n7Var.j().b());
        }
    }
}
