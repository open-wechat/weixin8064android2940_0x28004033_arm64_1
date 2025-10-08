package com.tencent.mm.ui.chatting.viewitems;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class fm implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ hm f191045d;

    public fm(hm hmVar) {
        this.f191045d = hmVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        hm hmVar = this.f191045d;
        String str = hmVar.f191425g ? hmVar.f191428m : String.format("%s:%s", hmVar.f191426h, hmVar.f191427i);
        com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, str, str, null);
        co.a.makeText(hmVar.f191422d.g(), R.string.st, 0).show();
    }
}
