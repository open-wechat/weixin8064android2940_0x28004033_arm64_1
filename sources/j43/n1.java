package j43;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f276734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276735e;

    public n1(MassSendMsgUI massSendMsgUI, Intent intent) {
        this.f276735e = massSendMsgUI;
        this.f276734d = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = MassSendMsgUI.f139763w;
        this.f276735e.Q6(this.f276734d);
    }
}
