package j43;

import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class w1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276788a;

    public w1(MassSendMsgUI massSendMsgUI) {
        this.f276788a = massSendMsgUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f276788a.finish();
    }
}
