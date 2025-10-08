package pu2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f330744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f330745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, List list, Continuation continuation) {
        super(2, continuation);
        this.f330744d = str;
        this.f330745e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f330744d, this.f330745e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        du2.m mVar = (du2.m) m.f330752d.c().get(this.f330744d);
        if (mVar == null) {
            return null;
        }
        u uVar = (u) mVar;
        List users = this.f330745e;
        kotlin.jvm.internal.o.g(users, "users");
        boolean zB = kotlin.jvm.internal.o.b(uVar.f330774b, uVar.f330775c.owner_username);
        x xVar = uVar.f330773a;
        fu2.b bVarB3 = xVar.B3();
        Boolean bool = Boolean.TRUE;
        ArrayList arrayList = new ArrayList(ph5.d0.q(users, 10));
        int i16 = 0;
        for (Object obj2 : users) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            hu2.g gVar = (hu2.g) obj2;
            arrayList.add(i16 == 0 ? new fu2.c(new oh5.l(Boolean.TRUE, zB ? a3.f181960a.getString(R.string.f48046fl2) : a3.f181960a.getString(R.string.f48047fl3)), gVar.y0(), false, 101, 4, null) : new fu2.c(null, gVar.y0(), false, 101, 5, null));
            i16 = i17;
        }
        xVar.f330780d.postValue(fu2.b.a(bVarB3, null, null, new oh5.l(bool, arrayList), null, 11, null));
        return f0.f319900a;
    }
}
