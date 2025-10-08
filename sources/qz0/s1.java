package qz0;

import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;

/* loaded from: classes7.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactUI f341126d;

    public s1(BindMContactUI bindMContactUI) {
        this.f341126d = bindMContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d()};
        BindMContactUI bindMContactUI = this.f341126d;
        c01.b.c(bindMContactUI, bindMContactUI.getString(R.string.f48079fr0, objArr), 30765, true);
        tw4.f.f(bindMContactUI);
    }
}
