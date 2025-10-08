package com.tencent.mm.plugin.finder.view;

import android.os.Bundle;
import wq4.zt0;

/* loaded from: classes9.dex */
public final class il implements pp2.g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f124365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f124366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w2 f124367c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f124368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f124369e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zt0 f124370f;

    public il(String str, Bundle bundle, w2 w2Var, int i16, kotlin.jvm.internal.f0 f0Var, zt0 zt0Var) {
        this.f124365a = str;
        this.f124366b = bundle;
        this.f124367c = w2Var;
        this.f124368d = i16;
        this.f124369e = f0Var;
        this.f124370f = zt0Var;
    }

    @Override // pp2.g5
    public final void a(pp2.ua uaVar) {
        String strO0 = ((b32.s1) uaVar).field_v5username;
        if (strO0 == null) {
            strO0 = "";
        }
        if (strO0.length() == 0) {
            strO0 = ((b32.s1) uaVar).O0();
        }
        com.tencent.mm.plugin.finder.assist.p8.f96987a.d(strO0, this.f124365a, null, new kl(this.f124366b, this.f124367c), null, true, this.f124368d, this.f124369e.f292775d, this.f124370f);
    }
}
