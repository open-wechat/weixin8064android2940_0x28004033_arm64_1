package bh3;

import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes6.dex */
public class a0 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f15938d;

    public a0(ComposeUI composeUI) {
        this.f15938d = composeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ComposeUI composeUI = this.f15938d;
        composeUI.enableOptionMenu(ComposeUI.K6(composeUI, true));
        return true;
    }
}
