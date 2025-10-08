package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class oo implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so f112730d;

    public oo(so soVar) {
        this.f112730d = soVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (!md2.k4.f304092a.T1((hu1) obj)) {
            so soVar = this.f112730d;
            String str = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444369p).getValue();
            if (str != null) {
                so.N3(soVar, "liveMode", str);
            }
        }
        return oh5.f0.f319900a;
    }
}
