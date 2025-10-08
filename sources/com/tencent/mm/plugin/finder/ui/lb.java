package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class lb implements fs0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f121782a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderPostRouterUI f121783b;

    public lb(Intent intent, FinderPostRouterUI finderPostRouterUI) {
        this.f121782a = intent;
        this.f121783b = finderPostRouterUI;
    }

    @Override // fs0.e
    public void a(Activity context, int i16, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "start template post, enter album", null);
        intent.putExtras(this.f121782a);
        FinderPostRouterUI finderPostRouterUI = this.f121783b;
        intent.putExtra("key_finder_context_id", finderPostRouterUI.f121003u);
        intent.putExtra("key_finder_session_id", finderPostRouterUI.f121004v);
        intent.putExtra("key_finder_post_id", finderPostRouterUI.f121002t);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", finderPostRouterUI.f121007y);
        intent.putExtra("KEY_FINDER_POST_MUSIC_FEEDID", finderPostRouterUI.f121008z);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", finderPostRouterUI.f121005w);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", finderPostRouterUI.f121006x);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", finderPostRouterUI.A);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", finderPostRouterUI.E);
        intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", finderPostRouterUI.F);
        intent.putExtra("KEY_FINDER_MEMBER_VIDEO", finderPostRouterUI.G);
        rj2.t.f346601a.e(context, intent, 3, false, i16);
    }
}
