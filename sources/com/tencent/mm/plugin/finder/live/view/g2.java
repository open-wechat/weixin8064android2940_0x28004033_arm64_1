package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.na4;

/* loaded from: classes3.dex */
public final class g2 implements ab2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i2 f109963a;

    public g2(i2 i2Var) {
        this.f109963a = i2Var;
    }

    @Override // ab2.a
    public void a() {
        View view = this.f109963a.f110009m;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView$inviteWidget$2$2", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView$inviteWidget$2$2", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ab2.a
    public boolean b() {
        return this.f109963a.f110042g;
    }

    @Override // ab2.a
    public void c(boolean z16, int i16, na4 na4Var) {
        View view = this.f109963a.f110009m;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        int i17 = i16 > 0 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView$inviteWidget$2$2", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView$inviteWidget$2$2", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
