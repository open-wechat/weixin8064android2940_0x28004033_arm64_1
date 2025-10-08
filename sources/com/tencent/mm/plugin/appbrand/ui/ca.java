package com.tencent.mm.plugin.appbrand.ui;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class ca implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f84399e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fa f84400f;

    public ca(fa faVar, String str, String str2) {
        this.f84400f = faVar;
        this.f84398d = str;
        this.f84399e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        fa faVar = this.f84400f;
        HashMap map = faVar.f84485f;
        String str = this.f84398d;
        ea eaVar = (ea) map.get(str);
        if (eaVar == null) {
            eaVar = new ea(faVar, faVar.getContext());
            eaVar.f84458d = str;
            eaVar.a();
            faVar.addView(eaVar);
            map.put(str, eaVar);
        }
        eaVar.f84459e = this.f84399e;
        eaVar.a();
    }
}
