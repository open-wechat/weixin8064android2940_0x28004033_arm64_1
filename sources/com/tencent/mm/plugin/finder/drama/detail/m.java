package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;
import wq4.m31;
import wq4.sb2;
import wq4.tb2;
import wq4.zh4;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderNativeDramaDetailTabUIC f99484d;

    /* renamed from: e */
    public final /* synthetic */ tb2 f99485e;

    /* renamed from: f */
    public final /* synthetic */ long f99486f;

    /* renamed from: g */
    public final /* synthetic */ long f99487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC, tb2 tb2Var, long j16, long j17) {
        super(1);
        this.f99484d = finderNativeDramaDetailTabUIC;
        this.f99485e = tb2Var;
        this.f99486f = j16;
        this.f99487g = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null) {
            int i16 = fVar.f66520a;
            String str = "loadingView";
            String str2 = "loadingLayout";
            int i17 = 0;
            tb2 tb2Var = this.f99485e;
            FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC = this.f99484d;
            if (i16 == 0 && fVar.f66521b == 0) {
                Activity context = finderNativeDramaDetailTabUIC.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((h) zVar.a((AppCompatActivity) context).a(h.class)).B3((tb2) ((m31) fVar.f66523d).getCustom(1));
                FrameLayout frameLayout = finderNativeDramaDetailTabUIC.f99450w;
                if (frameLayout == null) {
                    kotlin.jvm.internal.o.o("loadingLayout");
                    throw null;
                }
                frameLayout.setVisibility(8);
                finderNativeDramaDetailTabUIC.k4().setOnClickListener(null);
                com.tencent.mm.protobuf.f resp = fVar.f66523d;
                kotlin.jvm.internal.o.f(resp, "resp");
                String str3 = "native_drama_init_position";
                int intExtra = finderNativeDramaDetailTabUIC.getIntent().getIntExtra("native_drama_init_position", 0);
                String str4 = "native_drama_enter_promotion_comment_scene";
                int intExtra2 = finderNativeDramaDetailTabUIC.getIntent().getIntExtra("native_drama_enter_promotion_comment_scene", -1);
                LinkedList list = ((m31) resp).getList(2);
                finderNativeDramaDetailTabUIC.f99453z = list;
                if (list != null) {
                    int i18 = 0;
                    for (Object obj2 : list) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            c0.p();
                            throw null;
                        }
                        sb2 sb2Var = (sb2) obj2;
                        StringBuilder sb6 = new StringBuilder();
                        zh4 zh4Var = (zh4) sb2Var.getCustom(i17);
                        sb6.append(zh4Var != null ? zh4Var.getInteger(i17) : i17);
                        sb6.append('-');
                        zh4 zh4Var2 = (zh4) sb2Var.getCustom(i17);
                        sb6.append(zh4Var2 != null ? zh4Var2.getInteger(1) : 0);
                        i iVar = new i(finderNativeDramaDetailTabUIC, sb6.toString());
                        FinderNativeDramaDetailEpisodeFragment finderNativeDramaDetailEpisodeFragment = new FinderNativeDramaDetailEpisodeFragment();
                        Bundle bundle = new Bundle();
                        bundle.putLong("native_drama_id", tb2Var.getLong(0));
                        bundle.putInt("native_drama_consumer_mode", tb2Var.getInteger(8));
                        bundle.putLong("native_drama_object_id", this.f99486f);
                        bundle.putInt(str3, intExtra);
                        bundle.putLong("native_drama_enter_object_id", this.f99487g);
                        bundle.putInt(str4, intExtra2);
                        bundle.putByteArray("native_drama_range", sb2Var.toByteArray());
                        finderNativeDramaDetailEpisodeFragment.setArguments(bundle);
                        FinderTabUIC.D3(finderNativeDramaDetailTabUIC, i18, iVar, finderNativeDramaDetailEpisodeFragment, false, 8, null);
                        finderNativeDramaDetailTabUIC = finderNativeDramaDetailTabUIC;
                        str3 = str3;
                        str4 = str4;
                        intExtra2 = intExtra2;
                        i18 = i19;
                        str = str;
                        i17 = 0;
                        tb2Var = tb2Var;
                        str2 = str2;
                    }
                }
                String str5 = str;
                String str6 = str2;
                FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC2 = finderNativeDramaDetailTabUIC;
                LinkedList linkedList = finderNativeDramaDetailTabUIC2.f99453z;
                if (linkedList == null || linkedList.isEmpty()) {
                    FrameLayout frameLayout2 = finderNativeDramaDetailTabUIC2.f99450w;
                    if (frameLayout2 == null) {
                        kotlin.jvm.internal.o.o(str6);
                        throw null;
                    }
                    frameLayout2.setVisibility(0);
                    View view = finderNativeDramaDetailTabUIC2.f99451x;
                    if (view == null) {
                        kotlin.jvm.internal.o.o(str5);
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewK4 = finderNativeDramaDetailTabUIC2.k4();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewK4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewK4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewK4, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                finderNativeDramaDetailTabUIC2.m4(intExtra);
            } else {
                l lVar = new l(finderNativeDramaDetailTabUIC, tb2Var);
                finderNativeDramaDetailTabUIC.getClass();
                FrameLayout frameLayout3 = finderNativeDramaDetailTabUIC.f99450w;
                if (frameLayout3 == null) {
                    kotlin.jvm.internal.o.o("loadingLayout");
                    throw null;
                }
                frameLayout3.setVisibility(0);
                View view2 = finderNativeDramaDetailTabUIC.f99451x;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("loadingView");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewK42 = finderNativeDramaDetailTabUIC.k4();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewK42, arrayList4.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewK42.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewK42, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderNativeDramaDetailTabUIC.k4().setOnClickListener(new n(lVar));
            }
        }
        return f0.f319900a;
    }
}
