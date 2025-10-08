package com.tencent.mm.ui.chatting.viewitems;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class sr implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ur f192430d;

    public sr(ur urVar) {
        this.f192430d = urVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        ur urVar = this.f192430d;
        if (i16 == 0 && i17 == 0) {
            String strJ = urVar.f192837d.f192913d.j();
            if ((strJ != null ? rn0.q.u(strJ) : null) != null) {
                com.tencent.mm.pluginsdk.model.app.d dVarR0 = com.tencent.mm.pluginsdk.model.app.l5.aa().R0(urVar.f192837d.f192913d.getMsgId(), urVar.f192837d.f192913d.V0());
                if (dVarR0 != null) {
                    boolean zH = com.tencent.mm.vfs.w6.h(dVarR0.field_fileFullPath);
                    boolean zDelete = com.tencent.mm.pluginsdk.model.app.l5.aa().delete(dVarR0, "msgInfoId");
                    Boolean boolValueOf = Boolean.valueOf(zH);
                    Boolean boolValueOf2 = Boolean.valueOf(zDelete);
                    Long lValueOf = Long.valueOf(dVarR0.field_msgInfoId);
                    String str2 = dVarR0.field_mediaSvrId;
                    String str3 = dVarR0.field_fileFullPath;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerapp deleteAttachInfoAndFile deleteFile[%b] deleteInfo[%b] msgInfoId[%d] mediaSvrId[%s] path[%s] stack[%s]", boolValueOf, boolValueOf2, lValueOf, str2, str3, new com.tencent.mm.sdk.platformtools.c4());
                }
            }
            nt0.g9.f(urVar.f192837d.f192913d.getMsgId(), urVar.f192837d.f192913d.V0());
            co.a.makeText(urVar.f192837d.f192915f.f192999s.g(), urVar.f192837d.f192915f.f192999s.q().getString(R.string.b3f), 0).show();
        }
        nt0.n8.e().s(331, urVar.f192837d.f192915f.f193000t);
        wr wrVar = urVar.f192837d.f192915f;
        wrVar.f193000t = null;
        ProgressDialog progressDialog = wrVar.f193001u;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
