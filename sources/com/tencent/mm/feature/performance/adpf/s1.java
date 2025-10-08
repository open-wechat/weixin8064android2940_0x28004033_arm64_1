package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnStatesChanged;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f63540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c70.g f63542f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f63543g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(x1 x1Var, String str, c70.g gVar, boolean z16) {
        super(0);
        this.f63540d = x1Var;
        this.f63541e = str;
        this.f63542f = gVar;
        this.f63543g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        List listF = this.f63540d.f();
        x1 x1Var = this.f63540d;
        String str = this.f63541e;
        c70.g gVar = this.f63542f;
        boolean z16 = this.f63543g;
        synchronized (listF) {
            List listF2 = x1Var.f();
            ArrayList arrayList = new ArrayList();
            Iterator it = listF2.iterator();
            while (it.hasNext()) {
                Object obj = ((b) ((c70.e) it.next())).f63449d;
                c70.b bVar = obj instanceof c70.b ? (c70.b) obj : null;
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                c70.b bVar2 = (c70.b) it5.next();
                if (bVar2.getClass().isAnnotationPresent(AdpfAnno$Callbacks$OnStatesChanged.class)) {
                    Annotation annotation = bVar2.getClass().getAnnotation(AdpfAnno$Callbacks$OnStatesChanged.class);
                    kotlin.jvm.internal.o.d(annotation);
                    String[] strArrFilter = ((AdpfAnno$Callbacks$OnStatesChanged) annotation).filter();
                    if (!(!(strArrFilter.length == 0)) || ph5.z.E(strArrFilter, str)) {
                    }
                }
                bVar2.onStateChanged(gVar, str, z16);
            }
        }
        return oh5.f0.f319900a;
    }
}
