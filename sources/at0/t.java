package at0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.t76;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9096d;

    /* renamed from: e, reason: collision with root package name */
    public int f9097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t76 f9098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(t76 t76Var, Continuation continuation) {
        super(2, continuation);
        this.f9098f = t76Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f9098f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        t76 t76Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9097e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t76 it = this.f9098f;
            kotlin.jvm.internal.o.f(it, "$it");
            this.f9096d = it;
            this.f9097e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            String strB = q7.b("maas_music_demo_resource");
            w6.v(strB);
            String strI = w6.i(strB + '/' + it.f410548f, true);
            if (strI == null) {
                nVar.resumeWith(Result.m311constructorimpl(null));
                m2.e("MicroMsg.Maas.MusicVideoResManager", "get path error", null);
            } else {
                r6 r6Var = new r6(z7.a(strI));
                if (!r6Var.m() || r6Var.z() <= 0) {
                    CdnLogic.startSNSDownload(CdnLogic.createSNSDownload(it.f410548f, it.f410547e, 251, it.f410546d == 1 ? 20304 : CdnLogic.kMediaTypeAppVideo, strI), null, new s(it, strI, r6Var, nVar), 0);
                } else {
                    m2.j("MicroMsg.Maas.MusicVideoResManager", it.f410548f + ' ' + it.f410546d + " already cached at " + strI + ", fileSize: " + r6Var.z() + ", url: " + it.f410547e, null);
                    nVar.resumeWith(Result.m311constructorimpl(strI));
                }
            }
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
            t76Var = it;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t76Var = (t76) this.f9096d;
            ResultKt.throwOnFailure(obj);
        }
        t76Var.f410547e = (String) obj;
        return f0.f319900a;
    }
}
