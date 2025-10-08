package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;

/* loaded from: classes.dex */
public final class w6 implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f97163b;

    public w6(kotlin.jvm.internal.h0 h0Var, String str) {
        this.f97162a = h0Var;
        this.f97163b = str;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1 && i16 == 1015) {
            kotlin.jvm.internal.h0 h0Var = this.f97162a;
            CharSequence charSequence = (CharSequence) h0Var.f292782d;
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            String str = this.f97163b;
            if (str == null || str.length() == 0) {
                return;
            }
            ((b45.u5) p53.s1.a()).ma((String) h0Var.f292782d, str);
        }
    }
}
