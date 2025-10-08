package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;

/* loaded from: classes7.dex */
public class k2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BindMobileUI f341060e;

    public k2(BindMobileUI bindMobileUI, String str) {
        this.f341060e = bindMobileUI;
        this.f341059d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BindMobileUI bindMobileUI = this.f341060e;
        sz0.m1 m1Var = bindMobileUI.f68805n;
        String str = this.f341059d;
        if (m1Var == null) {
            bindMobileUI.f68805n = new sz0.m1(sz0.l1.BINDMOBILE, bindMobileUI, new q2(bindMobileUI, str));
        }
        bindMobileUI.f68805n.d(str);
        if (bindMobileUI.B) {
            bindMobileUI.f68805n.f359759n = false;
        }
    }
}
