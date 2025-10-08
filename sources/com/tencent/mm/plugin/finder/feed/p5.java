package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class p5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f102853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f102854e;

    public p5(LinkedList linkedList, b7 b7Var) {
        this.f102853d = linkedList;
        this.f102854e = b7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = this.f102853d;
        if (!linkedList.isEmpty()) {
            b7 b7Var = this.f102854e;
            Context context = b7Var.f100473d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.ca caVar = (com.tencent.mm.plugin.finder.viewmodel.component.ca) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.ca.class);
            if (caVar != null) {
                FinderItem finderItem = b7Var.f100478i;
                if (finderItem != null) {
                    caVar.U3("Finder.DrawerPresenter", finderItem.getId(), linkedList);
                } else {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
            }
        }
    }
}
