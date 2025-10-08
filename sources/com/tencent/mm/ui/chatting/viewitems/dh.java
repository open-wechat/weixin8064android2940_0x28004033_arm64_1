package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;
import wq4.xe6;

/* loaded from: classes7.dex */
public class dh implements vt0.p0 {

    /* renamed from: a */
    public final /* synthetic */ kh f190815a;

    /* renamed from: b */
    public final /* synthetic */ rn0.a f190816b;

    public dh(eh ehVar, kh khVar, rn0.a aVar) {
        this.f190815a = khVar;
        this.f190816b = aVar;
    }

    @Override // vt0.p0
    public void a(String str, xe6 xe6Var) {
        vn0.e eVarDa;
        String str2 = xe6Var.f414246f;
        kh khVar = this.f190815a;
        TextView textView = khVar.f191660k;
        if (textView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgWxaDynamicFrom", "viewHolder.appbrandUpdateTv is null, return", null);
            return;
        }
        String str3 = (String) textView.getTag();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgWxaDynamicFrom", "oriShareKey is null, return", null);
            return;
        }
        if (str3.equals(str)) {
            khVar.f191660k.setVisibility(0);
            khVar.f191660k.setText(xe6Var.f414246f);
            TextView textView2 = khVar.f191660k;
            textView2.setTextColor(com.tencent.mm.sdk.platformtools.x8.e(xe6Var.f414247g, textView2.getCurrentTextColor()));
            rn0.a aVar = this.f190816b;
            if (aVar.f347174n == 0 && xe6Var.f414249i == 1 && (eVarDa = ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(str)) != null && eVarDa.field_btnState == 1) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347171k)) {
                    khVar.f191668s.setVisibility(8);
                } else {
                    khVar.f191668s.setVisibility(0);
                    khVar.f191668s.setText(aVar.f347171k);
                }
            }
        }
    }
}
