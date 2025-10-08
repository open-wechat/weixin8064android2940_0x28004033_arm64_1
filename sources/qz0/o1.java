package qz0;

import android.widget.EditText;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class o1 implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindMContactUI f341089a;

    public o1(BindMContactUI bindMContactUI) {
        this.f341089a = bindMContactUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        StringBuilder sb6 = new StringBuilder("");
        BindMContactUI bindMContactUI = this.f341089a;
        sb6.append((Object) bindMContactUI.f68756f.getText());
        if (!x8.K0(sb6.toString().trim())) {
            return true;
        }
        if (x8.K0(null)) {
            bindMContactUI.f68756f.setText("");
            return true;
        }
        bindMContactUI.f68756f.setText((CharSequence) null);
        EditText editText = bindMContactUI.f68756f;
        throw null;
    }

    public String toString() {
        return super.toString() + "|initView";
    }
}
