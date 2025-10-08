package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import wq4.ln2;

/* loaded from: classes.dex */
public final class v6 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ln2 f97132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f97134f;

    public v6(ln2 ln2Var, kotlin.jvm.internal.h0 h0Var, String str) {
        this.f97132d = ln2Var;
        this.f97133e = h0Var;
        this.f97134f = str;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        ln2 ln2Var = this.f97132d;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share showWindow " + ln2Var.getString(0) + " cancel", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share showWindow " + ln2Var.getString(0) + " to " + stringArrayListExtra, null);
        kotlin.jvm.internal.h0 h0Var = this.f97133e;
        CharSequence charSequence = (CharSequence) h0Var.f292782d;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        String str = this.f97134f;
        if (str == null || str.length() == 0) {
            return;
        }
        ((b45.u5) p53.s1.a()).ma((String) h0Var.f292782d, str);
    }
}
