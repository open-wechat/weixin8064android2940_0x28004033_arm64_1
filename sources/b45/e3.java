package b45;

import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class e3 implements vt0.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r7 f12065a;

    public e3(SelectConversationUI selectConversationUI, r7 r7Var) {
        this.f12065a = r7Var;
    }

    @Override // vt0.l0
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "onLoadImageResult() result:%d", Integer.valueOf(i16));
        this.f12065a.a();
    }
}
