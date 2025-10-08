package v53;

import di5.s;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f378847d;

    /* renamed from: e, reason: collision with root package name */
    public Object f378848e;

    /* renamed from: f, reason: collision with root package name */
    public long f378849f;

    /* renamed from: g, reason: collision with root package name */
    public long f378850g;

    /* renamed from: h, reason: collision with root package name */
    public int f378851h;

    /* renamed from: i, reason: collision with root package name */
    public int f378852i;

    /* renamed from: m, reason: collision with root package name */
    public int f378853m;

    /* renamed from: n, reason: collision with root package name */
    public int f378854n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f378855o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f378856p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f378857q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ di5.l f378858r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s f378859s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, di5.l lVar, di5.l lVar2, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f378856p = pVar;
        this.f378857q = lVar;
        this.f378858r = lVar2;
        this.f378859s = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f378856p, this.f378857q, this.f378858r, this.f378859s, continuation);
        oVar.f378855o = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // vh5.a
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 1756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v53.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
