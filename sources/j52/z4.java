package j52;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ml1;
import wq4.ol1;
import wq4.vd3;

/* loaded from: classes.dex */
public final class z4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f277324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(m82.h hVar, Continuation continuation, di5.q qVar) {
        super(2, continuation);
        this.f277323d = hVar;
        this.f277324e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z4(this.f277323d, continuation, this.f277324e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z4 z4Var = (z4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ml1 ml1Var = (ml1) ((m82.i) this.f277323d).f303345b;
        StringBuilder sb6 = new StringBuilder("getLiveExtraInfo succes : ");
        LinkedList list = ml1Var.getList(1);
        sb6.append(list != null ? new Integer(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRemindRestric", sb6.toString(), null);
        LinkedList list2 = ml1Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getGet_resp_list(...)");
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((vd3) next).getInteger(0) == 5) {
                break;
            }
        }
        vd3 vd3Var = (vd3) next;
        if (vd3Var != null) {
            ol1 ol1Var = (ol1) ol1.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            com.tencent.mm.protobuf.g byteString = vd3Var.getByteString(2);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    ol1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (ol1Var != null) {
                Boolean boolValueOf = Boolean.valueOf(ol1Var.getBoolean(2));
                String string = ol1Var.getString(1);
                if (string == null) {
                    string = "";
                }
                String string2 = ol1Var.getString(0);
                this.f277324e.invoke(boolValueOf, string, string2 != null ? string2 : "");
            }
        }
        return oh5.f0.f319900a;
    }
}
