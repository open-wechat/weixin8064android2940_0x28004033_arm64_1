package b45;

import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12233d;

    public o4(SelectConversationUI selectConversationUI) {
        this.f12233d = selectConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f12233d.finish();
    }
}
