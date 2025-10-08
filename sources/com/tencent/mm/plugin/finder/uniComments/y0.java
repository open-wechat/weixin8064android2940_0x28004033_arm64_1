package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;

/* loaded from: classes3.dex */
public final class y0 implements com.tencent.mm.plugin.finder.ui.at.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122683a;

    public y0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122683a = textStatusCommentFooter;
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.a
    public void a(String displayName, String username) {
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.storage.y2 y2Var = TextStatusCommentFooter.N;
        TextStatusCommentFooter textStatusCommentFooter = this.f122683a;
        String string = textStatusCommentFooter.getEditText().getText().toString();
        int selectionEnd = textStatusCommentFooter.getEditText().getSelectionEnd();
        int length = string.length();
        if (selectionEnd > length) {
            selectionEnd = length;
        }
        int i16 = selectionEnd - 1;
        if (i16 < 0) {
            i16 = 0;
        }
        String str = kotlin.jvm.internal.o.b(string.subSequence(i16, selectionEnd).toString(), "@") ? "" : "@";
        long length2 = displayName.length() + 2;
        if (selectionEnd > string.length()) {
            selectionEnd = string.length();
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = string.substring(0, selectionEnd);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(str);
        sb6.append(displayName);
        sb6.append('\u2005');
        String strSubstring2 = string.substring(selectionEnd, string.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        String string2 = sb6.toString();
        int length3 = selectionEnd + str.length() + displayName.length() + 1;
        FinderCommentEditText editText = textStatusCommentFooter.getEditText();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textStatusCommentFooter.getContext();
        ((w90.e) xVar).getClass();
        editText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
        textStatusCommentFooter.getEditText().setSelection(length3);
        textStatusCommentFooter.getEditText().postDelayed(new v0(textStatusCommentFooter), 200L);
        textStatusCommentFooter.I.add(new dm2.a(username, displayName, -1L, length2));
    }
}
