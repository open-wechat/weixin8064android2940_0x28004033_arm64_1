package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.LinkedList;
import wq4.n92;
import wq4.ns0;
import wq4.o92;

/* loaded from: classes2.dex */
public final class e6 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f97684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a7 f97685f;

    public e6(sf2.y0 y0Var, int i16, a7 a7Var) {
        this.f97683d = y0Var;
        this.f97684e = i16;
        this.f97685f = a7Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        n92 req = (n92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        o92 o92Var = new o92();
        com.tencent.mm.protobuf.g byteString = ret.getByteString(3);
        if (byteString != null) {
            o92Var.parseFrom(byteString.g());
        }
        StringBuilder sb6 = new StringBuilder("modComment level2 item=");
        sb6.append(this.f97683d.getItemId());
        sb6.append(" opType=");
        int i16 = this.f97684e;
        sb6.append(i16);
        sb6.append(",ret=");
        sb6.append(ret.getInteger(1));
        sb6.append(',');
        sb6.append(ret.getString(2));
        sb6.append(",affected_comment_ids=");
        sb6.append(o92Var.getList(0));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedCommentLevel2Convert", sb6.toString(), null);
        if (i16 == 3) {
            LinkedList<Long> list = o92Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getAffected_comment_ids(...)");
            for (Long l16 : list) {
                a7 a7Var = this.f97685f;
                CommentDrawerContract.NPresenter nPresenter = a7Var.f97350e;
                kotlin.jvm.internal.o.d(l16);
                sf2.y0 y0VarZ = nPresenter.z(l16.longValue());
                if (y0VarZ != null) {
                    sf2.g0.f(y0VarZ, true);
                    a7Var.f97350e.T(l16.longValue());
                }
            }
        }
    }
}
