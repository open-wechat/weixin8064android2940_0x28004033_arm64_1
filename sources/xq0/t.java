package xq0;

import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.time.MJTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ar0;
import wq4.br0;
import wq4.db6;
import wq4.tn5;
import wq4.xo3;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f426718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xo3 f426719f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f426720g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTime f426721h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, xo3 xo3Var, long j16, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f426718e = str;
        this.f426719f = xo3Var;
        this.f426720g = j16;
        this.f426721h = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f426718e, this.f426719f, this.f426720g, this.f426721h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426717d;
        String str = this.f426718e;
        ph5.p0 p0Var = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            List list2 = (List) u.f426747a.get(str);
            if (list2 != null) {
                return list2;
            }
            ConcurrentHashMap concurrentHashMap = u.f426747a;
            this.f426717d = 1;
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            ar0 ar0Var = new ar0();
            xo3 xo3Var = this.f426719f;
            ar0Var.set(1, Integer.valueOf(xo3Var.f414528d));
            long j16 = this.f426720g;
            ar0Var.set(2, Long.valueOf(j16));
            lVar.f66574a = ar0Var;
            lVar.f66575b = new br0();
            lVar.f66577d = 19044;
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderbgmgetlyric";
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            iVar.k(lVar.a());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderBgmGetLyric", "type: " + xo3Var + " musicId: " + j16 + ' ', null);
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.b()) {
            db6 db6Var = (db6) ((br0) fVar.f66523d).getCustom(1);
            if (db6Var == null || (list = db6Var.getList(0)) == null) {
                p0Var = ph5.p0.f327427d;
            } else {
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i17 = 0;
                while (i17 < size) {
                    MJTime mJTimeFromMilliseconds = MJTime.fromMilliseconds(((tn5) list.get(i17)).getLong(1));
                    int i18 = i17 + 1;
                    MJTime mJTimeFromMilliseconds2 = i18 < list.size() ? MJTime.fromMilliseconds(((tn5) list.get(i18)).getLong(1)) : this.f426721h;
                    com.tencent.mm.protobuf.g byteString = ((tn5) list.get(i17)).getByteString(0);
                    String strI = byteString != null ? byteString.i() : null;
                    if (strI == null) {
                        strI = "";
                    }
                    arrayList.add(new MJLyricInfo(mJTimeFromMilliseconds, mJTimeFromMilliseconds2, strI, ""));
                    i17 = i18;
                }
                p0Var = arrayList;
            }
        }
        if (p0Var != null) {
            u.f426747a.put(str, p0Var);
        }
        return p0Var;
    }
}
