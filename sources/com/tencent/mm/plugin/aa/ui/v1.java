package com.tencent.mm.plugin.aa.ui;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v1 extends com.tencent.mm.ui.contact.e5 {

    /* renamed from: n, reason: collision with root package name */
    public String[] f68627n;

    /* renamed from: o, reason: collision with root package name */
    public Cursor f68628o;

    /* renamed from: p, reason: collision with root package name */
    public String f68629p;

    public v1(MMBaseSelectContactUI mMBaseSelectContactUI, ArrayList arrayList) {
        super(mMBaseSelectContactUI, null, true, 0);
        if (arrayList != null) {
            this.f68627n = x8.d1(arrayList);
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f68628o;
        if (cursor == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (!this.f68628o.moveToPosition(i16)) {
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f68628o);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        uVar.f193914e = true;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public void k() {
        super.k();
        Cursor cursor = this.f68628o;
        if (cursor != null) {
            cursor.close();
            this.f68628o = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectSearchContactItem", "doSearch: %s", str);
        h();
        this.f68629p = str;
        Cursor cursor = this.f68628o;
        if (cursor != null) {
            cursor.close();
            this.f68628o = null;
        }
        if (!x8.K0(this.f68629p) && this.f68627n != null) {
            rg0.j1.i();
            this.f68628o = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().V(this.f68627n, "@all.chatroom", this.f68629p, new LinkedList(), null);
        }
        notifyDataSetChanged();
        f(str, true);
    }
}
