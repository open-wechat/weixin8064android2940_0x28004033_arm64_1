package vr0;

import di5.p;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wr0.o;

/* loaded from: classes6.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f385606d;

    /* renamed from: e, reason: collision with root package name */
    public Object f385607e;

    /* renamed from: f, reason: collision with root package name */
    public Object f385608f;

    /* renamed from: g, reason: collision with root package name */
    public int f385609g;

    /* renamed from: h, reason: collision with root package name */
    public long f385610h;

    /* renamed from: i, reason: collision with root package name */
    public int f385611i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f385612m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f385613n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ wr0.p f385614o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ o f385615p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, wr0.p pVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f385613n = list;
        this.f385614o = pVar;
        this.f385615p = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f385613n, this.f385614o, this.f385615p, continuation);
        gVar.f385612m = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:(1:40)(1:41)|(1:44)|45|171|46|47|173|48|179|49|50|177|51|52|(1:60)(1:(1:59)(2:55|(1:57)(1:58)))|61|175|62|(1:64)(1:65)|66|(1:68)(1:69)|(4:(1:76)(1:75)|78|(1:84)(2:(1:81)(1:83)|82)|85)(1:72)) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02db, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02d7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02d9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Path cross not found for [B:112:0x02f9, B:17:0x008c], limit reached: 175 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0417 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0418 -> B:133:0x0421). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vr0.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
