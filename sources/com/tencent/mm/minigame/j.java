package com.tencent.mm.minigame;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f65029d;

    /* renamed from: e, reason: collision with root package name */
    public int f65030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f65031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f65032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f65033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f65034i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Map f65035m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, r rVar, String str, Map map, Continuation continuation) {
        super(2, continuation);
        this.f65031f = c0Var;
        this.f65032g = i16;
        this.f65033h = rVar;
        this.f65034i = str;
        this.f65035m = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f65031f, this.f65032g, this.f65033h, this.f65034i, this.f65035m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(2:4|(3:6|98|(2:8|(2:10|(15:12|13|14|60|(1:62)(1:63)|(1:65)|66|67|96|68|73|85|(1:89)|90|91)(2:15|16))(3:17|56|(1:58)(13:59|60|(0)(0)|(0)|66|67|96|68|73|85|(2:87|89)(0)|90|91)))(6:18|19|53|(1:55)|56|(0)(0)))(1:24))(2:25|(2:31|(1:33))(8:30|92|50|(1:52)|53|(0)|56|(0)(0)))|34|(8:36|(1:38)(1:39)|(1:41)(1:42)|43|94|44|48|49)|92|50|(0)|53|(0)|56|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0136, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0138, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0139, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b3, code lost:
    
        r5 = r5.getClass().getSimpleName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bc, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
