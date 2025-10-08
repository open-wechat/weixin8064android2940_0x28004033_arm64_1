package ey2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;

/* loaded from: classes10.dex */
public class w implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f224601d;

    public w(x xVar) {
        this.f224601d = xVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        HoneyPayCheckPwdUI.M6(this.f224601d.f224603b);
    }
}
