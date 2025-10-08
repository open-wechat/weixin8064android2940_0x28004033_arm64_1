package j43;

import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.l3;
import java.io.IOException;
import nt0.n8;
import wq4.jf0;
import wq4.nh5;

/* loaded from: classes7.dex */
public class r implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f276751a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f276752b;

    public r(u uVar, IEmojiInfo iEmojiInfo) {
        this.f276752b = uVar;
        this.f276751a = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        IEmojiInfo iEmojiInfo = this.f276751a;
        u uVar = this.f276752b;
        MassSendMsgUI massSendMsgUI = uVar.f276767a;
        try {
            jf0 jf0Var = new jf0();
            jf0Var.f402324d = iEmojiInfo.getMd5();
            jf0Var.f402326f = iEmojiInfo.getSize();
            jf0Var.f402328h = iEmojiInfo.getType();
            jf0Var.f402330m = iEmojiInfo.j();
            jf0Var.f402325e = 0;
            jf0Var.f402334q = 0;
            jf0Var.f402327g = new nh5();
            h43.y yVar = new h43.y();
            yVar.f259051h = iEmojiInfo.getMd5();
            yVar.f259053m = uVar.f276773g;
            yVar.f259054n = uVar.f276774h.size();
            byte[] byteArray = jf0Var.toByteArray();
            yVar.f259065y = byteArray;
            if (byteArray == null) {
                byteArray = new byte[0];
            }
            yVar.f259058r = byteArray.length;
            yVar.f259055o = 47;
            h43.g0 g0Var = new h43.g0(yVar, uVar.f276775i, 0);
            n8.e().g(g0Var);
            MassSendMsgUI massSendMsgUI2 = uVar.f276767a;
            uVar.f276772f = tw4.e1.P(massSendMsgUI2, massSendMsgUI2.getString(R.string.f46545yv), massSendMsgUI.getString(R.string.iin), true, true, new s(uVar, g0Var));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MassSendFooterEventImpl", e16, "", new Object[0]);
            co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.dbd), 0).show();
        }
    }
}
