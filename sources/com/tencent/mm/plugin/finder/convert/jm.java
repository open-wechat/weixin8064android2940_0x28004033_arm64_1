package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class jm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f98119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lm f98120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm(com.tencent.mm.plugin.finder.feed.j8 j8Var, lm lmVar) {
        super(0);
        this.f98119d = j8Var;
        this.f98120e = lmVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.convert.FinderLongVideoConvert$tmpRecyclerView$2$1$2] */
    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = new RecyclerView(this.f98119d.getActivity(), null);
        final lm lmVar = this.f98120e;
        recyclerView.setAdapter(new im(new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderLongVideoConvert$tmpRecyclerView$2$1$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return lmVar;
            }
        }, (ArrayList) ((oh5.n) lmVar.Y).getValue()));
        return recyclerView;
    }
}
