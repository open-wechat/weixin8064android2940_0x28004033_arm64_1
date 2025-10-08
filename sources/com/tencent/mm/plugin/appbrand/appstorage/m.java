package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes4.dex */
public class m implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f71862d;

    public m(n nVar) {
        this.f71862d = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = new k();
        kVar.field_key = (String) obj;
        kVar.field_data = (String) obj2;
        super/*ht4.l0*/.replace(kVar);
        return null;
    }
}
