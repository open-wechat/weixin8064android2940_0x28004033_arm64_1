package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.RefreshMainUIMultitalkIconEvent;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import java.util.List;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f140738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f140739e;

    public d(c cVar, c0 c0Var) {
        this.f140739e = cVar;
        this.f140738d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140739e;
        if (cVar.f140713a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onEnterMultiTalk", null);
            MultiTalkGroup multiTalkGroupA = cVar.a(this.f140738d);
            com.tencent.mm.plugin.multitalk.model.v0 v0Var = cVar.f140713a;
            v0Var.getClass();
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_mutex_adjust, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onEnterMultiTalk: %s checkInVoip %b isIPCallStarted %b isIPCallStarted %b", com.tencent.mm.plugin.multitalk.model.o2.b(multiTalkGroupA), Boolean.valueOf(zNa), Boolean.valueOf(nd4.p0.d()), Boolean.valueOf(nd4.p0.f()));
            if (zNa) {
                boolean z16 = nd4.p0.d() || nd4.p0.f();
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "onEnterMultiTalk isInVoip %b ipcall %b voip %b", Boolean.valueOf(z16), Boolean.valueOf(nd4.p0.d()), Boolean.valueOf(nd4.p0.f()));
                    v0Var.f(false, false);
                    return;
                }
            }
            RefreshMainUIMultitalkIconEvent refreshMainUIMultitalkIconEvent = new RefreshMainUIMultitalkIconEvent();
            refreshMainUIMultitalkIconEvent.f52019g.f213782a = 1;
            refreshMainUIMultitalkIconEvent.e();
            com.tencent.mm.plugin.multitalk.model.u0.d(true);
            if (v0Var.f141368s != k83.e4.Inviting) {
                v0Var.D(k83.e4.Starting);
                v0Var.e(multiTalkGroupA, Boolean.TRUE);
            }
            if (v0Var.x() && v0Var.c0(multiTalkGroupA)) {
                r83.g gVar = r83.g.f343355a;
                gVar.a(v0Var.v());
                if (!TextUtils.isEmpty(multiTalkGroupA.f67482d)) {
                    String groupId = multiTalkGroupA.f67482d;
                    kotlin.jvm.internal.o.g(groupId, "groupId");
                    r83.g.f343361g = groupId;
                }
                List list = multiTalkGroupA.f67487i;
                if (list != null) {
                    gVar.c(list);
                }
                v0Var.H();
            }
        }
    }
}
