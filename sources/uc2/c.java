package uc2;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ml1;
import wq4.ol1;
import wq4.vd3;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f372067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f372068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f372069f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m82.h hVar, Continuation continuation, int i16, h0 h0Var) {
        super(2, continuation);
        this.f372067d = hVar;
        this.f372068e = i16;
        this.f372069f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f372067d, continuation, this.f372068e, this.f372069f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ml1 ml1Var = (ml1) ((m82.i) this.f372067d).f303345b;
        StringBuilder sb6 = new StringBuilder("getLiveExtraInfo succes : ");
        LinkedList list = ml1Var.getList(1);
        sb6.append(list != null ? new Integer(list.size()) : null);
        m2.j("FinderLiveRestrictConsumePlugin", sb6.toString(), null);
        LinkedList list2 = ml1Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getGet_resp_list(...)");
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((vd3) next).getInteger(0) == this.f372068e) {
                break;
            }
        }
        vd3 vd3Var = (vd3) next;
        if (vd3Var != null) {
            Object objNewInstance = ol1.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) objNewInstance;
            com.tencent.mm.protobuf.g byteString = vd3Var.getByteString(2);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    fVar.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            this.f372069f.f292782d = objNewInstance;
        }
        return f0.f319900a;
    }
}
