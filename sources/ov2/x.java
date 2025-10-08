package ov2;

import android.view.View;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322676d;

    public x(PostCommentDialogUI postCommentDialogUI) {
        this.f322676d = postCommentDialogUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0098  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r10) {
        /*
            r9 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$4"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r10)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r9
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI r10 = r9.f322676d
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r0 = r10.f131583e
            r1 = 0
            if (r0 == 0) goto Lc5
            int r0 = r0.getVisibility()
            java.lang.String r2 = "(Landroid/view/View;)V"
            java.lang.String r3 = "onClick"
            java.lang.String r4 = "android/view/View$OnClickListener"
            java.lang.String r5 = "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$4"
            if (r0 != 0) goto L3c
            com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI.K6(r10)
            r10.P6()
            ie0.a.h(r9, r5, r4, r3, r2)
            return
        L3c:
            com.tencent.mm.plugin.game.api.GameInputConfig r0 = r10.f131595t
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L48
            boolean r0 = r0.stickBtmIfNonEmpty
            if (r0 != r6) goto L48
            r0 = r6
            goto L49
        L48:
            r0 = r7
        L49:
            if (r0 == 0) goto L98
            com.tencent.mm.ui.widget.MMEditText r0 = r10.f131584f
            java.lang.String r8 = "gameCommentInputTxt"
            if (r0 == 0) goto L94
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L5f
            int r0 = r0.length()
            if (r0 != 0) goto L5e
            goto L5f
        L5e:
            r6 = r7
        L5f:
            if (r6 != 0) goto L98
            boolean r0 = r10.B
            if (r0 == 0) goto L98
            com.tencent.mm.ui.widget.MMEditText r0 = r10.f131584f
            if (r0 == 0) goto L90
            android.content.Context r6 = r0.getContext()
            java.lang.String r8 = "input_method"
            java.lang.Object r6 = r6.getSystemService(r8)
            boolean r8 = r6 instanceof android.view.inputmethod.InputMethodManager
            if (r8 == 0) goto L7a
            r1 = r6
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
        L7a:
            if (r1 == 0) goto L83
            android.os.IBinder r0 = r0.getWindowToken()
            r1.hideSoftInputFromWindow(r0, r7)
        L83:
            com.tencent.mm.plugin.game.luggage.ui.circle.GameEmojiPickView r0 = r10.O6()
            r1 = 8
            r0.setVisibility(r1)
            r10.P6()
            goto Lc1
        L90:
            kotlin.jvm.internal.o.o(r8)
            throw r1
        L94:
            kotlin.jvm.internal.o.o(r8)
            throw r1
        L98:
            boolean r0 = r10.C
            if (r0 == 0) goto Lb1
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z9.f182651c
            com.tencent.mm.ipcinvoker.type.IPCString r6 = new com.tencent.mm.ipcinvoker.type.IPCString
            com.tencent.mm.plugin.game.api.GameInputConfig r7 = r10.f131595t
            if (r7 == 0) goto La7
            java.lang.String r7 = r7.identifier
            goto La8
        La7:
            r7 = r1
        La8:
            r6.<init>(r7)
            java.lang.Class<com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI$a> r7 = com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI.a.class
            com.tencent.mm.ipcinvoker.d0.d(r0, r6, r7, r1)
            goto Lbe
        Lb1:
            vt2.y0 r0 = vt2.x0.f386125a
            com.tencent.mm.plugin.game.api.GameInputConfig r6 = r10.f131595t
            if (r6 == 0) goto Lba
            java.lang.String r6 = r6.identifier
            goto Lbb
        Lba:
            r6 = r1
        Lbb:
            r0.a(r6, r1)
        Lbe:
            r10.finish()
        Lc1:
            ie0.a.h(r9, r5, r4, r3, r2)
            return
        Lc5:
            java.lang.String r10 = "smileyPanel"
            kotlin.jvm.internal.o.o(r10)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ov2.x.onClick(android.view.View):void");
    }
}
