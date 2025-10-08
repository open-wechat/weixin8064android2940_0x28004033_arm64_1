package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class mo implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so f112527d;

    public mo(so soVar) {
        this.f112527d = soVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        if (str != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            so soVar = this.f112527d;
            if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444362f).getValue())) {
                so.N3(soVar, "gameLiveCoverUrl", str);
            }
        }
        return oh5.f0.f319900a;
    }
}
