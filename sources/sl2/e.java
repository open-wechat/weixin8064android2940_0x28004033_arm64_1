package sl2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.q3;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f357226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f357227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f357228f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLocalFeedLoader f357229g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f357230h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f357231i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, b1 b1Var, q3 q3Var, FinderLocalFeedLoader finderLocalFeedLoader, l lVar, IResponse iResponse) {
        super(0);
        this.f357226d = fVar;
        this.f357227e = b1Var;
        this.f357228f = q3Var;
        this.f357229g = finderLocalFeedLoader;
        this.f357230h = lVar;
        this.f357231i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f357226d;
        b1 b1Var = this.f357227e;
        q3 q3Var = this.f357228f;
        fVar.convertOpToReason(b1Var, q3Var);
        this.f357229g.getDispatcher().g(q3Var);
        l lVar = this.f357230h;
        if (lVar != null) {
            lVar.invoke(this.f357231i);
        }
        return f0.f319900a;
    }
}
