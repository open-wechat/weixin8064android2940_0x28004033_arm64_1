package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f99354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f99355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99356f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f99357g;

    public z0(l1 l1Var, LinkedList linkedList, c75.s0 s0Var, FinderItem finderItem) {
        this.f99354d = l1Var;
        this.f99355e = linkedList;
        this.f99356f = s0Var;
        this.f99357g = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$refreshRealNameRecommendAvatarLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1.n(this.f99354d);
        LinkedList linkedList = this.f99355e;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "click recommendAvatarLayout:%d", Integer.valueOf(linkedList.size()));
        Context context = this.f99356f.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.z7) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.z7.class)).D3(this.f99357g, linkedList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$refreshRealNameRecommendAvatarLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
