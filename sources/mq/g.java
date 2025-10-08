package mq;

import android.view.View;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;

/* loaded from: classes7.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiPanelInputComponent f306170d;

    public g(EmojiPanelInputComponent emojiPanelInputComponent) {
        this.f306170d = emojiPanelInputComponent;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/emoji/view/EmojiPanelInputComponent$2"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.emoji.view.EmojiPanelInputComponent r7 = r6.f306170d
            android.widget.ImageButton r0 = r7.f61836i
            java.lang.Object r0 = r0.getTag()
            java.lang.String r1 = "keyboard"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La5
            mq.k r0 = r7.f61841q
            if (r0 == 0) goto L32
            r0.hideVKB()
        L32:
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r0 = r7.f61834g
            r0.i()
            int r0 = r7.f61839o
            r7.setBottomPanelHeight(r0)
            android.content.Context r0 = r7.getContext()
            boolean r0 = com.tencent.mm.sdk.platformtools.d2.j(r0)
            r1 = 0
            if (r0 == 0) goto L8b
            android.content.Context r0 = r7.getContext()
            int r0 = com.tencent.mm.ui.oj.j(r0)
            int r2 = r7.f61838n
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r7.f61837m
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "MicroMsg.EmojiPanelInputComponent"
            java.lang.String r4 = "is show key board %d, %d, %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            int r2 = r7.f61838n
            if (r2 <= 0) goto L75
            int r3 = r7.f61837m
            int r3 = r3 - r0
            if (r2 >= r3) goto L75
            r0 = 1
            goto L76
        L75:
            r0 = r1
        L76:
            if (r0 != 0) goto L7c
            boolean r0 = r7.f61840p
            if (r0 == 0) goto L8b
        L7c:
            r7.f61840p = r1
            y45.w r0 = r7.getInputPanelHelper()
            mq.j r1 = new mq.j
            r1.<init>(r7)
            r0.e(r1)
            goto L90
        L8b:
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r0 = r7.f61834g
            r0.setVisibility(r1)
        L90:
            d55.g r0 = r7.f61835h
            r0.j()
            android.widget.ImageButton r0 = r7.f61836i
            r1 = 2131231972(0x7f0804e4, float:1.808004E38)
            r0.setImageResource(r1)
            android.widget.ImageButton r7 = r7.f61836i
            java.lang.String r0 = "emoji"
            r7.setTag(r0)
            goto Lc1
        La5:
            d55.g r0 = r7.f61835h
            r0.j()
            r7.c()
            mq.k r0 = r7.f61841q
            if (r0 == 0) goto Lb4
            r0.showVKB()
        Lb4:
            android.widget.ImageButton r0 = r7.f61836i
            r2 = 2131231971(0x7f0804e3, float:1.8080038E38)
            r0.setImageResource(r2)
            android.widget.ImageButton r7 = r7.f61836i
            r7.setTag(r1)
        Lc1:
            java.lang.String r7 = "com/tencent/mm/emoji/view/EmojiPanelInputComponent$2"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r7, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mq.g.onClick(android.view.View):void");
    }
}
