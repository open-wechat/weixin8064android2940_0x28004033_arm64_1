package eo1;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.TPOptionalID;
import ln.o;
import nt0.kc;
import nt0.n8;
import oh3.l0;

/* loaded from: classes3.dex */
public class g implements ln.m {

    /* renamed from: a */
    public final /* synthetic */ h f222466a;

    public g(h hVar) {
        this.f222466a = hVar;
    }

    public void a(int i16, String str) {
        m2.j("MicroMsg.MsgFileWorker_File", "InitAttachInfoCallback errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        h hVar = this.f222466a;
        if (i16 != 0) {
            m2.e("MicroMsg.MsgFileWorker_File", "init %s fail", hVar.f222458d);
            hVar.a();
            return;
        }
        o oVar = (o) n0.c(o.class);
        String str2 = hVar.f222469o;
        long j16 = hVar.f222468n;
        String strV0 = hVar.f222467m.V0();
        ((fx4.g) oVar).getClass();
        com.tencent.mm.pluginsdk.model.app.d dVarF = t0.f(str2, j16, strV0);
        ((fx4.g) ((o) n0.c(o.class))).getClass();
        fx4.d dVar = null;
        if (dVarF != null) {
            StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = false, stack = ");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
            dVarF.field_status = 101;
            dVarF.field_lastModifyTime = kc.e();
            l5.aa().update(dVarF, new String[0]);
        }
        o oVar2 = (o) n0.c(o.class);
        long j17 = hVar.f222468n;
        String strV02 = hVar.f222467m.V0();
        String str3 = hVar.f222469o;
        f fVar = new f(this, dVarF);
        fx4.g gVar = (fx4.g) oVar2;
        gVar.getClass();
        if (x8.K0(str3)) {
            m2.e("MicroMsg.ChooseMsgFileCompat", "downloadAppAttachDirect() mediaId is null, return", null);
        } else {
            n8.e().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, new fx4.b(gVar, str3, fVar, j17, strV02));
            l0 l0Var = new l0(j17, strV02, str3, new fx4.c(gVar, fVar));
            n8.e().g(l0Var);
            dVar = new fx4.d(gVar, l0Var);
        }
        hVar.f222470p = dVar;
    }
}
