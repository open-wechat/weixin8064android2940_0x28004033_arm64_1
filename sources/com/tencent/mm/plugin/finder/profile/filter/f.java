package com.tencent.mm.plugin.finder.profile.filter;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import org.json.JSONException;
import sf2.d0;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class f implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f116439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCollectionFilterView f116440e;

    public f(WxRecyclerAdapter wxRecyclerAdapter, FinderCollectionFilterView finderCollectionFilterView) {
        this.f116439d = wxRecyclerAdapter;
        this.f116440e = finderCollectionFilterView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - this.f116439d.X();
        d0 d0Var = (d0) holder.f20435i;
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", d0Var.f355304d.getInteger(21));
        ss0 ss0Var = d0Var.f355304d;
        String string = ss0Var.getString(1);
        if (string == null) {
            string = "";
        }
        long j16 = ss0Var.getLong(0);
        m2.j("Finder.FinderCollectionFilterView", "click item pos:" + iX + " topicId " + v.t(j16), null);
        intent.putExtra("key_topic_title", string);
        intent.putExtra("KEY_TOPIC_ID", j16);
        intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", true);
        fz fzVar = jz.f126821y1;
        FinderCollectionFilterView finderCollectionFilterView = this.f116440e;
        Context context = finderCollectionFilterView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        j0 j0Var = (j0) n0.c(j0.class);
        Context context2 = finderCollectionFilterView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.kh(context2, intent);
    }
}
