package j43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.pluginsdk.ui.chat.q4;
import com.tencent.mm.sdk.platformtools.f3;

/* loaded from: classes7.dex */
public class k implements com.tencent.mm.modelbase.e1 {

    /* renamed from: a */
    public final /* synthetic */ u f276706a;

    public k(u uVar) {
        this.f276706a = uVar;
    }

    @Override // com.tencent.mm.modelbase.e1
    public void a() {
        u uVar = this.f276706a;
        uVar.f276769c.reset();
        uVar.f276776j.d();
        uVar.f276779m.d();
        f3.b("keep_app_silent");
        uVar.f276768b.E0(q4.Error);
        MassSendMsgUI massSendMsgUI = uVar.f276767a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.b5c), 0).show();
    }
}
