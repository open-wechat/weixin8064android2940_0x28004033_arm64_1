package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.os.SystemClock;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNotHookReceiveUI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes10.dex */
public class uf extends a implements ym.e {

    /* renamed from: e */
    public tf f188217e;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (nt0.b2.J(this.f186947d.v())) {
            HashMap map = (HashMap) this.f186947d.g().getIntent().getSerializableExtra("key_red_packet_preview_extraInfo");
            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).da(this.f186947d.g(), map, new rf(this));
            i13.i.f266219a = UUID.randomUUID().toString();
            i13.i.f266220b = SystemClock.elapsedRealtime() / 1000;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
        com.tencent.mm.plugin.luckymoney.model.p3.f136835a = null;
        com.tencent.mm.plugin.luckymoney.model.i iVar = com.tencent.mm.plugin.luckymoney.model.p3.f136836b;
        if (iVar != null) {
            iVar.e();
            com.tencent.mm.plugin.luckymoney.model.p3.f136836b = null;
        }
        i13.i.a(3);
        i13.i.f266219a = null;
        i13.i.f266221c = null;
        i13.i.f266220b = -1L;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
        com.tencent.mm.plugin.luckymoney.model.p3.f136835a = null;
        com.tencent.mm.plugin.luckymoney.model.i iVar = com.tencent.mm.plugin.luckymoney.model.p3.f136836b;
        if (iVar != null) {
            iVar.e();
            com.tencent.mm.plugin.luckymoney.model.p3.f136836b = null;
        }
        i13.i.a(3);
        i13.i.f266219a = null;
        i13.i.f266221c = null;
        i13.i.f266220b = -1L;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("RedPacketPreviewComponent", "onChattingExitAnimStart", null);
        tf tfVar = this.f188217e;
        if (tfVar != null) {
            tfVar.b();
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK == null || weakReferenceK.get() == null || weakReferenceK.get() == null) {
                return;
            }
            try {
                if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).sa()) {
                    Class<?> cls = ((Activity) weakReferenceK.get()).getClass();
                    com.tencent.mm.plugin.luckymoney.ui.hd hdVar = LuckyMoneyNewReceiveUI.F1;
                    if (cls == LuckyMoneyNewReceiveUI.class) {
                        ((Activity) weakReferenceK.get()).finish();
                    }
                } else {
                    Class<?> cls2 = ((Activity) weakReferenceK.get()).getClass();
                    int i16 = LuckyMoneyNotHookReceiveUI.F1;
                    if (cls2 == LuckyMoneyNotHookReceiveUI.class) {
                        ((Activity) weakReferenceK.get()).finish();
                    }
                }
            } catch (ClassNotFoundException unused) {
                com.tencent.mm.sdk.platformtools.m2.j("RedPacketPreviewComponent", "onChattingExitAnimStart throw exception", null);
            }
        }
    }
}
