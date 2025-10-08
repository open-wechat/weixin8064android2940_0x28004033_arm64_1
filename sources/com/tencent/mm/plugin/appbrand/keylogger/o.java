package com.tencent.mm.plugin.appbrand.keylogger;

import android.content.Context;
import java.util.Map;

/* loaded from: classes8.dex */
public class o implements y81.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f79296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z81.a f79297b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f79298c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KeyStepAnalyserDetailActivity f79299d;

    public o(KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity, Map map, z81.a aVar, Context context) {
        this.f79299d = keyStepAnalyserDetailActivity;
        this.f79296a = map;
        this.f79297b = aVar;
        this.f79298c = context;
    }

    @Override // y81.l
    public void a(y81.m mVar) {
        int type = mVar.f432848a.getType();
        y81.g gVar = mVar.f432848a;
        int iB = gVar.b();
        Integer numValueOf = Integer.valueOf(iB);
        Map map = this.f79296a;
        z81.a aVar = map.containsKey(numValueOf) ? (z81.a) map.get(Integer.valueOf(iB)) : this.f79297b;
        y81.a aVarB = mVar.b();
        KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity = this.f79299d;
        Context context = this.f79298c;
        if (type == 1) {
            z81.c cVar = new z81.c(context);
            cVar.setStep((z81.b) keyStepAnalyserDetailActivity.f79250u.get(((y81.h) mVar.b()).f432836b));
            aVar.addView(cVar);
            return;
        }
        z81.a aVar2 = new z81.a(context, type == 3);
        if (map.size() > 0) {
            aVar2.setHasBorder(true);
        }
        if (aVarB != null) {
            aVar2.setStep((z81.b) keyStepAnalyserDetailActivity.f79250u.get(((y81.h) aVarB).f432836b));
        }
        aVar.addView(aVar2);
        map.put(Integer.valueOf(gVar.c()), aVar2);
    }
}
