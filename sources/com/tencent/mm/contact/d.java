package com.tencent.mm.contact;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.DoingInitContactEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public class d implements kt4.a {

    /* renamed from: g */
    public static final d f61766g = new d();

    /* renamed from: d */
    public volatile boolean f61767d;

    /* renamed from: e */
    public volatile boolean f61768e;

    /* renamed from: f */
    public final boolean f61769f;

    public d() {
        this.f61769f = true;
        final b0 b0Var = b0.f50648d;
        IListener<DoingInitContactEvent> iListener = new IListener<DoingInitContactEvent>(b0Var) { // from class: com.tencent.mm.contact.ContactUpgradeHelper$1
            {
                this.__eventId = -1611655951;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((DoingInitContactEvent) iEvent).f51440g.f212907a;
                if (i16 == 1) {
                    m2.j("MicroMsg.ContactUpgradeHelper", "do init start", null);
                    this.f61764d.f61767d = true;
                } else if (i16 == 2) {
                    m2.j("MicroMsg.ContactUpgradeHelper", "do init end", null);
                    this.f61764d.f61767d = false;
                }
                return false;
            }
        };
        this.f61768e = j1.u().d().o(y2.USERINFO_CONTACT_UPDATE_USERNAME_BOOLEAN_SYNC, false);
        iListener.alive();
        boolean zL = qy1.d.g().l("clicfg_db_opt_mode_on", true, true, true);
        this.f61769f = zL;
        m2.j("MicroMsg.ContactUpgradeHelper", "defalutOptOpen:%b", Boolean.valueOf(zL));
    }

    public boolean a() {
        return this.f61768e && this.f61769f;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        if (this.f61767d) {
            m2.j("MicroMsg.ContactUpgradeHelper", "refreshUserName, init doing", null);
            return;
        }
        if (this.f61768e) {
            m2.j("MicroMsg.ContactUpgradeHelper", "refreshUserName, updateUserNameFlag is already done!", null);
            return;
        }
        m2.j("MicroMsg.ContactUpgradeHelper", "checkUpgrade", null);
        this.f61767d = true;
        ((t0) t0.f344539d).p(new c(this));
    }
}
