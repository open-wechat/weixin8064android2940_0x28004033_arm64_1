package com.tencent.mm.pluginsdk.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.BizFinderLineStatusChangedEvent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cj;
import wq4.hj;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f179048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f179049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179051g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.q f179052h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, String str, int i16, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f179049e = z16;
        this.f179050f = str;
        this.f179051g = i16;
        this.f179052h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f179049e, this.f179050f, this.f179051g, this.f179052h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f179048d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = this.f179050f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f179049e || z.f179182a.x(str)) {
                HashMap map = z.f179185d;
                if (map.containsKey(str)) {
                    return f0Var;
                }
                map.put(str, Boolean.TRUE);
                z zVar = z.f179182a;
                LinkedList linkedList = new LinkedList();
                linkedList.add(str);
                this.f179048d = 1;
                obj = zVar.d(this.f179051g, linkedList, null, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hj hjVar = (hj) obj;
        z.f179185d.remove(str);
        LinkedList<cj> linkedList2 = hjVar != null ? hjVar.f400818d : null;
        if (!(linkedList2 == null || linkedList2.isEmpty())) {
            for (cj cjVar : linkedList2) {
                if (x8.D0(cjVar.f396447d, str)) {
                    z zVar2 = z.f179182a;
                    String str2 = cjVar.f396447d;
                    String str3 = cjVar.f396448e;
                    String strE = zVar2.e(str2);
                    if (strE == null) {
                        strE = "";
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    boolean z16 = !kotlin.jvm.internal.o.b(strE, str3);
                    di5.q qVar = this.f179052h;
                    if (z16) {
                        qVar.invoke(str, cjVar.f396448e, Boolean.TRUE);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "checkFinderLive data change bizUserName=" + cjVar.f396447d, null);
                        String str4 = cjVar.f396448e;
                        BizFinderLineStatusChangedEvent bizFinderLineStatusChangedEvent = new BizFinderLineStatusChangedEvent();
                        dl.v0 v0Var = bizFinderLineStatusChangedEvent.f51351g;
                        v0Var.f214309a = str;
                        v0Var.f214310b = str4;
                        bizFinderLineStatusChangedEvent.b(Looper.getMainLooper());
                    } else {
                        qVar.invoke(str, cjVar.f396448e, Boolean.FALSE);
                    }
                    zVar2.u(cjVar);
                }
            }
        }
        return f0Var;
    }
}
