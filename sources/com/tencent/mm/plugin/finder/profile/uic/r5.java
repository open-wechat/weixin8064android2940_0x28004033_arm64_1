package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class r5 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q5 f117275e;

    public r5(FinderProfileFeedUIC finderProfileFeedUIC, q5 q5Var) {
        this.f117274d = finderProfileFeedUIC;
        this.f117275e = q5Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        JSONObject jSONObjectJ1 = null;
        sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
        if (j5Var == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117274d;
        if (baseFinderFeed != null) {
            jSONObjectJ1 = baseFinderFeed.J1();
            jSONObjectJ1.put("tab_seat", FinderProfileAllLayoutUIC.f116492v.a(finderProfileFeedUIC.getContext(), baseFinderFeed.getFeedObject().getProfileTabScene()));
            AppCompatActivity activity = finderProfileFeedUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int i17 = 1;
            if (activity.getIntent().getIntExtra("key_click_avatar_type", 0) != 1 && activity.getIntent().getIntExtra("key_enter_profile_type", 0) != 11) {
                i17 = activity.getIntent().getBooleanExtra("key_is_from_slide", false) ? 2 : 3;
            }
            jSONObjectJ1.put("enter_profile_method", i17);
        }
        FinderProfileFeedUIC finderProfileFeedUIC2 = this.f117274d;
        FinderProfileFeedLoader feedLoader = finderProfileFeedUIC2.getFeedLoader();
        q5 q5Var = this.f117275e;
        finderProfileFeedUIC2.onClickFeed(feedLoader, j5Var, i16, holder, q5Var.X(), q5Var.Y(), finderProfileFeedUIC.getFeedLoader().getDataListJustForAdapter(), jSONObjectJ1);
    }
}
