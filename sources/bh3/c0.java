package bh3;

import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes6.dex */
public class c0 extends xg3.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f15953a;

    public c0(ComposeUI composeUI) {
        this.f15953a = composeUI;
    }

    @Override // xg3.y
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "sync addr complete", null);
        ComposeUI composeUI = this.f15953a;
        q2 q2Var = new q2(composeUI, composeUI.f145639y.e(null));
        composeUI.f145620f.setAddrsAdapter(q2Var);
        composeUI.f145625m.setAddrsAdapter(q2Var);
        composeUI.f145628p.setAddrsAdapter(q2Var);
    }
}
