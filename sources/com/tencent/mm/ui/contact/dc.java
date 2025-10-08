package com.tencent.mm.ui.contact;

import android.database.Cursor;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class dc extends z4 {

    /* renamed from: n, reason: collision with root package name */
    public final String f193742n;

    /* renamed from: o, reason: collision with root package name */
    public Cursor f193743o;

    public dc(MMBaseSelectContactUI mMBaseSelectContactUI, String str) {
        super(mMBaseSelectContactUI, new ArrayList(), false, false);
        this.f193742n = str;
        t();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f193743o.getCount();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (i16 < 0 || !this.f193743o.moveToPosition(i16)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SpecialContactAdapter", "create Data Item Error position=%d", Integer.valueOf(i16));
            return null;
        }
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f193743o);
        uVar.f(d3Var);
        uVar.f193914e = this.f194114f;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SpecialContactAdapter", "finish!", null);
        Cursor cursor = this.f193743o;
        if (cursor != null) {
            cursor.close();
            this.f193743o = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        t();
        h();
        notifyDataSetChanged();
    }

    public final void t() {
        rg0.j1.i();
        this.f193743o = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().x(this.f193742n, "", this.f194328m);
    }
}
