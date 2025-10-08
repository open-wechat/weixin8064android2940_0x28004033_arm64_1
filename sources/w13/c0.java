package w13;

import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v13.c f388348d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388349e;

    public c0(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI, v13.c cVar) {
        this.f388349e = luckyMoneyF2FReceiveUI;
        this.f388348d = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.protobuf.g gVar = this.f388348d.f377829x;
        LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI = this.f388349e;
        if (gVar == null || gVar.f181696a.length <= 0) {
            luckyMoneyF2FReceiveUI.finish();
        } else {
            luckyMoneyF2FReceiveUI.doSceneProgress(new v13.c(luckyMoneyF2FReceiveUI.f136437o, gVar), true);
        }
    }
}
