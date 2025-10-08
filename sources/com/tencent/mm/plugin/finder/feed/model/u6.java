package com.tencent.mm.plugin.finder.feed.model;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u6 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public int f102516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileProductLoader f102517e;

    public u6(FinderProfileProductLoader finderProfileProductLoader) {
        this.f102517e = finderProfileProductLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        ArrayList arrayList = null;
        if (!(fVar instanceof gf5.h5)) {
            return null;
        }
        v6 v6Var = new v6(i16, i17, str);
        gf5.h5 h5Var = (gf5.h5) fVar;
        v6Var.setHasMore(h5Var.f240560f);
        LinkedList<gf5.m4> linkedList = h5Var.f240558d;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (gf5.m4 m4Var : linkedList) {
                kotlin.jvm.internal.o.d(m4Var);
                arrayList.add(new sf2.n1(m4Var));
            }
        }
        v6Var.setIncrementList(arrayList);
        v6Var.setLastBuffer(h5Var.f240561g[3] ? h5Var.f240559e : com.tencent.mm.protobuf.g.f181695b);
        v6Var.setPullType(this.f102516d);
        return v6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        String strMd;
        this.f102516d = 2;
        FinderProfileProductLoader finderProfileProductLoader = this.f102517e;
        FragmentActivity activity = finderProfileProductLoader.f101727e.getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null) {
            return null;
        }
        long longExtra = intent.getLongExtra("finder_from_feed_id", 0L);
        if (intent.hasExtra("finder_from_session_buffer")) {
            strMd = intent.getStringExtra("finder_from_session_buffer");
        } else {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            al2 contextObj = finderProfileProductLoader.getContextObj();
            strMd = f3Var.Md(longExtra, contextObj != null ? contextObj.getInteger(7) : 0);
        }
        return new g32.f1(finderProfileProductLoader.f101726d, finderProfileProductLoader.getLastBuffer(), finderProfileProductLoader.getContextObj(), String.valueOf(longExtra), strMd);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        String strMd;
        FinderProfileProductLoader finderProfileProductLoader = this.f102517e;
        FragmentActivity activity = finderProfileProductLoader.f101727e.getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null) {
            return null;
        }
        long longExtra = intent.getLongExtra("finder_from_feed_id", 0L);
        if (intent.hasExtra("finder_from_session_buffer")) {
            strMd = intent.getStringExtra("finder_from_session_buffer");
        } else {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            al2 contextObj = finderProfileProductLoader.getContextObj();
            strMd = f3Var.Md(longExtra, contextObj != null ? contextObj.getInteger(7) : 0);
        }
        return new g32.f1(finderProfileProductLoader.f101726d, null, finderProfileProductLoader.getContextObj(), String.valueOf(longExtra), strMd);
    }
}
