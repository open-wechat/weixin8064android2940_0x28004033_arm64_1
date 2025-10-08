package ml3;

import bv4.n0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import qr.b1;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ f f305794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f305794d = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f305794d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LinkedList linkedList = ((l80.h) ((b1) n0.c(b1.class))).f296559m;
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.o.d(linkedList);
        int i16 = 0;
        for (Object obj2 : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            oh5.l lVar = (oh5.l) obj2;
            String str = new SimpleDateFormat("dd HH:mm:ss.SSS").format(lVar.f319907d);
            arrayList.add(new h(String.valueOf(i16), i16, "[" + lVar.f319907d + '-' + str + "]\n" + ((String) lVar.f319908e)));
            i16 = i17;
        }
        ft4.f fVarD3 = this.f305794d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new g(arrayList));
        }
        return f0.f319900a;
    }
}
