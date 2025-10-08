package fx4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;
import nt0.n8;
import oh3.l0;

/* loaded from: classes3.dex */
public class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ln.l f233992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f233993f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f233994g;

    public b(g gVar, String str, ln.l lVar, long j16, String str2) {
        this.f233991d = str;
        this.f233992e = lVar;
        this.f233993f = j16;
        this.f233994g = str2;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ChooseMsgFileCompat", "downloadAppAttachDirect errType:%d errCode:%d, errMsg:%s type:%d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() != 221) {
            return;
        }
        l0 l0Var = (l0) n1Var;
        String strO = l0Var.O();
        String str2 = this.f233991d;
        if (!str2.equals(strO)) {
            m2.s("MicroMsg.ChooseMsgFileCompat", "media:%s is not equal targetMedia:%s", str2, l0Var.O());
            return;
        }
        n8.e().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        ln.l lVar = this.f233992e;
        if (i16 == 0 && i17 == 0) {
            int i18 = l0Var.f319748t;
            m2.j("MicroMsg.ChooseMsgFileCompat", "downloadAppAttachDirect retCode:%d", Integer.valueOf(i18));
            if (i18 >= 0 || lVar == null) {
                return;
            }
            lVar.b(i18, "");
            return;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarF = t0.f(str2, this.f233993f, this.f233994g);
        if (dVarF == null || dVarF.field_status != 102) {
            if (lVar != null) {
                lVar.b(-1, str);
            }
        } else if (lVar != null) {
            lVar.b(1, str);
        }
    }
}
