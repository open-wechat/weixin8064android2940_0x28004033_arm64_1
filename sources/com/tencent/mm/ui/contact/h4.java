package com.tencent.mm.ui.contact;

import android.content.Intent;

/* loaded from: classes4.dex */
public class h4 implements r53.x2 {

    /* renamed from: a */
    public final /* synthetic */ i4 f193824a;

    public h4(i4 i4Var) {
        this.f193824a = i4Var;
    }

    @Override // r53.x2
    public void a(boolean z16, String str, String str2) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", str2);
            intent.putExtra("key_has_create_new_group", 1);
            i4 i4Var = this.f193824a;
            i4Var.f193877d.setResult(-1, intent);
            i4Var.f193877d.finish();
        }
    }
}
