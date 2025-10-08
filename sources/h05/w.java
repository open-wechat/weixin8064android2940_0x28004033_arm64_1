package h05;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.f1;
import ja0.k0;
import nt0.b2;
import nt0.w1;

/* loaded from: classes7.dex */
public final class w implements c75.u {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257326d;

    public w(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257326d = mvvmAddressUIFragment;
    }

    @Override // c75.u
    public boolean F(View itemView, MotionEvent event, c75.c cVar, int i16) {
        g item = (g) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(item, "item");
        if (event.getAction() != 0) {
            return false;
        }
        int rawX = (int) event.getRawX();
        MvvmAddressUIFragment mvvmAddressUIFragment = this.f257326d;
        mvvmAddressUIFragment.D = rawX;
        mvvmAddressUIFragment.E = (int) event.getRawY();
        return false;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        g data = (g) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("onClick ");
        d3 d3Var = data.f257296d;
        sb6.append(d3Var.h1());
        m2.j("MicroMsg.Mvvm.MvvmAddressUIFragment", sb6.toString(), null);
        String strH1 = d3Var.h1();
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strH1);
        if (b2.K(strH1)) {
            intent.putExtra("Is_group_card", true);
        }
        f1.c(intent, strH1);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 4);
        oq4.l.j(this.f257326d.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ((ia0.f1) ((k0) n0.c(k0.class))).Ka(strH1, 10L);
    }

    @Override // c75.u
    public boolean y(View view, c75.c cVar, int i16) throws Resources.NotFoundException {
        MvvmAddressUIFragment mvvmAddressUIFragment;
        o55.r rVar;
        g data = (g) cVar;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(data, "data");
        d3 d3Var = data.f257296d;
        if (d3.b4(d3Var.h1()) || d3.U3(d3Var.h1()) || kotlin.jvm.internal.o.b(w1.s(), d3Var.h1()) || d3.G3(d3Var.h1()) || (rVar = (mvvmAddressUIFragment = this.f257326d).C) == null) {
            return true;
        }
        rVar.g(view, i16, 0L, new j(mvvmAddressUIFragment, data, i16), new k(mvvmAddressUIFragment, data, i16), mvvmAddressUIFragment.D, mvvmAddressUIFragment.E);
        return true;
    }
}
