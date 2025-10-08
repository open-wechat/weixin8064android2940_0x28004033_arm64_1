package fx4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import oh3.i0;

/* loaded from: classes3.dex */
public class a implements u0 {

    /* renamed from: d */
    public final /* synthetic */ String f233989d;

    /* renamed from: e */
    public final /* synthetic */ ln.m f233990e;

    public a(g gVar, String str, ln.m mVar) {
        this.f233989d = str;
        this.f233990e = mVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ChooseMsgFileCompat", "tryInitAttachInfo errType:%d errCode:%d, errMsg:%s type:%d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() != 728) {
            return;
        }
        i0 i0Var = (i0) n1Var;
        com.tencent.mm.pluginsdk.model.app.d dVar = i0Var.f319709f;
        String str2 = dVar != null ? dVar.field_mediaSvrId : "";
        String str3 = this.f233989d;
        if (!str3.equals(str2)) {
            com.tencent.mm.pluginsdk.model.app.d dVar2 = i0Var.f319709f;
            m2.s("MicroMsg.ChooseMsgFileCompat", "media:%s is not equal targetMedia:%s", str3, dVar2 != null ? dVar2.field_mediaSvrId : "");
            return;
        }
        n8.e().s(728, this);
        ln.m mVar = this.f233990e;
        if (i16 == 0 && i17 == 0) {
            if (mVar != null) {
                ((eo1.g) mVar).a(0, "");
            }
        } else if (mVar != null) {
            ((eo1.g) mVar).a(i17, str);
        }
    }
}
