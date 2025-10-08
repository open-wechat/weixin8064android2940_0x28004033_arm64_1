package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;

/* loaded from: classes8.dex */
public class i1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ j1 f72055d;

    public i1(j1 j1Var) {
        this.f72055d = j1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcel parcel = (Parcel) obj;
        this.f72055d.f72078e.f72141d.doNotify(parcel.readString(), parcel.readInt(), parcel.readString());
    }
}
