package gq2;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f255362d;

    public a1(j1 j1Var) {
        this.f255362d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "showSuccessAlert, finish ui!", null);
        this.f255362d.getActivity().finish();
    }
}
