package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.MenuItem;
import java.io.IOException;
import org.json.JSONException;
import org.xml.sax.SAXException;

/* loaded from: classes7.dex */
public class p0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public gt f192023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f192024e;

    public p0(q0 q0Var) {
        this.f192024e = q0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException, SAXException, NumberFormatException, IOException {
        gt gtVar = this.f192023d;
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItem", "context item select failed, null dataTag", null);
            return;
        }
        q0 q0Var = this.f192024e;
        a0 a0Var = q0Var.f192139u;
        if ((a0Var instanceof ip) || (a0Var instanceof pp) || (a0Var instanceof yh)) {
            a0Var.L(menuItem, q0Var.f192125d, gtVar);
        } else {
            a0Var.K(menuItem, q0Var.f192125d, gtVar.f180291a);
        }
        ((com.tencent.mm.ui.chatting.component.ud) ((hx4.w0) q0Var.f192125d.f315255c.a(hx4.w0.class))).j0(menuItem, i16, q0Var.f192139u, this.f192023d);
        q0Var.f192132n = menuItem.getItemId();
        q0Var.f192133o = i16;
        r55.r rVar = q0Var.f192130i;
        if (rVar != null) {
            rVar.a();
        }
        r55.r rVar2 = q0Var.f192131m;
        if (rVar2 != null) {
            rVar2.a();
        }
    }
}
