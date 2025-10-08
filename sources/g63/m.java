package g63;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import wq4.dr;

/* loaded from: classes8.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f236218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f236219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f236220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f236219e = qVar;
        this.f236220f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f236219e, this.f236220f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f236218d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e63.a aVar2 = new e63.a(c0.i(new Integer(1), new Integer(3)));
            this.f236218d = 1;
            obj = ch0.h.b(aVar2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((com.tencent.mm.modelbase.f) obj).b()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            q qVar = this.f236219e;
            qVar.f236234h = jCurrentTimeMillis;
            dr drVar = qVar.f236235i;
            boolean z16 = drVar.f397520d != 0;
            qVar.da(drVar);
            boolean z17 = drVar.f397520d != 0;
            StringBuilder sb6 = new StringBuilder("[doInit] source=");
            String str = this.f236220f;
            sb6.append(str);
            sb6.append(", ");
            sb6.append(qVar.fa(drVar));
            sb6.append(" openEntrance=[");
            sb6.append(z16);
            sb6.append(" => ");
            sb6.append(z17);
            sb6.append(']');
            m2.j("PluginMMEcFeatureService", sb6.toString(), null);
            Iterator it = qVar.f236236m.iterator();
            while (it.hasNext()) {
                ((d50.i) it.next()).a();
            }
            qVar.aa().n(str);
        }
        return f0.f319900a;
    }
}
