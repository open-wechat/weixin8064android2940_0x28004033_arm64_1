package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class yd implements hx4.v1 {

    /* renamed from: a */
    public final /* synthetic */ View f193115a;

    /* renamed from: b */
    public final /* synthetic */ CharSequence f193116b;

    /* renamed from: c */
    public final /* synthetic */ zd f193117c;

    public yd(zd zdVar, View view, CharSequence charSequence) {
        this.f193117c = zdVar;
        this.f193115a = view;
        this.f193116b = charSequence;
    }

    @Override // hx4.v1
    public void a(int i16, Long l16) {
        com.tencent.mm.sdk.platformtools.x3.h(new xd(this, l16, i16));
    }
}
