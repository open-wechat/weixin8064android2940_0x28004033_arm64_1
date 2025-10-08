package h62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import oh5.f0;
import wq4.fk1;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f259280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f259281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, j jVar) {
        super(0);
        this.f259280d = nVar;
        this.f259281e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar;
        Object next;
        f0 f0Var;
        n nVar = this.f259280d;
        Iterator it = nVar.D3().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            jVar = this.f259281e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((j) next).f259275a, jVar.f259275a)) {
                break;
            }
        }
        j jVar2 = (j) next;
        f0 f0Var2 = f0.f319900a;
        h2 h2Var = nVar.f259288n;
        String str = nVar.f259283f;
        if (jVar2 != null) {
            if (jVar.f259276b.getLong(2) > jVar2.f259276b.getLong(2)) {
                m2.j(str, "addGameDataBanner update game data:" + jVar2 + " to version:" + jVar.f259276b.getLong(2) + '!', null);
                fk1 fk1Var = jVar.f259276b;
                kotlin.jvm.internal.o.g(fk1Var, "<set-?>");
                jVar2.f259276b = fk1Var;
                FinderJumpInfo finderJumpInfo = jVar.f259277c;
                kotlin.jvm.internal.o.g(finderJumpInfo, "<set-?>");
                jVar2.f259277c = finderJumpInfo;
                if (jVar.a()) {
                    ((p2) h2Var).e(Boolean.TRUE);
                }
            } else {
                m2.j(str, "addGameDataBanner fail, old game data:" + jVar2 + " \n new game data:" + jVar + '!', null);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            nVar.D3().add(jVar);
            m2.j(str, "addGameDataBanner add game data " + jVar + '!', null);
            if (jVar.a()) {
                ((p2) h2Var).e(Boolean.TRUE);
            }
        }
        return f0Var2;
    }
}
