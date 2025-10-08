package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class p5 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f117221b;

    public p5(FinderProfileFeedUIC finderProfileFeedUIC, sf2.j5 j5Var) {
        this.f117220a = finderProfileFeedUIC;
        this.f117221b = j5Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117220a;
        Activity context = finderProfileFeedUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        Activity context2 = finderProfileFeedUIC.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[1] = new oh5.l("finder_context_id", String.valueOf(((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).f126832o));
        Activity context3 = finderProfileFeedUIC.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", ((jz) zVar2.a((AppCompatActivity) context3).a(jz.class)).f126838r);
        jp1 liveInfo = ((BaseFinderFeed) this.f117221b).getFeedObject().getLiveInfo();
        lVarArr[3] = new oh5.l("live_enter_status", liveInfo != null ? Integer.valueOf(liveInfo.getInteger(2)) : null);
        lVarArr[4] = new oh5.l("share_username", "");
        return ph5.c1.j(lVarArr);
    }
}
