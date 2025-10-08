package bq2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;

/* loaded from: classes14.dex */
public class s implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletFaceIdDialog f17397a;

    public s(WalletFaceIdDialog walletFaceIdDialog) {
        this.f17397a = walletFaceIdDialog;
    }

    @Override // bq2.c
    public void onStart() {
    }

    @Override // bq2.c
    public void onStop() throws Resources.NotFoundException {
        this.f17397a.f128790d.a(R.drawable.f38251te, null);
    }
}
