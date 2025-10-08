package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.appbrand.i6;

/* loaded from: classes6.dex */
public class a implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83792d;

    public a(String str) {
        this.f83792d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetOnLineInfoInfoResult getOnLineInfoInfoResult = (GetOnLineInfoInfoResult) obj;
        if (getOnLineInfoInfoResult == null) {
            return;
        }
        i6.a(this.f83792d).f73920p = getOnLineInfoInfoResult.f72930d;
        i6.a(this.f83792d).f73921q = getOnLineInfoInfoResult.f72931e;
        i6.a(this.f83792d).f73922r = getOnLineInfoInfoResult.f72932f;
        i6.a(this.f83792d).f73923s = getOnLineInfoInfoResult.f72933g;
    }
}
