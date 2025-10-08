package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public class ka implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectDelRoomManagerUI f61345d;

    public ka(SelectDelRoomManagerUI selectDelRoomManagerUI) {
        this.f61345d = selectDelRoomManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectDelRoomManagerUI selectDelRoomManagerUI = this.f61345d;
        if (!selectDelRoomManagerUI.f61029w) {
            Intent intent = new Intent();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectDelRoomManagerUI.f61041r);
            intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
            selectDelRoomManagerUI.setResult(-1, intent);
            selectDelRoomManagerUI.finish();
            return true;
        }
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(selectDelRoomManagerUI.f61039p);
        StringBuilder sb6 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(selectDelRoomManagerUI.f61041r);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Set set = nt0.b2.f314095a;
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            String strF0 = !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0()) ? d3VarN.F0() : e2VarG0 != null ? e2VarG0.I0(d3VarN.h1()) : null;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                strF0 = d3VarN.F0();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                strF0 = d3VarN.k2();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                strF0 = d3VarN.h1();
            }
            sb6.append(strF0);
            sb6.append("\u3001");
        }
        if (sb6.length() > 0) {
            sb6.deleteCharAt(sb6.length() - 1);
        }
        tw4.e1.t(selectDelRoomManagerUI, selectDelRoomManagerUI.getString(R.string.i4d, sb6), "", new ia(this), new ja(this));
        return true;
    }
}
