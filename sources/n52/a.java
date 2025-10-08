package n52;

import ch0.h;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.dn1;
import wq4.en1;
import wq4.so1;
import wq4.to1;
import wq4.u05;
import zd2.v0;

/* loaded from: classes.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f308915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f308916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f308917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f308918g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f308916e = cVar;
        this.f308917f = str;
        this.f308918g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f308916e, this.f308917f, this.f308918g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        so1 so1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308915d;
        String str = this.f308917f;
        c cVar = this.f308916e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j(cVar.f308926f, "[fetchBlueGiftCreate-enter] orderID = " + str, null);
            dn1 dn1Var = new dn1();
            dn1Var.set(1, i4.f235504a.a(18583));
            dn1Var.set(2, Long.valueOf(((zd2.x0) cVar.f308925e.a(zd2.x0.class)).f444313m));
            tb2.e eVar = cVar.f308925e;
            dn1Var.set(4, ((zd2.x0) eVar.a(zd2.x0.class)).f444321u);
            dn1Var.set(5, ((v0) eVar.a(v0.class)).f444185n);
            byte[] bArr = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
            if (bArr != null) {
                dn1Var.set(3, new com.tencent.mm.protobuf.g(bArr, 0, bArr.length));
            }
            i iVarD = dn1Var.d();
            this.f308915d = 1;
            obj = h.b(iVarD, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j(cVar.f308926f, "[fetchBlueGiftCreate] errCode = " + fVar.f66521b + ", errType = " + fVar.f66520a, null);
        LinkedList list = ((en1) fVar.f66523d).getList(1);
        o.f(list, "getItem_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            to1 to1Var = (to1) ((u05) next).getCustom(3);
            if (o.b((to1Var == null || (so1Var = (so1) to1Var.getCustom(1)) == null) ? null : so1Var.getString(11), str)) {
                break;
            }
        }
        u05 u05Var = (u05) next;
        String string = u05Var != null ? new Integer(u05Var.getInteger(0)).toString() : null;
        boolean zB = fVar.b();
        di5.l lVar = this.f308918g;
        if (zB) {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(string)));
        } else {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
        }
        return f0.f319900a;
    }
}
