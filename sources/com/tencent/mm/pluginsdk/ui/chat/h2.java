package com.tencent.mm.pluginsdk.ui.chat;

import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.view.View;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class h2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180030d;

    public h2(ChatFooter chatFooter) {
        this.f180030d = chatFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            ChatFooter chatFooter = this.f180030d;
            int width = chatFooter.C3.getWidth();
            int lineCount = chatFooter.D3.getLineCount();
            int i16 = lineCount - chatFooter.f179781w4;
            int iAbs = Math.abs(width - chatFooter.F4);
            m4 m4Var = m4.MODE_TRANS;
            if (iAbs > 100 && chatFooter.f179705i5 == m4Var && i16 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "afterTextChanged() diffWidth:%s, transWidth:%s, layoutWidth:%s", Integer.valueOf(iAbs), Integer.valueOf(chatFooter.F4), Integer.valueOf(width));
            }
            if (i16 != 0 && chatFooter.f179705i5 == m4Var) {
                int lineHeight = chatFooter.D3.getLineHeight();
                int selectionStart = chatFooter.D3.getSelectionStart();
                Layout layout = chatFooter.D3.getLayout();
                if (layout != null) {
                    int lineForOffset = layout.getLineForOffset(selectionStart);
                    int lineBottom = layout.getLineBottom(lineForOffset) - layout.getLineTop(lineForOffset);
                    if (lineBottom > lineHeight) {
                        lineHeight = lineBottom;
                    }
                }
                int height = chatFooter.C3.getHeight() + (lineHeight * i16);
                if (chatFooter.V1) {
                    chatFooter.K4 = Math.min(Math.max(chatFooter.E4, height), chatFooter.M4);
                } else {
                    chatFooter.K4 = Math.min(Math.max(chatFooter.E4, height), chatFooter.L4);
                    if (chatFooter.K4 == chatFooter.L4 && chatFooter.D3.getPaddingBottom() == 0) {
                        int iA = lk.a(chatFooter.getContext(), 20);
                        chatFooter.D3.setPadding(iA, iA, iA, lk.a(chatFooter.getContext(), 42));
                    }
                }
                int i17 = chatFooter.K4;
                int i18 = chatFooter.L4;
                int i19 = chatFooter.f179781w4;
                chatFooter.x(false);
                chatFooter.f179781w4 = lineCount;
            }
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            if (1 == gVar.f165423u) {
                gVar.f165422t = 1;
            }
            if (chatFooter.I3.getVisibility() != 0 || com.tencent.mm.sdk.platformtools.x8.K0(chatFooter.f179733o5)) {
                return;
            }
            String string = editable.toString();
            String str = (String) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(chatFooter.f179782w5));
            if (str == null || string == null || string.equals(str)) {
                return;
            }
            View view = chatFooter.I3;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$51", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$51", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
