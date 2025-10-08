package ep4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ct4.r;
import ct4.x;
import ct4.z;
import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f223023d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f223024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vv.b f223025f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f223026g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(vv.b bVar, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f223025f = bVar;
        this.f223026g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f223025f, this.f223026g, continuation);
        jVar.f223024e = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223023d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f223024e;
            ct4.k kVar = r.f205992o;
            List listI = c0.i(ip4.h.class, ip4.j.class, ip4.c.class, ip4.f.class);
            z zVar = new z();
            zVar.l("send_msg_params", this.f223025f);
            this.f223024e = x0Var;
            this.f223023d = 1;
            obj = ct4.k.b(kVar, listI, zVar, "SendFileMsgMgr", 0L, this, 8, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        i8 i8Var = (i8) ((x) obj).f206005b.d("file_msg_info");
        f0 f0Var2 = f0.f319900a;
        if (i8Var != null) {
            com.tencent.mm.ui.report.a.f196447a.a(new g73.a(i8Var.getMsgId(), i8Var.V0()), 1, null);
            this.f223026g.Ma(i8Var, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "no msg info", null);
        }
        return f0Var2;
    }
}
