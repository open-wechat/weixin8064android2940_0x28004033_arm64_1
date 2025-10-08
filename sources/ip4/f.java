package ip4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import ct4.f0;
import ct4.r;
import ct4.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lip4/f;", "Lct4/f0;", "Lip4/g;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class f extends f0<g, ft4.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(z zVar, ft4.b bVar, Continuation continuation) {
        i8 msgInfo = ((g) bVar).f271868b;
        if (((u1) ((i3) j1.s(i3.class))).Ka().Ka(msgInfo) <= 0) {
            return new a("BaseInsertMsgPPC: insert msg error");
        }
        o.g(msgInfo, "msgInfo");
        z zVarH = h();
        o.g(zVarH, "<this>");
        com.tencent.mm.pluginsdk.model.app.d dVar = (com.tencent.mm.pluginsdk.model.app.d) zVarH.i("file_app_attach_info");
        dVar.field_msgInfoId = msgInfo.getMsgId();
        dVar.field_msgInfoTalker = msgInfo.V0();
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = true, stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVar.field_status = 101;
        l5.aa().update(dVar, new String[0]);
        h().l("file_app_attach_info", dVar);
        h().l("file_msg_info", msgInfo);
        kp4.g.f293499a.a(null, msgInfo);
        return new e(msgInfo);
    }
}
