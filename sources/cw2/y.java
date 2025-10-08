package cw2;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ai;
import com.tencent.mm.ui.bi;

/* loaded from: classes7.dex */
public final class y implements dw2.v {

    /* renamed from: a */
    public final /* synthetic */ ProgressDialog f206584a;

    /* renamed from: b */
    public final /* synthetic */ i f206585b;

    /* renamed from: c */
    public final /* synthetic */ Context f206586c;

    public y(ProgressDialog progressDialog, i iVar, Context context) {
        this.f206584a = progressDialog;
        this.f206585b = iVar;
        this.f206586c = context;
    }

    @Override // dw2.v
    public void a(boolean z16, boolean z17) {
        m2.j("GameLife.PluginGameLife", "isBlackListAssociateWithWAGame isAssociate:%b,isOwnBlack:%b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        ProgressDialog progressDialog = this.f206584a;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f206584a.dismiss();
        }
        i iVar = this.f206585b;
        if (iVar != null) {
            bi biVar = (bi) iVar;
            biVar.f186294a.f185490r.f443487a = Boolean.valueOf(z17);
            biVar.f186294a.f185489q.f443487a = Boolean.valueOf(z16);
            biVar.f186294a.runOnUiThread(new ai(biVar));
        }
    }
}
