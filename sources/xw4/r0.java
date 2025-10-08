package xw4;

import android.app.ProgressDialog;
import bu0.x2;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import nt0.n9;

/* loaded from: classes7.dex */
public class r0 implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f428119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizChatroomInfoUI f428120e;

    public r0(BizChatroomInfoUI bizChatroomInfoUI, ProgressDialog progressDialog) {
        this.f428120e = bizChatroomInfoUI;
        this.f428119d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f428120e.G;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f428119d;
        if (progressDialog != null) {
            cu0.g gVarFa = x2.Fa();
            BizChatroomInfoUI bizChatroomInfoUI = this.f428120e;
            gVarFa.O0(bizChatroomInfoUI.f186354q);
            x2.ya().x0(bizChatroomInfoUI.f186354q);
            progressDialog.dismiss();
        }
    }
}
