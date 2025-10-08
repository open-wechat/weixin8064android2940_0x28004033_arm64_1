package xp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.WhenWhereView;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WhenWhereView f425788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(WhenWhereView whenWhereView) {
        super(2);
        this.f425788d = whenWhereView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        vp0.a data = (vp0.a) obj2;
        o.g(data, "data");
        di5.l lVar = this.f425788d.f65236e;
        if (lVar != null) {
            lVar.invoke(data);
        }
        return f0.f319900a;
    }
}
