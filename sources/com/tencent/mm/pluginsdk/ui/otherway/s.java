package com.tencent.mm.pluginsdk.ui.otherway;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f180559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f180560b;

    public s(ArrayList arrayList, t tVar) {
        this.f180559a = arrayList;
        this.f180560b = tVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.a
    public void a(u data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f180559a.remove(data);
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.a
    public void b(WeakReference weakReference) {
        y60.g gVar = this.f180560b.f180575k;
        if (gVar != null) {
            gVar.f430160k = weakReference;
        }
    }
}
