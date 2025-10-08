package j43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class u1 implements aw0.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276781a;

    public u1(MassSendMsgUI massSendMsgUI) {
        this.f276781a = massSendMsgUI;
    }

    @Override // aw0.i0
    public void a(int i16, String str, String str2, String str3, int i17) {
        if (i16 >= 0 || i16 == -50002) {
            ot4.d.b(new t1(this, str, str3, i17), "MassSend_Remux");
            return;
        }
        MassSendMsgUI massSendMsgUI = this.f276781a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.f49182k75), 0).show();
        r3 r3Var = massSendMsgUI.f139773q;
        if (r3Var != null) {
            r3Var.dismiss();
            massSendMsgUI.f139773q = null;
        }
    }
}
