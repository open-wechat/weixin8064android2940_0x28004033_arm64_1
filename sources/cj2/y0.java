package cj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import to2.w1;

/* loaded from: classes2.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f24199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f24200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(w1 w1Var, i1 i1Var) {
        super(1);
        this.f24199d = w1Var;
        this.f24200e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject feed = (FinderObject) obj;
        kotlin.jvm.internal.o.g(feed, "feed");
        boolean zB3 = this.f24199d.B3(feed.getId());
        if (zB3) {
            m2.j(this.f24200e.f24096c, "refreshFirstPage: remove read feed, id = ".concat(ah0.v.t(feed.getId())), null);
        }
        return Boolean.valueOf(zB3);
    }
}
