package com.unionpay;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public final class t implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204696a;

    public t(UPPayWapActivity uPPayWapActivity) {
        this.f204696a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) {
        UPPayWapActivity uPPayWapActivity = this.f204696a;
        if (uPPayWapActivity != null) {
            SharedPreferences.Editor editorEdit = uPPayWapActivity.getSharedPreferences("UnionPayPluginEx.pref", 0).edit();
            editorEdit.remove(str);
            editorEdit.commit();
        }
        if (b0Var != null) {
            ((y) b0Var).a(UPPayWapActivity.E6("0", oa.b.SUCCESS, null));
        }
    }
}
