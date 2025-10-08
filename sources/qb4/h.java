package qb4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f335287d;

    /* renamed from: e */
    public Object f335288e;

    /* renamed from: f */
    public Object f335289f;

    /* renamed from: g */
    public Object f335290g;

    /* renamed from: h */
    public Object f335291h;

    /* renamed from: i */
    public int f335292i;

    /* renamed from: m */
    public final /* synthetic */ String f335293m;

    /* renamed from: n */
    public final /* synthetic */ FinderObject f335294n;

    /* renamed from: o */
    public final /* synthetic */ k f335295o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, FinderObject finderObject, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f335293m = str;
        this.f335294n = finderObject;
        this.f335295o = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f335293m, this.f335294n, this.f335295o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ba  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb4.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
