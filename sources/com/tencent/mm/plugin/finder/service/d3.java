package com.tencent.mm.plugin.finder.service;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f118586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(l3 l3Var) {
        super(0);
        this.f118586d = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        l3 l3Var = this.f118586d;
        try {
            Set set = l3Var.f118686s;
            kotlin.jvm.internal.o.f(set, "access$getEnterFinderActivity$p(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                kotlin.jvm.internal.o.d(appCompatActivity);
                if (l3Var.ga(appCompatActivity)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: clear exceptional finder ui, ui = " + appCompatActivity2.getClass().getSimpleName(), null);
                appCompatActivity2.setResult(0);
                appCompatActivity2.finishAffinity();
            }
            Set<Activity> set2 = l3Var.f118690w;
            kotlin.jvm.internal.o.f(set2, "access$getEnteredNonFinderActivity$p(...)");
            for (Activity activity : set2) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: clear exceptional non finder ui, ui = " + activity.getClass().getSimpleName(), null);
                activity.setResult(0);
                activity.finishAffinity();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "checkClearFinderTask2: crash,", th6);
            ah0.z.a(np2.b.f313277b, "clearFinderTaskCrash2", false, null, null, false, false, new c3(th6), 60, null);
        }
        return oh5.f0.f319900a;
    }
}
