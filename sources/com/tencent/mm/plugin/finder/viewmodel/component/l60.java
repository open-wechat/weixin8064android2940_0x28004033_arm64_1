package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l60 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ al2 f126985a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f126986b;

    /* renamed from: c */
    public final /* synthetic */ p60 f126987c;

    public l60(al2 al2Var, BaseFinderFeed baseFinderFeed, p60 p60Var) {
        this.f126985a = al2Var;
        this.f126986b = baseFinderFeed;
        this.f126987c = p60Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        String strC3;
        FinderItem feedObject;
        oh5.l[] lVarArr = new oh5.l[7];
        al2 al2Var = this.f126985a;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2Var == null || (string2 = al2Var.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string2);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
        BaseFinderFeed baseFinderFeed = this.f126986b;
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        String userName = null;
        lVarArr[4] = new oh5.l("session_buffer", baseFinderFeed != null ? baseFinderFeed.c0() : null);
        Activity context = this.f126987c.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s60 s60Var = (s60) zVar.a((AppCompatActivity) context).e(s60.class);
        if (s60Var != null) {
            strC3 = s60Var.C3(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
        } else {
            strC3 = null;
        }
        lVarArr[5] = new oh5.l("current_language", strC3);
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null) {
            userName = feedObject.getUserName();
        }
        lVarArr[6] = new oh5.l("my_finder_username", userName);
        return ph5.c1.j(lVarArr);
    }
}
