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
import wq4.ul1;
import wq4.vd3;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f372078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f372079e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f372080f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m82.h hVar, Continuation continuation, int i16, h0 h0Var) {
        super(2, continuation);
        this.f372078d = hVar;
        this.f372079e = i16;
        this.f372080f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f372078d, continuation, this.f372079e, this.f372080f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ml1 ml1Var = (ml1) ((m82.i) this.f372078d).f303345b;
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
            if (((vd3) next).getInteger(0) == this.f372079e) {
                break;
            }
        }
        vd3 vd3Var = (vd3) next;
        if (vd3Var != null) {
            Object objNewInstance = ul1.class.getConstructor(new Class[0]).newInstance(new Object[0]);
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
            this.f372080f.f292782d = objNewInstance;
        }
        return f0.f319900a;
    }
}
