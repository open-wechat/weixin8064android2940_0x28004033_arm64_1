package com.tencent.mm.plugin.emoji.ui;

import android.os.Message;
import android.view.View;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class i0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92612a;

    public i0(EmojiCustomUI emojiCustomUI) {
        this.f92612a = emojiCustomUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        EmojiCustomUI emojiCustomUI = this.f92612a;
        switch (i16) {
            case 1001:
                jq.r0 r0Var = emojiCustomUI.f92325n;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "dz[updateSyncView status:%s]", r0Var.toString());
                if (emojiCustomUI.f92319e != p0.EDIT) {
                    int iOrdinal = r0Var.ordinal();
                    com.tencent.mm.sdk.platformtools.q3 q3Var = emojiCustomUI.S;
                    if (iOrdinal != 0 && iOrdinal != 5) {
                        if (iOrdinal == 2) {
                            if (w4.i(emojiCustomUI) == 0) {
                                if ((w4.i(emojiCustomUI) == 0) && !emojiCustomUI.f92329r) {
                                    emojiCustomUI.f92329r = true;
                                    if (q3Var != null) {
                                        q3Var.sendEmptyMessageDelayed(1003, 0);
                                    }
                                    emojiCustomUI.Q6(o0.EMPTY);
                                }
                            } else {
                                emojiCustomUI.f92329r = false;
                                View view = emojiCustomUI.f92326o;
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(0);
                                Collections.reverse(arrayList);
                                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "handleLoaderStateChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "handleLoaderStateChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                emojiCustomUI.Q6(o0.PAUSE);
                            }
                            p0 p0Var = emojiCustomUI.f92319e;
                            p0 p0Var2 = p0.SYNCING;
                            if (p0Var != p0Var2) {
                                emojiCustomUI.T6(p0Var2);
                                break;
                            }
                        } else if (iOrdinal == 3) {
                            emojiCustomUI.f92329r = false;
                            if (q3Var != null) {
                                q3Var.removeMessages(1003);
                            }
                            View view2 = emojiCustomUI.f92326o;
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(0);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "handleLoaderStateChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "handleLoaderStateChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            emojiCustomUI.Q6(o0.START);
                            emojiCustomUI.T6(p0.WITH_OUT_ADD);
                            break;
                        }
                    } else {
                        emojiCustomUI.f92329r = false;
                        if (q3Var != null) {
                            q3Var.sendEmptyMessageDelayed(1003, 0);
                        }
                        emojiCustomUI.T6(p0.NORMAL);
                        break;
                    }
                }
                break;
            case 1002:
                emojiCustomUI.f92323i.e();
                w4.y(emojiCustomUI);
                break;
            case 1003:
                View view3 = emojiCustomUI.f92326o;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$4", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$4", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                break;
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiCustomUI", "unknow Msg", null);
                break;
        }
    }
}
