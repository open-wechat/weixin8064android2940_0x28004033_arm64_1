package rj2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import dz0.w6;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.d0;
import ph5.p0;
import pp2.f5;
import wq4.c40;
import wq4.wa6;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f346570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f346571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f5 f346572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f346573g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f346574h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f346575i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f346576m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f346577n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f346578o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(byte[] bArr, f5 f5Var, Intent intent, boolean z16, Context context, p pVar, long j16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f346571e = bArr;
        this.f346572f = f5Var;
        this.f346573g = intent;
        this.f346574h = z16;
        this.f346575i = context;
        this.f346576m = pVar;
        this.f346577n = j16;
        this.f346578o = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f346571e, this.f346572f, this.f346573g, this.f346574h, this.f346575i, this.f346576m, this.f346577n, this.f346578o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        Object objE;
        LinkedList linkedList;
        com.tencent.mm.protobuf.g gVarB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f346570d;
        f5 f5Var = this.f346572f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.protobuf.f from = new c40().parseFrom(this.f346571e);
            c40 c40Var = from instanceof c40 ? (c40) from : null;
            if (c40Var == null || (linkedList = c40Var.f396126d) == null) {
                arrayList = p0.f327427d;
            } else {
                arrayList = new ArrayList(d0.q(linkedList, 10));
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((wa6) it.next()).f413244d);
                }
            }
            ((w6) f5Var).getClass();
            bv4.m mVarC = n0.c(qc0.q.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            hi3.k kVar = hi3.k.f261943a;
            kVar.b(arrayList, 8, true);
            this.f346570d = 1;
            ((w6) f5Var).getClass();
            bv4.m mVarC2 = n0.c(qc0.q.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            objE = kVar.e(this);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = obj;
        }
        ByteBuffer byteBuffer = (ByteBuffer) objE;
        if (byteBuffer != null) {
            byte[] bArr = new byte[byteBuffer.capacity()];
            byteBuffer.rewind();
            byteBuffer.get(bArr);
            gVarB = com.tencent.mm.protobuf.g.b(bArr);
        } else {
            gVarB = null;
        }
        ((w6) f5Var).getClass();
        bv4.m mVarC3 = n0.c(qc0.q.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        hi3.k.f261943a.d();
        this.f346573g.putExtra("KEY_POST_ASSET_INFO", gVarB != null ? gVarB.g() : null);
        v.V(new g(this.f346574h, this.f346575i, this.f346573g, this.f346576m, this.f346577n, this.f346578o));
        return f0.f319900a;
    }
}
