package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class sb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusLikeListActivity f164318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(TextStatusLikeListActivity textStatusLikeListActivity) {
        super(0);
        this.f164318d = textStatusLikeListActivity;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f164318d.findViewById(R.id.j8i);
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        ViewPager viewPager = (ViewPager) q5.b.a(viewFindViewById, R.id.kod);
        if (viewPager != null) {
            return new l54.f(frameLayout, frameLayout, viewPager);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(R.id.kod)));
    }
}
