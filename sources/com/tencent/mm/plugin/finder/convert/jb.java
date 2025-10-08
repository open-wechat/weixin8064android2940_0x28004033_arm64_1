package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordListParcelable;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ee2;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class jb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f98077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98078f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f98079g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ od f98080h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ee2 f98081i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f98082m;

    public jb(c75.s0 s0Var, String str, BaseFinderFeed baseFinderFeed, com.tencent.mm.protobuf.g gVar, od odVar, ee2 ee2Var, com.tencent.mm.protobuf.g gVar2) {
        this.f98076d = s0Var;
        this.f98077e = str;
        this.f98078f = baseFinderFeed;
        this.f98079g = gVar;
        this.f98080h = odVar;
        this.f98081i = ee2Var;
        this.f98082m = gVar2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshHotSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_search_query", this.f98077e);
        intent.putExtra("key_search_is_from_feed_list", true);
        intent.putExtra("key_search_feed_id", this.f98078f.getFeedObject().getId());
        com.tencent.mm.protobuf.g gVar = this.f98079g;
        if (gVar != null) {
            intent.putExtra("key_search_session_buffer", gVar.g());
        }
        this.f98080h.getClass();
        ee2 ee2Var = this.f98081i;
        LinkedList list = ee2Var.getList(1);
        SearchHotWordListParcelable searchHotWordListParcelableA = !(list != null && list.size() == 0) ? SearchHotWordListParcelable.CREATOR.a((vl2) ee2Var.getCustom(0), 0, ee2Var.getList(1)) : null;
        if (searchHotWordListParcelableA != null) {
            intent.putExtra("key_search_hot_word_info", searchHotWordListParcelableA);
        }
        com.tencent.mm.protobuf.g gVar2 = this.f98082m;
        if (gVar2 != null) {
            intent.putExtra("key_search_hot_word_buffer", gVar2.g());
        }
        intent.putExtra("key_entrance_type", 8);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = this.f98076d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Jb(context, null, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshHotSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
