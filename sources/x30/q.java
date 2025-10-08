package x30;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class q extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public Object f419758d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419759e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419760f;

    /* renamed from: g, reason: collision with root package name */
    public Object f419761g;

    /* renamed from: h, reason: collision with root package name */
    public int f419762h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k30.g f419763i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i30.b f419764m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k30.c f419765n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h30.l f419766o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f419767p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(k30.g gVar, i30.b bVar, k30.c cVar, h30.l lVar, r rVar, Continuation continuation) {
        super(1, continuation);
        this.f419763i = gVar;
        this.f419764m = bVar;
        this.f419765n = cVar;
        this.f419766o = lVar;
        this.f419767p = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new q(this.f419763i, this.f419764m, this.f419765n, this.f419766o, this.f419767p, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((q) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04d9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
