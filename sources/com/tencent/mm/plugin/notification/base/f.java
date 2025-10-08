package com.tencent.mm.plugin.notification.base;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class f implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f143608d;

    public f(j jVar) {
        this.f143608d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        j jVar = this.f143608d;
        if (!jVar.f143616c) {
            return false;
        }
        m2.j("MicroMsg.AbstractSendMsgFailNotification", "mCheckMsgExistTimer, before check msgList.size:%d, successList.size:%d, failedList.size:%d", Integer.valueOf(jVar.f143614a.b()), Integer.valueOf(jVar.f143618e.size()), Integer.valueOf(jVar.f143619f.size()));
        jVar.s();
        m2.j("MicroMsg.AbstractSendMsgFailNotification", "mCheckMsgExistTimer, after check msgList.size:%d, successList.size:%d, failedList.size:%d", Integer.valueOf(jVar.f143614a.b()), Integer.valueOf(jVar.f143618e.size()), Integer.valueOf(jVar.f143619f.size()));
        if (jVar.f143614a.b() > 0) {
            jVar.z();
            return true;
        }
        jVar.u();
        return true;
    }
}
