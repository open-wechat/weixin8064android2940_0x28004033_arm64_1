package tl3;

import com.tencent.wcdb.core.Database;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nt0.w1;

/* loaded from: classes9.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f365494d;

    /* renamed from: e, reason: collision with root package name */
    public int f365495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm3.c f365496f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f365497g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f365498h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(cm3.c cVar, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f365496f = cVar;
        this.f365497g = str;
        this.f365498h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f365496f, this.f365497g, this.f365498h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cm3.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f365495e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cm3.c cVar2 = this.f365496f;
            if (cVar2 != null) {
                int iOrdinal = cVar2.f25262a.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f0 f0Var = f0.f365501a;
                        String str = f0.f365506f;
                        f0Var.d(str);
                        r64.a aVar2 = new r64.a("voip_ending_sound", f0Var.d(str), "", 0, 0);
                        aVar2.f342869e = true;
                        return new cm3.i(aVar2, 0L, Database.DictDefaultMatchValue);
                    }
                    if (iOrdinal == 2) {
                        f0 f0Var2 = f0.f365501a;
                        f0Var2.d(f0.f365506f);
                        r64.a aVar3 = new r64.a("voip_bad_net_sound", f0Var2.d(f0.f365508h), "", 0, 0);
                        aVar3.f342869e = true;
                        return new cm3.i(aVar3, 0L, Database.DictDefaultMatchValue);
                    }
                    if (iOrdinal != 3) {
                        throw new oh5.j();
                    }
                    f0 f0Var3 = f0.f365501a;
                    f0Var3.d(f0.f365506f);
                    r64.a aVar4 = new r64.a("voip_close_sound", f0Var3.d(f0.f365507g), "", 0, 0);
                    aVar4.f342869e = true;
                    aVar4.f342876l = false;
                    return new cm3.i(aVar4, 0L, Database.DictDefaultMatchValue);
                }
                String str2 = this.f365497g;
                if (str2 != null) {
                    boolean z16 = this.f365498h;
                    if (!z16) {
                        if (!(str2.length() == 0)) {
                            if (kotlin.jvm.internal.o.b(str2, w1.s())) {
                                str2 = "";
                            }
                            return i0.j(str2);
                        }
                    }
                    this.f365494d = cVar2;
                    this.f365495e = 1;
                    Object objB = f0.b(str2, z16, this);
                    if (objB == aVar) {
                        return aVar;
                    }
                    cVar = cVar2;
                    obj = objB;
                }
            }
            return cm3.l.E.b();
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        cVar = (cm3.c) this.f365494d;
        ResultKt.throwOnFailure(obj);
        cm3.i iVar = (cm3.i) obj;
        r64.a aVar5 = iVar.f25276a;
        if (aVar5 != null) {
            aVar5.f342876l = cVar.f25264c;
        }
        f0.f365504d.postValue(iVar);
        return obj;
    }
}
