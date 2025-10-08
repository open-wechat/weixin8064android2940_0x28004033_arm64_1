package j43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f276760d;

    public s1(t1 t1Var) {
        this.f276760d = t1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t1 t1Var = this.f276760d;
        MassSendMsgUI massSendMsgUI = t1Var.f276766g.f276781a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.k76), 0).show();
        r3 r3Var = t1Var.f276766g.f276781a.f139773q;
        if (r3Var != null) {
            r3Var.dismiss();
            t1Var.f276766g.f276781a.f139773q = null;
        }
    }
}
