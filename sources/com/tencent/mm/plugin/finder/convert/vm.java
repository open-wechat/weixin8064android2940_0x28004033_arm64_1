package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class vm extends com.tencent.mm.plugin.finder.playlist.d {

    /* renamed from: e, reason: collision with root package name */
    public final String f99099e;

    public vm(String authorFinderUsername) {
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f99099e = authorFinderUsername;
    }

    @Override // com.tencent.mm.plugin.finder.playlist.d, c75.r
    public int e() {
        return R.layout.dhq;
    }

    @Override // com.tencent.mm.plugin.finder.playlist.d
    public void o(c75.s0 holder, ss0 info, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        fk2.x1 x1Var = fk2.x1.f230685a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        fk2.x1.l(x1Var, itemView, "member_zone_collection", 8, 0, ph5.c1.j(new oh5.l("author_finder_username", this.f99099e), new oh5.l("collection_id", ah0.v.t(info.getLong(0))), new oh5.l("collection_location_id", Integer.valueOf(i16))), null, 40, null);
    }
}
