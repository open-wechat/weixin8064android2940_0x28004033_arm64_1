package cq2;

import android.content.DialogInterface;
import android.widget.CheckBox;
import com.tencent.mm.storage.y2;

/* loaded from: classes3.dex */
public class f2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f205302d;

    public f2(j2 j2Var, CheckBox checkBox) {
        this.f205302d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f205302d.isChecked()) {
            rg0.j1.u().d().x(y2.USERINFO_FINGER_PRINT_SHOW_OPEN_GUIDE_IN_TRANSPARENT_NEW_BOOLEAN_SYNC, Boolean.TRUE);
        }
    }
}
