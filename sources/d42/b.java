package d42;

import ah0.v;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.drama.detail.x;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import fk2.f3;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import wq4.xe2;
import wq4.zd2;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f208076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f208077e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, g gVar) {
        super(1);
        this.f208076d = j16;
        this.f208077e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zq0 resp = (zq0) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObjects(...)");
        FinderObject finderObject = (FinderObject) n0.X(list);
        g gVar = this.f208077e;
        long j16 = this.f208076d;
        if (finderObject == null || finderObject.getId() != j16) {
            m2.j(gVar.f101243r, "updateFeed svr " + v.t(j16) + " no feed", null);
        } else {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((f3) mVarC).se(finderObject, gVar.f208090x, null);
            zd2 object_extend = finderObject.getObject_extend();
            xe2 xe2Var = object_extend != null ? (xe2) object_extend.getCustom(51) : null;
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            ka kaVar = feedUpdateEvent.f51600g;
            if (kaVar != null) {
                kaVar.f213390b = 37;
                kaVar.f213389a = j16;
                kaVar.f213404p = finderObject.toByteArray();
                kaVar.f213392d = 1;
                kaVar.f213405q = gVar.f208090x;
            }
            feedUpdateEvent.e();
            Map map = x.f99508a;
            m2.j("FinderNativeDramaPreloadCachev", "removeCache " + j16, null);
            x.f99508a.remove(Long.valueOf(j16));
            StringBuilder sb6 = new StringBuilder("updateFeed svr ");
            sb6.append(v.t(j16));
            sb6.append(" unlock ");
            sb6.append(xe2Var != null && xe2Var.getInteger(1) == 1);
            m2.j(gVar.f101243r, sb6.toString(), null);
        }
        return f0.f319900a;
    }
}
