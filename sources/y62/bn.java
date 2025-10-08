package y62;

import android.content.res.Resources;
import wq4.gu1;

/* loaded from: classes3.dex */
public final class bn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f430318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gu1 f430319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(qn qnVar, gu1 gu1Var) {
        super(0);
        this.f430318d = qnVar;
        this.f430319e = gu1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.lr lrVar = this.f430318d.f431556t;
        if (lrVar != null) {
            lrVar.R(this.f430319e);
        }
        return oh5.f0.f319900a;
    }
}
