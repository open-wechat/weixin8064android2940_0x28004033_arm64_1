package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.Message;
import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class v extends q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92894a;

    public v(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92894a = emojiStoreV2SingleProductUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92894a;
        if (i16 == 1001) {
            View view = emojiStoreV2SingleProductUI.B;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (i16 != 1002) {
            if (i16 != 1004) {
                return;
            }
            int i17 = EmojiStoreV2SingleProductUI.V;
            emojiStoreV2SingleProductUI.K6();
            return;
        }
        View view2 = emojiStoreV2SingleProductUI.B;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        sendEmptyMessage(1003);
    }
}
