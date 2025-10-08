package com.tencent.mm.plugin.finder.profile.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import java.util.ArrayList;
import tw4.u7;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class o0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f117781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f117782e;

    public o0(rv1 rv1Var, s1 s1Var) {
        this.f117781d = rv1Var;
        this.f117782e = s1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ClipData clipDataNewPlainText = ClipData.newPlainText("Label", this.f117781d.getString(4));
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
        u7.m(this.f117782e.f117849b, "\u5df2\u590d\u5236noticeId");
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
