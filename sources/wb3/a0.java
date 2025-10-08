package wb3;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f390327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f390328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f390329g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f390330h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f390331i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f390332m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(long j16, String str, int i16, int i17, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f390327e = j16;
        this.f390328f = str;
        this.f390329g = i16;
        this.f390330h = i17;
        this.f390331i = str2;
        this.f390332m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f390327e, this.f390328f, this.f390329g, this.f390330h, this.f390331i, this.f390332m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        FinderObject finderObject;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390326d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = n0.c(m00.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.modelbase.i iVarM9 = m00.h0.M9((m00.h0) mVarC, this.f390327e, this.f390328f, this.f390329g, this.f390330h, this.f390331i, false, null, null, 0L, null, false, false, null, null, 0, null, 57312, null);
            this.f390326d = 1;
            objB = ch0.h.b(iVarM9, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objB;
        m2.j("MicroMsg.NewLife.NewLifeDataFeatureService", "requestFinderObject " + fVar, null);
        boolean zB = fVar.b();
        di5.l lVar = this.f390332m;
        if (zB) {
            wz0 wz0Var = (wz0) fVar.f66523d;
            if (wz0Var != null && (finderObject = (FinderObject) wz0Var.getCustom(2)) != null) {
                cl2.k.f24702a.o(FinderItem.Companion.a(finderObject, 2097152), new cl2.i(3763, 0L));
            }
            wz0 wz0Var2 = (wz0) fVar.f66523d;
            lVar.invoke(wz0Var2 != null ? (FinderObject) wz0Var2.getCustom(2) : null);
        } else {
            lVar.invoke(null);
        }
        return oh5.f0.f319900a;
    }
}
