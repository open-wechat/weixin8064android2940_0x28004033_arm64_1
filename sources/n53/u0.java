package n53;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.lv;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.lk2;
import wq4.qr2;

/* loaded from: classes2.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f309005d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f309006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f309007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lv f309008g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ byte[] f309009h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f309010i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f309011m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f309012n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(int i16, lv lvVar, byte[] bArr, int i17, int i18, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f309007f = i16;
        this.f309008g = lvVar;
        this.f309009h = bArr;
        this.f309010i = i17;
        this.f309011m = i18;
        this.f309012n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u0 u0Var = new u0(this.f309007f, this.f309008g, this.f309009h, this.f309010i, this.f309011m, this.f309012n, continuation);
        u0Var.f309006e = obj;
        return u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ra raVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309005d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f309006e;
            StringBuilder sb6 = new StringBuilder("fetchTopStoryFlow start commentScene=");
            int i17 = this.f309007f;
            sb6.append(i17);
            m2.j("MicroMsg.NativeCgiJavaStatic", sb6.toString(), null);
            lv lvVar = this.f309008g;
            if (lvVar != null) {
                lk2 lk2Var = new lk2();
                lk2Var.parseFrom(lvVar.toByteArray());
                ra raVar2 = new ra();
                raVar2.y0(lk2Var);
                raVar = raVar2;
            } else {
                raVar = null;
            }
            al2 al2Var = new al2();
            al2Var.set(5, Integer.valueOf(i17));
            we2.k kVar = we2.l.f391354a;
            kotlinx.coroutines.e1 e1VarB = kotlinx.coroutines.l.b(x0Var, kotlinx.coroutines.p1.f293216c, null, new t0(kVar.c(raVar, al2Var, ah0.b0.h(this.f309009h), this.f309010i, kVar.a(this.f309011m), null), null), 2, null);
            this.f309005d = 1;
            obj = ((kotlinx.coroutines.f1) e1VarB).f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.c cVar = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.c) obj;
        int errType = cVar.getErrType();
        di5.l lVar = this.f309012n;
        if (errType == 0 && cVar.getErrCode() == 0) {
            StringBuilder sb7 = new StringBuilder("mainFlowResp: ");
            qr2 qr2Var = cVar.f113981b;
            sb7.append(qr2Var.getList(1).size());
            m2.j("MicroMsg.NativeCgiJavaStatic", sb7.toString(), null);
            try {
                byte[] byteArray = qr2Var.toByteArray();
                if (byteArray == null) {
                    byteArray = new byte[0];
                }
                lVar.invoke(byteArray);
            } catch (Exception e16) {
                lVar.invoke(new byte[0]);
                m2.n("MicroMsg.NativeCgiJavaStatic", e16, "fetchChannelFlow toByteArray", new Object[0]);
            }
        } else {
            m2.j("MicroMsg.NativeCgiJavaStatic", "mainFlowResp: failed errType:" + cVar.getErrType() + ", errCode:" + cVar.getErrCode(), null);
            lVar.invoke(new byte[0]);
        }
        return oh5.f0.f319900a;
    }
}
