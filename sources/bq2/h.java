package bq2;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f17382d;

    public h(i iVar) {
        this.f17382d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        i iVar = this.f17382d;
        iVar.getClass();
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do finish", null);
        iVar.f17391d.finish();
    }
}
