package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113257d;

    /* renamed from: e */
    public final /* synthetic */ z2 f113258e;

    /* renamed from: f */
    public final /* synthetic */ TextView f113259f;

    public u2(kotlin.jvm.internal.c0 c0Var, z2 z2Var, TextView textView) {
        this.f113257d = c0Var;
        this.f113258e = z2Var;
        this.f113259f = textView;
    }

    public static final void a(kotlin.jvm.internal.c0 c0Var, z2 z2Var, TextView textView) {
        jp1 liveInfo;
        int i16 = !c0Var.f292771d ? 1 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterNextLiveInfoWidget", "CgiFinderAudienceReserveLiveNotification do op=" + i16, null);
        String str = z2Var.f113750b.X().f355576a;
        el0 el0Var = z2Var.f113750b;
        FinderObject finderObject = el0Var.X().f355581f;
        long j16 = 0;
        long id6 = finderObject != null ? finderObject.getId() : 0L;
        FinderObject finderObject2 = el0Var.X().f355581f;
        if (finderObject2 != null && (liveInfo = finderObject2.getLiveInfo()) != null) {
            j16 = liveInfo.getLong(0);
        }
        i62.b bVar = new i62.b(str, 2, i16, null, 8, id6, Long.valueOf(j16));
        Context context = z2Var.f113754f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        bVar.q(context, z2Var.f113749a.getContext().getResources().getString(R.string.f9y), 500L);
        bVar.j().K(new t2(i16, c0Var, textView, z2Var));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$updateNextLiveInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.c0 c0Var = this.f113257d;
        boolean z16 = c0Var.f292771d;
        TextView textView = this.f113259f;
        z2 z2Var = this.f113258e;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(z2Var.f113749a.getContext(), 1, true);
            i1Var.O1 = true;
            i1Var.f198461i = new r2(z2Var);
            i1Var.f198469q = new s2(c0Var, z2Var, textView);
            i1Var.u();
        } else {
            a(c0Var, z2Var, textView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$updateNextLiveInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
