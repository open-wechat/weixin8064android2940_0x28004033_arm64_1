package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes6.dex */
public class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341058d;

    public k1(BindMContactIntroUI bindMContactIntroUI) {
        this.f341058d = bindMContactIntroUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BindMContactIntroUI bindMContactIntroUI = this.f341058d;
        String str = bindMContactIntroUI.f68742p;
        if (str == null || str.equals("")) {
            return;
        }
        rg0.j1.d().g(new rz0.e1(2));
        BindMContactIntroUI bindMContactIntroUI2 = this.f341058d;
        bindMContactIntroUI2.f68743q = tw4.e1.P(bindMContactIntroUI2, bindMContactIntroUI2.getString(R.string.f46545yv), bindMContactIntroUI.getString(R.string.f46439vx), true, true, new j1(this));
    }
}
