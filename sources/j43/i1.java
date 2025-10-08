package j43;

import android.content.DialogInterface;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class i1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aw0.j0 f276691d;

    public i1(MassSendMsgUI massSendMsgUI, aw0.j0 j0Var) {
        this.f276691d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f276691d.f9788b = null;
    }
}
