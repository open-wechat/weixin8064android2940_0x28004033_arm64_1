package com.tencent.mm.plugin.address.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class f1 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o20.g f70171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f70172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f70173f;

    public f1(o20.g gVar, m1 m1Var, TextView textView) {
        this.f70171d = gVar;
        this.f70172e = m1Var;
        this.f70173f = textView;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectAddressDialog", "loc result: " + z16 + ", lng:" + f16 + ", lat:" + f17, null);
        m1 m1Var = this.f70172e;
        o20.g gVar = this.f70171d;
        if (z16) {
            ((ru0.g) ((n20.e) gVar).aa()).b(new o20.h(f17, f16, true), m1Var.F);
        } else {
            this.f70173f.setText(R.string.iei);
        }
        ((n20.e) gVar).getClass();
        ru0.p.d().k(m1Var.E);
        return false;
    }
}
