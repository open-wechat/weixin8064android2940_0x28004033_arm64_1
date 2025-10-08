package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12156d;

    public j4(SelectConversationUI selectConversationUI) {
        this.f12156d = selectConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.putExtra("finish_by_forward_to_wework", true);
        int i16 = SelectConversationUI.f197614v2;
        SelectConversationUI selectConversationUI = this.f12156d;
        selectConversationUI.S7(0, intent);
        selectConversationUI.finish();
    }
}
