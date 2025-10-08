package j43;

import android.content.DialogInterface;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class d2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h43.g0 f276664d;

    public d2(MassSendMsgUI massSendMsgUI, h43.g0 g0Var) {
        this.f276664d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f276664d);
    }
}
