package com.tencent.mm.ui.contact;

import android.database.Cursor;
import java.util.List;

/* loaded from: classes7.dex */
public class yb extends z4 implements ht4.x0 {

    /* renamed from: n, reason: collision with root package name */
    public Cursor f194314n;

    public yb(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, boolean z18) {
        super(mMBaseSelectContactUI, list, z16, z17, z18);
        s();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a(this);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f194314n;
        if (cursor != null) {
            return cursor.getCount();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConvBoxTransmitUI.SnsSelectFromConvBoxAdapter", "getCount: dataCursor == null ", null);
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (!this.f194314n.moveToPosition(i16)) {
            return null;
        }
        com.tencent.mm.ui.contact.item.f0 f0Var = new com.tencent.mm.ui.contact.item.f0(i16);
        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
        p3Var.convertFrom(this.f194314n);
        rg0.j1.i();
        f0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(p3Var.l1()));
        if (f0Var.A == null) {
            rg0.j1.i();
            f0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(p3Var.l1()));
        }
        f0Var.f193914e = true;
        return f0Var;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvBoxTransmitUI.SnsSelectFromConvBoxAdapter", "finish!", null);
        Cursor cursor = this.f194314n;
        if (cursor != null) {
            cursor.close();
            this.f194314n = null;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvBoxTransmitUI.SnsSelectFromConvBoxAdapter", "resetData", null);
        Cursor cursor = this.f194314n;
        if (cursor != null) {
            cursor.close();
            this.f194314n = null;
        }
        this.f194314n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().s(5, this.f194328m, "conversationboxservice", -1);
    }
}
