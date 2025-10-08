package qz0;

import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes7.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341036d;

    public h1(BindMContactIntroUI bindMContactIntroUI) {
        this.f341036d = bindMContactIntroUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BindMContactIntroUI bindMContactIntroUI = this.f341036d;
        int measuredWidth = bindMContactIntroUI.f68739m.getMeasuredWidth();
        if (bindMContactIntroUI.f68740n.getMeasuredWidth() < measuredWidth) {
            bindMContactIntroUI.f68740n.setWidth(measuredWidth);
        }
    }
}
