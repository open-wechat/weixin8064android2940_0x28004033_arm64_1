package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes4.dex */
public class l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f71853d;

    public l(n nVar) {
        this.f71853d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k kVar = new k();
        kVar.field_key = (String) obj;
        if (super/*ht4.l0*/.get(kVar, new String[0])) {
            return kVar.field_data;
        }
        return null;
    }
}
