package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f98401f;

    public nb(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, String str) {
        this.f98399d = s0Var;
        this.f98400e = baseFinderFeed;
        this.f98401f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshMemberVisitant$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        c75.s0 s0Var = this.f98399d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if ((jzVar != null ? jzVar.f126830m : 0) == 172) {
            intent.putExtra("key_member_inlet_source", 28);
        } else {
            intent.putExtra("key_member_inlet_source", 27);
        }
        intent.putExtra("key_member_preview_mode", this.f98400e.getForceMemberPreviewMode() ? 1 : 0);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.zf(context2, intent, this.f98401f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshMemberVisitant$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
