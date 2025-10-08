package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import wq4.k04;

/* loaded from: classes3.dex */
public final class n6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124663d;

    public n6(FinderCommentFooter finderCommentFooter) {
        this.f124663d = finderCommentFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        FinderCommentFooter finderCommentFooter = this.f124663d;
        finderCommentFooter.getEditText().postDelayed(new l6(finderCommentFooter), 160L);
        String strValueOf = String.valueOf(editable);
        Editable editableText = finderCommentFooter.getEditText().getEditableText();
        kotlin.jvm.internal.o.f(editableText, "getEditableText(...)");
        io2.d dVar = finderCommentFooter.f123180w1;
        dVar.b(strValueOf, editableText);
        dVar.f271712a.clear();
        Iterator it = dVar.f271713b.iterator();
        while (it.hasNext()) {
            k04 k04Var = (k04) it.next();
            if (k04Var.getInteger(5) != 5) {
                dVar.a(k04Var);
            }
        }
        if (j42.a0.a(finderCommentFooter.getFeedObj(), finderCommentFooter.getFromMention(), finderCommentFooter.getMentionExtFlag())) {
            finderCommentFooter.getSmileyPanel().setToSendText(String.valueOf(editable));
        }
        int commentTextLimit = (finderCommentFooter.getCommentTextLimit() / 2) - com.tencent.mm.ui.tools.q3.g(String.valueOf(editable));
        if (commentTextLimit < -999) {
            commentTextLimit = -999;
        }
        boolean z16 = false;
        if (commentTextLimit <= finderCommentFooter.getCommentTextLimitStart()) {
            finderCommentFooter.getLastWordCountTv().setVisibility(0);
            finderCommentFooter.getLastWordCountTv().setTextColor(finderCommentFooter.getContext().getResources().getColor(commentTextLimit >= 0 ? R.color.f35721pr : R.color.Red_100));
            finderCommentFooter.getLastWordCountTv().setText(String.valueOf(commentTextLimit));
            finderCommentFooter.getLastWordCountTv().post(new m6(editable, finderCommentFooter));
            return;
        }
        finderCommentFooter.getLastWordCountTv().setVisibility(8);
        ViewGroup.LayoutParams layoutParams = finderCommentFooter.getEditText().getLayoutParams();
        if (layoutParams != null && layoutParams.height == -2) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = finderCommentFooter.getEditText().getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
        }
        finderCommentFooter.getEditText().requestLayout();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (i18 == 1) {
            if ((charSequence != null ? charSequence.charAt(i16) : ' ') == '@') {
                int i19 = FinderCommentFooter.G1;
                FinderCommentFooter finderCommentFooter = this.f124663d;
                finderCommentFooter.getClass();
                if (((Number) a20.f118939a.D().p()).intValue() == 1) {
                    finderCommentFooter.isFrozen = true;
                    Intent intent = new Intent();
                    intent.putExtra("key_scene", 2);
                    intent.putExtra("key_remind_finder_half_screen_source", 2);
                    FinderItem finderItem = finderCommentFooter.feedObj;
                    intent.putExtra("key_finder_object_id", finderItem != null ? Long.valueOf(finderItem.getId()) : null);
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    Context context = finderCommentFooter.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    j0Var.Dg((MMActivity) context, intent, 501, true);
                }
            }
        }
    }
}
