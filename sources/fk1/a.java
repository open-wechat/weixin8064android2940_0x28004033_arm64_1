package fk1;

import bv4.m;
import bv4.n0;
import com.tencent.pigeon.biz.BizCdnUploadTaskCallback;
import com.tencent.pigeon.biz.BizStartCdnUploadReq;
import di5.p;
import dm.g;
import hu0.i1;
import hu0.j1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import xv.x;

/* loaded from: classes10.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public int f230195d;

    /* renamed from: e */
    public final /* synthetic */ dm.l f230196e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f230197f;

    /* renamed from: g */
    public final /* synthetic */ BizStartCdnUploadReq f230198g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(dm.l lVar, di5.l lVar2, BizStartCdnUploadReq bizStartCdnUploadReq, Continuation continuation) {
        super(2, continuation);
        this.f230196e = lVar;
        this.f230197f = lVar2;
        this.f230198g = bizStartCdnUploadReq;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f230196e, this.f230197f, this.f230198g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQe;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f230195d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVarC = n0.c(x.class);
            o.f(mVarC, "getService(...)");
            dm.l lVar = this.f230196e;
            this.f230195d = 1;
            objQe = x.qe((x) mVarC, lVar, 0L, null, this, 6, null);
            if (objQe == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objQe = obj;
        }
        j1 j1Var = (j1) objQe;
        f0 f0Var = f0.f319900a;
        di5.l lVar2 = this.f230197f;
        if (j1Var != null) {
            if (j1Var.f264993a == i1.f264969h) {
                g gVar = j1Var.f264998f;
                long j16 = gVar != null ? gVar.field_fileLength : 0L;
                long j17 = gVar != null ? gVar.field_fileLength : 0L;
                String str = gVar != null ? gVar.field_fileUrl : null;
                String str2 = str == null ? "" : str;
                String str3 = gVar != null ? gVar.field_thumbUrl : null;
                lVar2.invoke(new BizCdnUploadTaskCallback(this.f230198g.getMediaId(), new Long(3L), null, null, str2, new Long(j17), new Long(j16), null, str3 == null ? "" : str3, 140, null));
                return f0Var;
            }
        }
        lVar2.invoke(new BizCdnUploadTaskCallback(null, null, null, null, null, null, null, new Long(j1Var != null ? j1Var.f264995c : -1), null, 383, null));
        return f0Var;
    }
}
