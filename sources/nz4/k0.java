package nz4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f315698a = new k0();

    public final com.tencent.mm.pluginsdk.model.app.d a(e params) {
        kotlin.jvm.internal.o.g(params, "params");
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(params.f315652b, params.f315653c);
        if (dVarR0 != null) {
            Long lValueOf = Long.valueOf(params.f315652b);
            int i16 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachDownLoadUtil", "summerapp getAppAttachInfo by msgId [%d] stack[%s]", lValueOf, new yy0.s1());
            return dVarR0;
        }
        if (params.f315651a == 74) {
            return null;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(params.f315654d);
        if (dVarG == null) {
            int i17 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachDownLoadUtil", "summerapp getAppAttachInfo by msgId and mediaId is null stack[%s]", new yy0.s1());
            return null;
        }
        if (dVarG.field_msgInfoId != params.f315652b && !w6.k(dVarG.field_fileFullPath)) {
            com.tencent.mm.pluginsdk.model.app.t0.s(params.f315652b, params.f315653c, params.f315655e, null);
            com.tencent.mm.pluginsdk.model.app.d dVarR02 = l5.aa().R0(params.f315652b, params.f315653c);
            if (dVarR02 == null) {
                int i18 = yy0.t1.f440489a;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachDownLoadUtil", "summerapp getAppAttachInfo create new info from local but failed stack[%s]", new yy0.s1());
                return dVarG;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new j0(dVarG, dVarR02), "copyAttachFromLocal");
        }
        return dVarG;
    }
}
