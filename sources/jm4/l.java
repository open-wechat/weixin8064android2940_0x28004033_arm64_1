package jm4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import rf4.y0;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f281362d;

    public l(n nVar) {
        this.f281362d = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.OpenWXCreditProcess", "NetSceneTenpayBindBankcard dialog lOk", null);
        n nVar = this.f281362d;
        nVar.f390011b.d(new if4.a(nVar.f281363c, "1", ""), true);
        y0.a(1);
    }
}
