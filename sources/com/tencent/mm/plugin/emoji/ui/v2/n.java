package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.Message;
import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class n extends q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreV2RewardDetailUI f92864a;

    public n(EmojiStoreV2RewardDetailUI emojiStoreV2RewardDetailUI) {
        this.f92864a = emojiStoreV2RewardDetailUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        View view;
        int i16 = message.what;
        EmojiStoreV2RewardDetailUI emojiStoreV2RewardDetailUI = this.f92864a;
        if (i16 != 1001) {
            if (i16 == 1002 && (view = emojiStoreV2RewardDetailUI.f92761s) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        View view2 = emojiStoreV2RewardDetailUI.f92761s;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
