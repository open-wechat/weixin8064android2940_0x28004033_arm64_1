package y62;

import android.content.res.Resources;
import wq4.go1;

/* loaded from: classes3.dex */
public final class dn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f430475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ go1 f430476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(qn qnVar, go1 go1Var) {
        super(0);
        this.f430475d = qnVar;
        this.f430476e = go1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.ep epVar = this.f430475d.f431557u;
        if (epVar != null) {
            epVar.Q(this.f430476e);
        }
        return oh5.f0.f319900a;
    }
}
