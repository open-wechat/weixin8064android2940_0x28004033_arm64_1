package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderDataLoader;
import com.tencent.mm.plugin.finder.profile.view.FinderFollowMoreView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes2.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117741a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f117742b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117743c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f117744d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderDataLoader f117745e;

    /* renamed from: f, reason: collision with root package name */
    public List f117746f;

    public k0(View header, AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117741a = activity;
        this.f117742b = oh5.h.a(new j0(header));
        this.f117743c = oh5.h.a(new f0(this));
        this.f117744d = oh5.h.a(new e0(this));
        this.f117745e = new FinderDataLoader(null, 1, null);
    }

    public final FinderFollowMoreView a() {
        return (FinderFollowMoreView) ((oh5.n) this.f117743c).getValue();
    }

    public final void b() {
        List list = this.f117746f;
        if (list == null || list.isEmpty()) {
            a().setVisibility(8);
            return;
        }
        oh5.g gVar = this.f117742b;
        FrameLayout sendMsgBtn = ((y32.k0) ((oh5.n) gVar).getValue()).M0;
        kotlin.jvm.internal.o.f(sendMsgBtn, "sendMsgBtn");
        FrameLayout finderProfileFollowBtn = ((y32.k0) ((oh5.n) gVar).getValue()).E;
        kotlin.jvm.internal.o.f(finderProfileFollowBtn, "finderProfileFollowBtn");
        FrameLayout finderProfileEnterpriseBtn = ((y32.k0) ((oh5.n) gVar).getValue()).f429236x;
        kotlin.jvm.internal.o.f(finderProfileEnterpriseBtn, "finderProfileEnterpriseBtn");
        if (sendMsgBtn.getVisibility() == 0 && finderProfileFollowBtn.getVisibility() == 0 && finderProfileEnterpriseBtn.getVisibility() == 0) {
            FinderFollowMoreView finderFollowMoreViewA = a();
            WeImageView weImageView = finderFollowMoreViewA.f117578f;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("arrowIv");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = is4.a.h(finderFollowMoreViewA.getContext(), R.dimen.f36546dr);
        }
        a().setAlpha(0.0f);
        a().animate().alpha(1.0f).setDuration(200L).start();
        a().setVisibility(0);
    }
}
