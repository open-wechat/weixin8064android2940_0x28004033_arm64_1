package com.tencent.mm.plugin.finder.playlist;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class h2 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f115417d;

    public h2(q2 q2Var) {
        this.f115417d = q2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListPresenter", "onItemClick: position:" + i16, null);
        e eVar = (e) holder.f20435i;
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", eVar.f115384d.getInteger(21));
        ss0 ss0Var = eVar.f115384d;
        String string = ss0Var.getString(1);
        if (string == null) {
            string = "";
        }
        long j16 = ss0Var.getLong(0);
        intent.putExtra("key_topic_title", string);
        intent.putExtra("KEY_TOPIC_ID", j16);
        intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", true);
        fz fzVar = jz.f126821y1;
        q2 q2Var = this.f115417d;
        fz.e(fzVar, q2Var.f115498a, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(q2Var.f115498a, intent);
    }
}
