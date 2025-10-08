package com.tencent.mm.plugin.multitalk.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.e5;
import java.util.LinkedList;
import java.util.List;
import k83.h1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class x extends e5 {

    /* renamed from: n */
    public String[] f141586n;

    /* renamed from: o */
    public Cursor f141587o;

    /* renamed from: p */
    public String f141588p;

    public x(MMBaseSelectContactUI mMBaseSelectContactUI, String str) {
        super(mMBaseSelectContactUI, null, true, 0);
        List listD1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().d1(str);
        if (listD1 != null) {
            this.f141586n = x8.d1(listD1);
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f141587o;
        if (cursor == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (!this.f141587o.moveToPosition(i16)) {
            return null;
        }
        d3 d3Var = new d3();
        d3Var.convertFrom(this.f141587o);
        h1 h1Var = new h1(i16);
        h1Var.f(d3Var);
        h1Var.f193914e = this.f194114f;
        h1Var.f193925p = this.f141588p;
        return h1Var;
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public void k() {
        super.k();
        Cursor cursor = this.f141587o;
        if (cursor != null) {
            cursor.close();
            this.f141587o = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        m2.j("MicroMsg.multitalk.MultiTalkSelectSearchAdapter", "doSearch: %s", str);
        h();
        this.f141588p = str;
        Cursor cursor = this.f141587o;
        if (cursor != null) {
            cursor.close();
            this.f141587o = null;
        }
        if (!x8.K0(this.f141588p) && this.f141586n != null) {
            this.f141587o = ((u1) ((i3) j1.s(i3.class))).fa().V(this.f141586n, "@all.chatroom", this.f141588p, new LinkedList(), null);
        }
        notifyDataSetChanged();
        f(str, true);
    }
}
