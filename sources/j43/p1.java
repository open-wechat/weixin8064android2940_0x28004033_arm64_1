package j43;

import android.content.DialogInterface;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class p1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aw0.j0 f276743d;

    public p1(MassSendMsgUI massSendMsgUI, aw0.j0 j0Var) {
        this.f276743d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f276743d.f9788b = null;
    }
}
