package com.tencent.mm.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import dl.f00;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.p56;

/* loaded from: classes7.dex */
public class fh implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f195492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f195493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f195494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f195495g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f195496h;

    public fh(ServiceNotifySettingsUI serviceNotifySettingsUI, boolean z16, boolean z17, LinkedList linkedList, int i16) {
        this.f195496h = serviceNotifySettingsUI;
        this.f195492d = z16;
        this.f195493e = z17;
        this.f195494f = linkedList;
        this.f195495g = i16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        nt0.n8.e().s(1176, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifySettingsUI", "onSceneEnd(BatchSwitchServiceNotifyOption), errType : %s, errCode : %s, errMsg : %s.", Integer.valueOf(i16), Integer.valueOf(i17), str);
        LinkedList linkedList = this.f195494f;
        if (i16 == 0 && i17 == 0) {
            mw0.i iVarA = mw0.l.f307374a.a("name_wxa");
            for (int i18 = 0; i18 < linkedList.size(); i18++) {
                p56 p56Var = (p56) linkedList.get(i18);
                if (iVarA != null && p56Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(p56Var.f407133f)) {
                    iVarA.f(p56Var.f407133f, p56Var.f407132e == 1);
                }
            }
            return;
        }
        tw4.u7.makeText(this.f195496h, R.string.hd9, 0).show();
        if (this.f195492d) {
            com.tencent.mm.storage.r2 r2VarQ = nt0.n8.b().q();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC;
            boolean z16 = this.f195493e;
            r2VarQ.x(y2Var, Boolean.valueOf(z16));
            mh0.g.f304931a.i("USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC", z16);
            ((tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class)).B3(new Object());
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            p56 p56Var2 = (p56) it.next();
            UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
            String str2 = p56Var2.f407133f;
            f00 f00Var = updateWxaOptionsEvent.f52268g;
            f00Var.f212766a = str2;
            f00Var.f212767b = 1;
            f00Var.f212768c = this.f195495g;
            updateWxaOptionsEvent.e();
        }
    }
}
