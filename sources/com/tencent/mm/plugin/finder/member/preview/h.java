package com.tencent.mm.plugin.finder.member.preview;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.hn0;
import wq4.um0;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f114303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f114304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f114305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f114306g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, c2 c2Var, FinderRefreshLayout finderRefreshLayout, String str) {
        super(1);
        this.f114303d = jVar;
        this.f114304e = c2Var;
        this.f114305f = finderRefreshLayout;
        this.f114306g = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList<um0> linkedList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderRefreshLayout finderRefreshLayout = this.f114305f;
        ArrayList arrayList = null;
        if (fVar == null || !fVar.b()) {
            StringBuilder sb6 = new StringBuilder("#loadMoreData fail error=");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            m2.j("Finder.FinderMemberPreviewFeedItemUIC", sb6.toString(), null);
            finderRefreshLayout.f(false);
        } else {
            hn0 hn0Var = (hn0) fVar.f66523d;
            j jVar = this.f114303d;
            if (hn0Var != null && (linkedList = hn0Var.f400910d) != null) {
                arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                for (um0 um0Var : linkedList) {
                    kotlin.jvm.internal.o.d(um0Var);
                    arrayList.add(new kf2.b(um0Var, true, jVar.f114324q == 1, this.f114306g));
                }
            }
            if (arrayList != null) {
                jVar.f114315e.addAll(arrayList);
                c2 c2Var = this.f114304e;
                if (c2Var != null) {
                    c2Var.notifyItemRangeInserted(jVar.f114315e.size() - arrayList.size(), arrayList.size());
                }
            }
            hn0 hn0Var2 = (hn0) fVar.f66523d;
            jVar.f114316f = hn0Var2.f400911e;
            if (hn0Var2.f400912f == 1) {
                finderRefreshLayout.f(true);
            } else {
                finderRefreshLayout.h();
            }
        }
        return finderRefreshLayout;
    }
}
