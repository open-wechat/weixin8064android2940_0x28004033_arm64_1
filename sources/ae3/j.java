package ae3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.i1;
import hu0.j1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.at4;
import xv.x;

/* loaded from: classes13.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f2716d;

    /* renamed from: e */
    public final /* synthetic */ dm.l f2717e;

    /* renamed from: f */
    public final /* synthetic */ String f2718f;

    /* renamed from: g */
    public final /* synthetic */ at4 f2719g;

    /* renamed from: h */
    public final /* synthetic */ be3.g f2720h;

    /* renamed from: i */
    public final /* synthetic */ String f2721i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(dm.l lVar, String str, at4 at4Var, be3.g gVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f2717e = lVar;
        this.f2718f = str;
        this.f2719g = at4Var;
        this.f2720h = gVar;
        this.f2721i = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f2717e, this.f2718f, this.f2719g, this.f2720h, this.f2721i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        dm.g gVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2716d;
        dm.l lVar = this.f2717e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t.f2739a.b(lVar.field_mediaId);
            bv4.m mVarC = n0.c(x.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dm.l lVar2 = this.f2717e;
            this.f2716d = 1;
            obj = x.qe((x) mVarC, lVar2, 0L, null, this, 6, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j1 j1Var = (j1) obj;
        if ((j1Var == null) || j1Var.f264993a != i1.f264969h) {
            t.f2739a.e(lVar.field_mediaId, lVar.field_fileId, this.f2718f, new Integer(-1), (j1Var == null || (gVar = j1Var.f264998f) == null) ? null : new Long(gVar.field_fileLength));
            StringBuilder sb6 = new StringBuilder("[doUploadFailResult] cdn upload failed, mediaId: ");
            sb6.append(lVar.field_mediaId);
            sb6.append(", ret\uff1a");
            sb6.append(j1Var != null ? new Integer(j1Var.f264995c) : null);
            sb6.append(", action: ");
            sb6.append(j1Var != null ? j1Var.f264993a : null);
            m2.e("MicroMsg.PalmPrintLogic", sb6.toString(), null);
        } else {
            t tVar = t.f2739a;
            String str = lVar.field_mediaId;
            String str2 = lVar.field_fileId;
            String str3 = this.f2718f;
            Integer num = new Integer(0);
            dm.g gVar2 = j1Var.f264998f;
            tVar.e(str, str2, str3, num, gVar2 != null ? new Long(gVar2.field_fileLength) : null);
            dm.g gVar3 = j1Var.f264998f;
            String str4 = gVar3 != null ? gVar3.field_fileId : null;
            String str5 = str4 == null ? "" : str4;
            String str6 = gVar3 != null ? gVar3.field_aesKey : null;
            String str7 = str6 == null ? "" : str6;
            m2.j("MicroMsg.PalmPrintLogic", "[doUploadFailResult] cdn upload success, mediaId:" + lVar.field_mediaId + ", fileId: " + str5 + ", aesKey: " + str7, null);
            tVar.d("uploadonlineopenresource");
            String str8 = this.f2718f;
            at4 at4Var = this.f2719g;
            be3.g gVar4 = this.f2720h;
            new zd3.c(str8, str7, str5, at4Var, gVar4 != null ? gVar4.f14744b : null).j().K(new i(this.f2718f, this.f2721i));
        }
        return f0.f319900a;
    }
}
