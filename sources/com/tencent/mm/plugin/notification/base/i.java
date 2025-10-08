package com.tencent.mm.plugin.notification.base;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class i implements d4 {

    /* renamed from: d */
    public final /* synthetic */ g73.a f143612d;

    /* renamed from: e */
    public final /* synthetic */ j f143613e;

    public i(j jVar, g73.a aVar) {
        this.f143613e = jVar;
        this.f143612d = aVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        j jVar = this.f143613e;
        ArrayList arrayList = jVar.f143618e;
        g73.a aVar = this.f143612d;
        if (arrayList.contains(aVar)) {
            return true;
        }
        ArrayList arrayList2 = jVar.f143619f;
        if (arrayList2.contains(aVar) || !jVar.f143614a.f143624a.contains(aVar)) {
            return true;
        }
        m2.j("MicroMsg.AbstractSendMsgFailNotification", "msgIdTalker:%s send timeout, move this message to fail list, continue send next message", aVar.toString());
        arrayList2.add(aVar);
        jVar.f143620g.add(aVar);
        if (jVar.f143618e.size() + arrayList2.size() >= jVar.f143614a.b()) {
            jVar.u();
            return true;
        }
        x3.i(new h(jVar, jVar.f143614a.a()), 200L);
        return true;
    }
}
