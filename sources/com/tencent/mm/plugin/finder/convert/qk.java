package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class qk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ long f98665d;

    /* renamed from: e */
    public final /* synthetic */ String f98666e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.protobuf.g f98667f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f98668g;

    /* renamed from: h */
    public final /* synthetic */ rk f98669h;

    public qk(long j16, String str, com.tencent.mm.protobuf.g gVar, c75.s0 s0Var, rk rkVar) {
        this.f98665d = j16;
        this.f98666e = str;
        this.f98667f = gVar;
        this.f98668g = s0Var;
        this.f98669h = rkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLikeConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        long j16 = this.f98665d;
        intent.putExtra("feed_object_id", j16);
        intent.putExtra("feed_object_nonceId", this.f98666e);
        intent.putExtra("key_show_jump_entry", false);
        com.tencent.mm.protobuf.g gVar = this.f98667f;
        intent.putExtra("key_like_buffer", com.tencent.mm.sdk.platformtools.x8.l(gVar != null ? gVar.g() : null));
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = this.f98668g.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.getClass();
        j42.z.a(intent, 0, null, 3, null);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderShareFeedDetailUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderShareFeedDetailUI2", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderShareFeedDetailUI2", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f98669h.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLikeConvert", "go detail, jumpFeedId:" + j16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLikeConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
