package b45;

import android.database.Cursor;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.ui.contact.z4 implements ht4.x0 {

    /* renamed from: n, reason: collision with root package name */
    public Cursor f11960n;

    public a(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, boolean z18) {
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
        Cursor cursor = this.f11960n;
        if (cursor != null) {
            return cursor.getCount();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConvBoxTransmitUI.ConvBoxTransmitAdapter", "getCount: dataCursor == null ", null);
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (!this.f11960n.moveToPosition(i16)) {
            return null;
        }
        com.tencent.mm.ui.contact.item.c0 c0Var = new com.tencent.mm.ui.contact.item.c0(i16);
        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
        p3Var.convertFrom(this.f11960n);
        rg0.j1.i();
        c0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(p3Var.l1()));
        if (c0Var.A == null) {
            rg0.j1.i();
            c0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(p3Var.l1()));
        }
        c0Var.f193914e = this.f194114f;
        return c0Var;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvBoxTransmitUI.ConvBoxTransmitAdapter", "finish!", null);
        Cursor cursor = this.f11960n;
        if (cursor != null) {
            cursor.close();
            this.f11960n = null;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvBoxTransmitUI.ConvBoxTransmitAdapter", "resetData", null);
        Cursor cursor = this.f11960n;
        if (cursor != null) {
            cursor.close();
            this.f11960n = null;
        }
        this.f11960n = ((com.tencent.mm.storage.q3) n8.b().s()).s(1, this.f194328m, "conversationboxservice", -1);
    }
}
