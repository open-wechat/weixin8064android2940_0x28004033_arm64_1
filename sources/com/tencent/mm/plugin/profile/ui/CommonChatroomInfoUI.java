package com.tencent.mm.plugin.profile.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.c0;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import es2.z;
import fs2.t;
import nt0.n8;
import oq4.l;
import yf3.t0;
import yf3.u0;
import yf3.w0;

/* loaded from: classes7.dex */
public class CommonChatroomInfoUI extends MMBaseSelectContactUI {
    public d3 D;
    public u0 E;
    public w0 F;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        if (this.E == null) {
            this.E = new u0(this, this.B, this.D);
        }
        return this.E;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        if (this.F == null) {
            this.F = new w0(this, this.B, this.D);
        }
        return this.F;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        int i16 = this.D.I;
        return i16 == 1 ? getString(R.string.bcy) : i16 == 2 ? getString(R.string.bcx) : getString(R.string.bd2);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        c0 c0Var = (c0) this.f193522e.getAdapter().getItem(i16);
        if (c0Var != null) {
            if ((d3.d4(c0Var.A.h1()) || d3.e4(c0Var.A.h1())) && !i9.GlobalWeCom.k(view.getContext(), null)) {
                return;
            }
            l.u(this, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", c0Var.A.h1()).putExtra("finish_direct", true), null);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = ((o3) n8.b().r()).n(getIntent().getStringExtra("Select_Talker_Name"), true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        u0 u0Var = this.E;
        u0Var.getClass();
        t tVar = new t();
        tVar.f233111c = u0Var.f435977n.h1();
        tVar.f233121m = u0Var;
        tVar.f233122n = u0Var.f435978o;
        tVar.f233110b = 6;
        tVar.f233120l = new t0(null);
        ((d0) ((z) n0.c(z.class))).ob(2, tVar);
    }
}
