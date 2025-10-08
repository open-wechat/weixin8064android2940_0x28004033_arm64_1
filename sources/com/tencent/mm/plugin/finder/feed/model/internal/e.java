package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f102111d;

    /* renamed from: e */
    public final /* synthetic */ w0 f102112e;

    /* renamed from: f */
    public final /* synthetic */ List f102113f;

    /* renamed from: g */
    public final /* synthetic */ BaseFeedLoader f102114g;

    /* renamed from: h */
    public final /* synthetic */ q3 f102115h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f102116i;

    /* renamed from: m */
    public final /* synthetic */ IResponse f102117m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, w0 w0Var, List list, BaseFeedLoader baseFeedLoader, q3 q3Var, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102111d = hVar;
        this.f102112e = w0Var;
        this.f102113f = list;
        this.f102114g = baseFeedLoader;
        this.f102115h = q3Var;
        this.f102116i = lVar;
        this.f102117m = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f102111d;
        w0 w0Var = this.f102112e;
        if (hVar.calculateIndex(w0Var) != -1) {
            x0 x0VarMergeInsertData = hVar.mergeInsertData(this.f102113f, hVar.calculateIndex(w0Var));
            this.f102114g.getDispatcher().d(x0VarMergeInsertData.f102198a, x0VarMergeInsertData.f102199b);
            q3 q3Var = this.f102115h;
            q3Var.f352591d = x0VarMergeInsertData;
            q3Var.f352595h = x0VarMergeInsertData.f102199b;
            di5.l lVar = this.f102116i;
            if (lVar != null) {
                lVar.invoke(this.f102117m);
            }
        }
        return oh5.f0.f319900a;
    }
}
