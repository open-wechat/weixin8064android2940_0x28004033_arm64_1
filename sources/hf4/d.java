package hf4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import rf4.y0;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f261280d;

    public d(f fVar) {
        this.f261280d = fVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BindCardProcess", "NetSceneTenpayBindBankcard dialog lOk", null);
        f fVar = this.f261280d;
        fVar.f390011b.d(new if4.a(fVar.f261281c, "1", ""), true);
        y0.a(1);
    }
}
