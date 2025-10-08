package com.tencent.mm.plugin.finder.ui;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class ki extends com.tencent.mm.plugin.finder.extension.reddot.za {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121762d;

    public ki(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121762d = finderShareFeedRelUI;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.za
    public void a(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var) {
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121762d;
        String str = finderShareFeedRelUI.f121137z;
        StringBuilder sb6 = new StringBuilder("[MENU_ID_PROFILE] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (!(j9Var != null && j9Var.f99557a)) {
            finderShareFeedRelUI.r7().f429272j.setVisibility(4);
            return;
        }
        kr2 kr2Var = j9Var.f99558b;
        int i16 = kr2Var != null ? kr2Var.f403373e : 0;
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLPersonalCenter");
        if (kr2VarG0 != null) {
            i16 = kr2VarG0.f403373e;
        }
        kr2 kr2Var2 = j9Var.f99558b;
        if (!(kr2Var2 != null && kr2Var2.f403372d == 2) || i16 <= 0) {
            finderShareFeedRelUI.r7().f429272j.setVisibility(4);
            return;
        }
        TextView personalCenterRedCount = finderShareFeedRelUI.r7().f429272j;
        kotlin.jvm.internal.o.f(personalCenterRedCount, "personalCenterRedCount");
        personalCenterRedCount.setVisibility(0);
        personalCenterRedCount.setText(com.tencent.mm.plugin.finder.assist.w2.a(i16));
        AppCompatActivity context = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        personalCenterRedCount.setBackgroundResource(Float.compare(is4.a.q(context), is4.a.z(context)) > 0 ? i16 < 10 ? R.drawable.b5b : R.drawable.b5e : i16 < 10 ? R.drawable.b5c : R.drawable.b5d);
        ViewGroup.LayoutParams layoutParams = personalCenterRedCount.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (i16 < 10) {
            layoutParams2.setMarginStart(0);
            layoutParams2.setMarginEnd((int) finderShareFeedRelUI.getContext().getResources().getDimension(R.dimen.f36462bl));
            layoutParams2.gravity = 8388613;
        } else {
            layoutParams2.gravity = 8388611;
            layoutParams2.setMarginStart((int) finderShareFeedRelUI.getContext().getResources().getDimension(R.dimen.f36506cn));
            layoutParams2.setMarginEnd(0);
        }
        personalCenterRedCount.setLayoutParams(layoutParams2);
        FinderShareFeedRelUI.l7(finderShareFeedRelUI, 1);
    }
}
