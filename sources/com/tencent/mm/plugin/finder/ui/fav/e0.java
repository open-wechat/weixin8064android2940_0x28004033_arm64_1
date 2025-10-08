package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.s1;
import bv4.n0;
import com.tencent.mm.plugin.finder.feed.ui.FinderCollectionUI;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import ph5.c1;
import sf2.j5;
import wq4.al2;
import wq4.q61;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class e0 extends u {

    /* renamed from: o, reason: collision with root package name */
    public final w f121487o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Activity context, FinderGlobalFavFeedFragment fragment, a presenter, View view) {
        super(context, fragment, presenter, view);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f121487o = new w(this.f121532l);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.u
    public jd0 b() {
        return this.f121487o;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.u
    public FinderGlobalFavLoaderMoreFooter c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new FinderGlobalMixFavCollectionLoaderFooter(context, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.u
    public boolean h(al2 al2Var, View view, int i16, j5 feed) {
        int i17;
        String str;
        sf2.a0 a0Var;
        FinderAuthInfo finderAuthInfo;
        FinderAuthInfo finderAuthInfo2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!(feed instanceof sf2.a0)) {
            return false;
        }
        sf2.a0 a0Var2 = (sf2.a0) feed;
        q61 q61Var = a0Var2.f355242d;
        ss0 ss0Var = (ss0) q61Var.getCustom(2);
        long j16 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        m2.j("FinderGlobalMixFavViewCallback", "click item pos:" + i16 + " topicId " + ah0.v.t(j16) + '}', null);
        ss0 ss0Var2 = (ss0) q61Var.getCustom(2);
        if (ss0Var2 == null) {
            return true;
        }
        if (al2Var != null) {
            bv4.m mVarC = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            i17 = 349;
            str = null;
            a0Var = a0Var2;
            f3.vb((f3) mVarC, al2Var, a0Var2.getItemId(), d(), 0, null, 0L, null, 120, null);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).gc("collection_list_card", "view_clk", c1.j(new oh5.l("comment_scene", 349), new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("collection_id", ah0.v.t(j16)), new oh5.l("sub_tab_type", 2)), 1, false);
        } else {
            i17 = 349;
            str = null;
            a0Var = a0Var2;
        }
        Intent intent = new Intent();
        intent.putExtra("collection_info", ss0Var2.toByteArray());
        s1 s1Var = a0Var.f355243e;
        intent.putExtra("collection_author_username", s1Var != null ? s1Var.O0() : str);
        intent.putExtra("collection_nickname", s1Var != null ? s1Var.G0() : str);
        intent.putExtra("collection_avatar_url", s1Var != null ? s1Var.getAvatarUrl() : str);
        intent.putExtra("collection_authicon_url", (s1Var == null || (finderAuthInfo2 = s1Var.field_authInfo) == null) ? str : finderAuthInfo2.getAuthIconUrl());
        intent.putExtra("collection_authicon_type", (s1Var == null || (finderAuthInfo = s1Var.field_authInfo) == null) ? str : Integer.valueOf(finderAuthInfo.getAuthIconType()));
        intent.putExtra("collection_ref_comment_scene", i17);
        intent.setClass(this.f121521a, FinderCollectionUI.class);
        z22.x.e(intent, view, 0L, false, false, null, 30, null);
        Activity activity = this.f121521a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalMixFavViewCallback", "collectionInfoProcess", "(Lcom/tencent/mm/protocal/protobuf/FinderReportContextObj;Landroid/view/View;ILcom/tencent/mm/plugin/finder/model/FinderCollectInfoFeed;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalMixFavViewCallback", "collectionInfoProcess", "(Lcom/tencent/mm/protocal/protobuf/FinderReportContextObj;Landroid/view/View;ILcom/tencent/mm/plugin/finder/model/FinderCollectInfoFeed;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
