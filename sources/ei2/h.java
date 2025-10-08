package ei2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import ph5.n0;
import wq4.mw1;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f221550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f221551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f221552f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m82.h hVar, Continuation continuation, boolean z16, p pVar) {
        super(2, continuation);
        this.f221550d = hVar;
        this.f221551e = z16;
        this.f221552f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f221550d, continuation, this.f221551e, this.f221552f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mw1 mw1Var = (mw1) ((m82.i) this.f221550d).f303345b;
        StringBuilder sb6 = new StringBuilder("randomEnterLive: cgi success, isPreload=");
        boolean z16 = this.f221551e;
        sb6.append(z16);
        sb6.append(", enter objectId=");
        LinkedList list = mw1Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        FinderObject finderObject = (FinderObject) n0.X(list);
        sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        sb6.append(", continue_flag=");
        sb6.append(mw1Var.getInteger(3));
        sb6.append(", preload_interval=");
        sb6.append(mw1Var.getInteger(5));
        m2.j("FinderLivePlayTogetherBottomBarUIC", sb6.toString(), null);
        com.tencent.mm.protobuf.g byteString = mw1Var.getByteString(2);
        p pVar = this.f221552f;
        pVar.f221567e = byteString;
        pVar.f221568f = mw1Var.getByteString(4);
        int integer = mw1Var.getInteger(5);
        if (integer < 0) {
            integer = 0;
        }
        pVar.f221575p = integer * 1000;
        if (mw1Var.getInteger(3) == 0) {
            pVar.f221566d.clear();
        }
        LinkedList list2 = mw1Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        FinderObject finderObject2 = (FinderObject) n0.X(list2);
        if (finderObject2 != null) {
            if (z16) {
                pVar.f221577r = finderObject2;
            } else {
                p.B3(pVar, finderObject2);
            }
        }
        return f0.f319900a;
    }
}
