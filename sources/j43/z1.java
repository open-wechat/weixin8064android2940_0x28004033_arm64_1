package j43;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class z1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f276798d;

    /* renamed from: e */
    public final /* synthetic */ a2 f276799e;

    public z1(a2 a2Var, String str) {
        this.f276799e = a2Var;
        this.f276798d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("CropImage_OutputPath", this.f276798d);
        MassSendMsgUI massSendMsgUI = this.f276799e.f276649d;
        int i17 = MassSendMsgUI.f139763w;
        massSendMsgUI.M6(intent);
    }
}
