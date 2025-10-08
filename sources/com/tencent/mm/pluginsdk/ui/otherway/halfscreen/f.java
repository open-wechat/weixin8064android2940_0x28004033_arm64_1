package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import com.tencent.mm.pluginsdk.ui.otherway.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements com.tencent.mm.pluginsdk.ui.otherway.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f180525a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y60.g f180526b;

    public f(ArrayList arrayList, y60.g gVar) {
        this.f180525a = arrayList;
        this.f180526b = gVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.a
    public void a(u data) {
        o.g(data, "data");
        this.f180525a.remove(data);
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.a
    public void b(WeakReference weakReference) {
        this.f180526b.f430160k = weakReference;
    }
}
