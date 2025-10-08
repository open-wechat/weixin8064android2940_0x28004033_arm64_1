package id0;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import pw3.q0;
import vh5.l;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f269285d;

    /* renamed from: e, reason: collision with root package name */
    public Object f269286e;

    /* renamed from: f, reason: collision with root package name */
    public Object f269287f;

    /* renamed from: g, reason: collision with root package name */
    public int f269288g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f269289h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f269290i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f269291m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f269292n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, String str3, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f269289h = str;
        this.f269290i = str2;
        this.f269291m = str3;
        this.f269292n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f269289h, this.f269290i, this.f269291m, this.f269292n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        q84 q84Var;
        int i16;
        r50 r50Var;
        LinkedList linkedList;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f269288g;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("getImageFile(");
            String str = this.f269289h;
            sb6.append(str);
            sb6.append(", ");
            String str2 = this.f269290i;
            sb6.append(str2);
            sb6.append(", ");
            String str3 = this.f269291m;
            sb6.append(str3);
            sb6.append("), requestThumb:");
            boolean z16 = this.f269292n;
            sb6.append(z16);
            m2.j("MicroMsg.SnsDataSource", sb6.toString(), null);
            SnsInfo snsInfoJ1 = l4.ic().J1(str);
            if (snsInfoJ1 == null) {
                m2.e("MicroMsg.SnsDataSource", "Couldn't find SnsInfo, localId=" + str, null);
                return null;
            }
            TimeLineObject timeLine = snsInfoJ1.getTimeLine();
            if (timeLine == null || (r50Var = timeLine.ContentObj) == null || (linkedList = r50Var.f408750h) == null) {
                q84Var = null;
            } else {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (o.b(((q84) next).f408099d, str3)) {
                        break;
                    }
                }
                q84Var = (q84) next;
            }
            if (q84Var == null) {
                m2.e("MicroMsg.SnsDataSource", "Couldn't find media, localId=" + str + ", mediaId=" + str3, null);
                return null;
            }
            String strI = w6.i(f6.d(l4.ga(), q84Var.f408099d) + (z16 ? pw3.x0.W(q84Var) : pw3.x0.L(q84Var)), false);
            if (w6.k(strI) && pw3.x0.f(pw3.x0.o(strI))) {
                m2.j("MicroMsg.SnsDataSource", "photo has already been downloaded: " + strI, null);
                return strI;
            }
            q0 q0Var = new q0(q84Var);
            if (z16) {
                q0Var.d(1);
                i16 = q84Var.f408100e == 6 ? 5 : 1;
            } else {
                q0Var.d(3);
                i16 = 2;
            }
            q0Var.e(q84Var.f408099d);
            m0 m0VarZb = l4.Zb();
            m2.j("MicroMsg.SnsDataSource", "start downloading mediaId=" + q84Var.f408099d + ", snsId=" + str2, null);
            m0VarZb.d(q84Var, i16, q0Var, com.tencent.mm.storage.w6.f183861g);
            this.f269285d = q84Var;
            this.f269286e = strI;
            this.f269287f = m0VarZb;
            this.f269288g = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            d dVar = new d(q84Var, strI, m0VarZb, rVar);
            m0VarZb.c(dVar);
            rVar.l(new c(m0VarZb, dVar));
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
