package com.tencent.mm.plugin.finder.service;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f118609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(l3 l3Var) {
        super(0);
        this.f118609d = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Set set = this.f118609d.f118686s;
        kotlin.jvm.internal.o.f(set, "access$getEnterFinderActivity$p(...)");
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) it.next();
            if (kotlin.jvm.internal.o.b(appCompatActivity.getClass(), FinderHomeAffinityUI.class)) {
                appCompatActivity.moveTaskToBack(true);
                break;
            }
        }
        return oh5.f0.f319900a;
    }
}
