package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final IListener f136815a;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f136815a = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.model.LuckMoneyEffectResourceMgr$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16;
                CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
                dl.s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
                if (s2Var == null || (i16 = s2Var.f214046a) != 53) {
                    return false;
                }
                Integer numValueOf = Integer.valueOf(i16);
                dl.s2 s2Var2 = checkResUpdateCacheFileEvent.f51400g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "luckyMoney resource file update, type: %s, subType: %s, filePath: %s", numValueOf, Integer.valueOf(s2Var2.f214047b), s2Var2.f214048c);
                if (x8.K0(s2Var2.f214048c) || !w6.k(s2Var2.f214048c)) {
                    return false;
                }
                String str = s2Var2.f214048c;
                int i17 = s2Var2.f214046a;
                int i18 = s2Var2.f214047b;
                IListener iListener = o0.f136815a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "start saveEffectResource %s %s %s", str, Integer.valueOf(i17), Integer.valueOf(i18));
                ot4.d.b(new n0(str, i17, i18), "LuckMoneyEffectResourceMgr_saveEffectResource");
                return false;
            }
        };
    }
}
