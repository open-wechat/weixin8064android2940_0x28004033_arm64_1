package com.tencent.mm.ui.chatting.component;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f187518d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187519e;

    /* renamed from: f */
    public final /* synthetic */ j f187520f;

    public i(int i16, String str, com.tencent.mm.storage.i8 i8Var, j jVar) {
        this.f187518d = str;
        this.f187519e = i8Var;
        this.f187520f = jVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            StringBuilder sb6 = new StringBuilder("framesetname:");
            String str = this.f187518d;
            sb6.append(str);
            sb6.append(", msg id:");
            com.tencent.mm.storage.i8 i8Var = this.f187519e;
            sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", sb6.toString(), null);
            if (i8Var != null) {
                j jVar = this.f187520f;
                tw4.e1.A(jVar.f186947d.g(), jVar.f186947d.g().getString(R.string.bav), "", jVar.f186947d.g().getString(R.string.boo), jVar.f186947d.g().getString(R.string.sg), new h(i8Var, jVar, str), null, R.color.ch);
            }
        }
    }
}
