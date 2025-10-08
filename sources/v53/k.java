package v53;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zk5.w;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f378808d;

    /* renamed from: e, reason: collision with root package name */
    public Object f378809e;

    /* renamed from: f, reason: collision with root package name */
    public int f378810f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f378811g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f378812h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f378813i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x0 f378814m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f378815n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h f378816o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f378817p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f378818q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(w wVar, p pVar, x0 x0Var, di5.l lVar, h hVar, List list, List list2, Continuation continuation) {
        super(2, continuation);
        this.f378812h = wVar;
        this.f378813i = pVar;
        this.f378814m = x0Var;
        this.f378815n = lVar;
        this.f378816o = hVar;
        this.f378817p = list;
        this.f378818q = list2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f378812h, this.f378813i, this.f378814m, this.f378815n, this.f378816o, this.f378817p, this.f378818q, continuation);
        kVar.f378811g = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3 A[LOOP:0: B:29:0x00db->B:31:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed A[EDGE_INSN: B:41:0x00ed->B:32:0x00ed BREAK  A[LOOP:0: B:29:0x00db->B:31:0x00e3], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0062 -> B:16:0x0065). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v53.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
