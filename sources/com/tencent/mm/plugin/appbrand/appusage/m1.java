package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;

/* loaded from: classes6.dex */
public class m1 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f72108d;

    public m1(p1 p1Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f72108d = rVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        com.tencent.mm.ipcinvoker.r rVar = this.f72108d;
        if (rVar != null) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeString(str);
            parcelObtain.writeInt(u0Var.f264843b);
            Object obj = u0Var.f264845d;
            parcelObtain.writeString(obj == null ? null : obj.toString());
            rVar.a(parcelObtain);
        }
    }
}
