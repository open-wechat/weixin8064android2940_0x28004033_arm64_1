package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class aq implements hx4.v1 {

    /* renamed from: a */
    public final /* synthetic */ View f190609a;

    /* renamed from: b */
    public final /* synthetic */ CharSequence f190610b;

    /* renamed from: c */
    public final /* synthetic */ bq f190611c;

    public aq(bq bqVar, View view, CharSequence charSequence) {
        this.f190611c = bqVar;
        this.f190609a = view;
        this.f190610b = charSequence;
    }

    @Override // hx4.v1
    public void a(int i16, Long l16) {
        com.tencent.mm.sdk.platformtools.x3.h(new zp(this, l16, i16));
    }
}
