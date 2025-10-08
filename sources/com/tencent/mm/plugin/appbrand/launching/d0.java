package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.tipsmsg.AppBrandOnGetTipsMsg;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class d0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f79670d;

    /* renamed from: e */
    public final /* synthetic */ e0 f79671e;

    public d0(e0 e0Var, ArrayList arrayList) {
        this.f79671e = e0Var;
        this.f79670d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return new AppBrandOnGetTipsMsg(this.f79671e.f79692d.f72848d, this.f79670d, false);
    }
}
