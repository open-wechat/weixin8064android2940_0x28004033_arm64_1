package com.tencent.mm.plugin.notification.base;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g73.a f143610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f143611e;

    public h(j jVar, g73.a aVar) {
        this.f143611e = jVar;
        this.f143610d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        ArrayList arrayList;
        j jVar = this.f143611e;
        jVar.getClass();
        g73.a aVarA = this.f143610d;
        do {
            String strA = aVarA.a();
            long j16 = aVarA.f236580a;
            if (jVar.b(strA, j16)) {
                jVar.v(aVarA.a(), j16);
                e4 e4Var = new e4(new i(jVar, aVarA), false);
                e4Var.c(1800000L, 1800000L);
                jVar.f143621h.add(e4Var);
                return;
            }
            arrayList = jVar.f143619f;
            arrayList.add(aVarA);
            jVar.z();
            aVarA = jVar.f143614a.a();
        } while (aVarA.f236580a > 0);
        m2.e("MicroMsg.AbstractSendMsgFailNotification", "tryResendNextMsg error, finalMsgId is -1, may be resend finish", null);
        if (jVar.f143618e.size() + arrayList.size() >= jVar.f143614a.b()) {
            jVar.u();
        }
    }
}
