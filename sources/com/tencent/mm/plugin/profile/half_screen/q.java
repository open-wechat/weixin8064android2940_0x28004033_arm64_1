package com.tencent.mm.plugin.profile.half_screen;

import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import wq4.nr;

/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f144754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f144755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f144756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f144757g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144758h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeakReference f144759i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f144760m;

    public q(List list, LinkedList linkedList, List list2, String str, kotlin.jvm.internal.h0 h0Var, WeakReference weakReference, di5.l lVar) {
        this.f144754d = list;
        this.f144755e = linkedList;
        this.f144756f = list2;
        this.f144757g = str;
        this.f144758h = h0Var;
        this.f144759i = weakReference;
        this.f144760m = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f144754d;
        LinkedList linkedList = this.f144755e;
        list.addAll(linkedList);
        int size = linkedList.size();
        List list2 = this.f144756f;
        if (size >= list2.size()) {
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                Object obj = linkedList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                nr nrVar = (nr) obj;
                rf3.h hVar = (rf3.h) list2.get(i16);
                hVar.f344944f = nrVar.getString(0);
                hVar.f344945g = nrVar.getString(1);
            }
        }
        new pv0.r(this.f144757g, new LinkedList(list)).a(new p(this.f144758h, this.f144759i, this.f144760m, this.f144756f, this.f144757g));
    }
}
