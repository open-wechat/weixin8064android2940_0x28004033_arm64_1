package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.EditText;

/* loaded from: classes3.dex */
public final class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavChangeTagUI f95641d;

    /* renamed from: e */
    public final /* synthetic */ String f95642e;

    public p0(FavChangeTagUI favChangeTagUI, String str) {
        this.f95641d = favChangeTagUI;
        this.f95642e = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FavChangeTagUI favChangeTagUI = this.f95641d;
        EditText editText = favChangeTagUI.f94758e;
        if (editText == null) {
            kotlin.jvm.internal.o.o("coreEditText");
            throw null;
        }
        String string = editText.getText().toString();
        if (kotlin.jvm.internal.o.b(string, this.f95642e)) {
            favChangeTagUI.finish();
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("change_name", string);
        favChangeTagUI.setResult(-1, intent);
        favChangeTagUI.finish();
        return true;
    }
}
