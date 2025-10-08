package tf3;

import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.b1;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public class w implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f364284a;

    public w(a0 a0Var) {
        this.f364284a = a0Var;
    }

    @Override // com.tencent.mm.chatroom.ui.b1
    public void a(CheckBox checkBox) {
        checkBox.setText(R.string.nbb);
    }

    @Override // com.tencent.mm.chatroom.ui.b1
    public void b(CheckBox checkBox) throws NoSuchAlgorithmException {
        boolean zIsChecked = checkBox.isChecked();
        a0 a0Var = this.f364284a;
        a0Var.f364244e.h1();
        a0.b(a0Var, zIsChecked);
        if (a0Var.f364244e.getSource() == 18) {
            a0Var.f364245f = 9;
        }
    }
}
