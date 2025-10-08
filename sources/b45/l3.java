package b45;

import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class l3 implements vt0.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12188a;

    public l3(SelectConversationUI selectConversationUI) {
        this.f12188a = selectConversationUI;
    }

    @Override // vt0.m0
    public void a(boolean z16) {
        this.f12188a.f197619d2 = z16;
    }

    @Override // vt0.m0
    public void b() {
        SelectConversationUI selectConversationUI = this.f12188a;
        selectConversationUI.f197618c2 = 1;
        o7.b(selectConversationUI, null);
    }
}
