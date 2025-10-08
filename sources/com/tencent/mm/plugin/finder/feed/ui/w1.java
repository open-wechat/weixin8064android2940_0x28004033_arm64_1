package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f104837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f104838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f104839f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCommentUI f104840g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f104841h;

    public w1(FinderItem finderItem, long j16, int i16, FinderCommentUI finderCommentUI, Context context) {
        this.f104837d = finderItem;
        this.f104838e = j16;
        this.f104839f = i16;
        this.f104840g = finderCommentUI;
        this.f104841h = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderItem finderItem = this.f104837d;
        intent.putExtra("feed_object_id", finderItem.getId());
        intent.putExtra("mention_id", this.f104838e);
        intent.putExtra("mention_create_time", this.f104839f);
        int i16 = FinderCommentUI.D;
        FinderCommentUI finderCommentUI = this.f104840g;
        finderCommentUI.getClass();
        intent.putExtra("from_scene", j42.i0.C(finderItem.getFeedObject()) ? 1 : a20.f118939a.W0());
        intent.putExtra("from_comment_ui", true);
        jz.f126821y1.c(this.f104841h, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jd(finderCommentUI, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
