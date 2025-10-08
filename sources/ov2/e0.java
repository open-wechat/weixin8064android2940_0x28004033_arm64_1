package ov2;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class e0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322623d;

    public e0(PostCommentDialogUI postCommentDialogUI) {
        this.f322623d = postCommentDialogUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        PostCommentDialogUI postCommentDialogUI = this.f322623d;
        GameInputConfig gameInputConfig = postCommentDialogUI.f131595t;
        boolean z16 = gameInputConfig != null && gameInputConfig.canShowAtSomeoneView;
        s sVar = postCommentDialogUI.E;
        if (z16) {
            if (postCommentDialogUI.f131600y) {
                MMEditText mMEditText = postCommentDialogUI.f131584f;
                if (mMEditText == null) {
                    kotlin.jvm.internal.o.o("gameCommentInputTxt");
                    throw null;
                }
                postCommentDialogUI.M6(mMEditText.getSelectionStart(), false, "");
                postCommentDialogUI.f131600y = false;
            }
            if (postCommentDialogUI.f131601z) {
                postCommentDialogUI.P6();
                postCommentDialogUI.f131601z = false;
            }
            if (sVar.f322667a) {
                postCommentDialogUI.N6().l1(sVar.f322668b);
            }
        }
        if (editable != null) {
            if (!(wk5.n0.q0(editable.toString()).toString().length() == 0)) {
                Button button = postCommentDialogUI.f131589n;
                if (button == null) {
                    kotlin.jvm.internal.o.o("btSendComment");
                    throw null;
                }
                button.setEnabled(true);
                Button button2 = postCommentDialogUI.f131589n;
                if (button2 != null) {
                    button2.setVisibility(0);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("btSendComment");
                    throw null;
                }
            }
            GameInputConfig gameInputConfig2 = postCommentDialogUI.f131595t;
            if (gameInputConfig2 != null && gameInputConfig2.canShowAtSomeoneView) {
                sVar.f322670d.clear();
                ((ArrayList) sVar.f322669c).clear();
                sVar.f322671e.clear();
                postCommentDialogUI.N6().setSelectedDatas(sVar.f322669c);
                postCommentDialogUI.N6().l1("");
                View view = postCommentDialogUI.f131591p;
                if (view == null) {
                    kotlin.jvm.internal.o.o("atSomeoneLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Button button3 = postCommentDialogUI.f131589n;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("btSendComment");
                throw null;
            }
            button3.setEnabled(false);
            GameInputConfig gameInputConfig3 = postCommentDialogUI.f131595t;
            if (gameInputConfig3 != null && gameInputConfig3.hideImgBtn) {
                ImageView imageView = postCommentDialogUI.f131587i;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("ivPicIcon");
                    throw null;
                }
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = postCommentDialogUI.f131587i;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("ivPicIcon");
                    throw null;
                }
                imageView2.setVisibility(0);
            }
            Button button4 = postCommentDialogUI.f131589n;
            if (button4 != null) {
                button4.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("btSendComment");
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x000d  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void beforeTextChanged(java.lang.CharSequence r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI r5 = r4.f322623d
            com.tencent.mm.plugin.game.api.GameInputConfig r6 = r5.f131595t
            r7 = 0
            if (r6 == 0) goto Ld
            boolean r6 = r6.canShowAtSomeoneView
            r8 = 1
            if (r6 != r8) goto Ld
            goto Le
        Ld:
            r8 = r7
        Le:
            if (r8 != 0) goto L11
            return
        L11:
            com.tencent.mm.ui.widget.MMEditText r6 = r5.f131584f
            java.lang.String r8 = "gameCommentInputTxt"
            r0 = 0
            if (r6 == 0) goto L6a
            android.text.Editable r6 = r6.getText()
            java.lang.String r1 = "getText(...)"
            kotlin.jvm.internal.o.f(r6, r1)
            com.tencent.mm.ui.widget.MMEditText r2 = r5.f131584f
            if (r2 == 0) goto L66
            int r2 = r2.getSelectionStart()
            java.lang.CharSequence r6 = r6.subSequence(r7, r2)
            java.lang.String r6 = r6.toString()
            r2 = 8197(0x2005, float:1.1486E-41)
            r3 = 2
            boolean r6 = wk5.n0.B(r6, r2, r7, r3, r0)
            r5.f131600y = r6
            com.tencent.mm.ui.widget.MMEditText r6 = r5.f131584f
            if (r6 == 0) goto L62
            android.text.Editable r6 = r6.getText()
            kotlin.jvm.internal.o.f(r6, r1)
            com.tencent.mm.ui.widget.MMEditText r1 = r5.f131584f
            if (r1 == 0) goto L5e
            int r8 = r1.getSelectionStart()
            java.lang.CharSequence r6 = r6.subSequence(r7, r8)
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "@"
            boolean r6 = wk5.i0.m(r6, r8, r7, r3, r0)
            r5.f131601z = r6
            return
        L5e:
            kotlin.jvm.internal.o.o(r8)
            throw r0
        L62:
            kotlin.jvm.internal.o.o(r8)
            throw r0
        L66:
            kotlin.jvm.internal.o.o(r8)
            throw r0
        L6a:
            kotlin.jvm.internal.o.o(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ov2.e0.beforeTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        PostCommentDialogUI postCommentDialogUI = this.f322623d;
        GameInputConfig gameInputConfig = postCommentDialogUI.f131595t;
        if (!(gameInputConfig != null && gameInputConfig.canShowAtSomeoneView)) {
            return;
        }
        s sVar = postCommentDialogUI.E;
        if (i18 != 0) {
            postCommentDialogUI.f131600y = false;
            postCommentDialogUI.f131601z = false;
            String strSubstring = String.valueOf(charSequence).substring(i16, i16 + i18);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            if (!wk5.n0.z(strSubstring, '\u2005', false, 2, null)) {
                for (Map.Entry entry : sVar.f322671e.entrySet()) {
                    if (i16 <= ((Number) ((oh5.l) entry.getValue()).f319907d).intValue()) {
                        entry.setValue(new oh5.l(Integer.valueOf(((Number) ((oh5.l) entry.getValue()).f319907d).intValue() + i18), Integer.valueOf(((Number) ((oh5.l) entry.getValue()).f319908e).intValue() + i18)));
                    }
                }
            }
            if (kotlin.jvm.internal.o.b(strSubstring, " ") || (!sVar.f322667a && !wk5.n0.z(strSubstring, '\u2005', false, 2, null))) {
                View view = postCommentDialogUI.f131591p;
                if (view == null) {
                    kotlin.jvm.internal.o.o("atSomeoneLayout");
                    throw null;
                }
                if (view.getVisibility() == 0) {
                    postCommentDialogUI.P6();
                    return;
                }
            }
            if (sVar.f322667a) {
                String str = sVar.f322668b + strSubstring;
                kotlin.jvm.internal.o.g(str, "<set-?>");
                sVar.f322668b = str;
            }
            if (kotlin.jvm.internal.o.b(strSubstring, "@")) {
                View view2 = postCommentDialogUI.f131591p;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("atSomeoneLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "updateAtPosInfo", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "updateAtPosInfo", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.f322668b = "";
                sVar.f322667a = true;
                com.tencent.mm.game.report.l.c(postCommentDialogUI.getContext(), 101, 1, 0, 1, 0, null);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.o.b(sVar.f322668b, "")) {
            if (sVar.f322668b.length() - i17 <= 0) {
                sVar.f322668b = "";
                return;
            }
            String str2 = sVar.f322668b;
            String strSubstring2 = str2.substring(0, str2.length() - i17);
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            sVar.f322668b = strSubstring2;
            return;
        }
        Iterator it = sVar.f322671e.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            List<String> list = sVar.f322669c;
            if (!zHasNext) {
                postCommentDialogUI.N6().setSelectedDatas(list);
                sVar.f322667a = false;
                return;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            Map.Entry entry2 = (Map.Entry) next;
            int iIntValue = ((Number) ((oh5.l) entry2.getValue()).f319907d).intValue();
            HashMap map = sVar.f322670d;
            if (iIntValue >= i16) {
                if (((Number) ((oh5.l) entry2.getValue()).f319907d).intValue() >= i16 + i17) {
                    entry2.setValue(new oh5.l(Integer.valueOf(((Number) ((oh5.l) entry2.getValue()).f319907d).intValue() - i17), Integer.valueOf(((Number) ((oh5.l) entry2.getValue()).f319908e).intValue() - i17)));
                } else {
                    it.remove();
                    ((ArrayList) list).remove(entry2.getKey());
                    Integer num = (Integer) map.get(entry2.getKey());
                    if (num != null) {
                        postCommentDialogUI.N6().j1(num.intValue());
                    }
                    map.remove(entry2.getKey());
                }
            } else if (((Number) ((oh5.l) entry2.getValue()).f319908e).intValue() >= i16 + i17) {
                it.remove();
                ((ArrayList) list).remove(entry2.getKey());
                Integer num2 = (Integer) map.get(entry2.getKey());
                if (num2 != null) {
                    postCommentDialogUI.N6().j1(num2.intValue());
                }
                map.remove(entry2.getKey());
            }
        }
    }
}
