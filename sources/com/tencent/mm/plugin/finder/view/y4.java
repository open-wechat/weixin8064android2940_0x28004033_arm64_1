package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class y4 implements k55.o {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentEditText f125359a;

    public y4(FinderCommentEditText finderCommentEditText) {
        this.f125359a = finderCommentEditText;
    }

    @Override // k55.o
    public void a(Editable editable, CharSequence charSequence, int i16, int i17) {
        if (charSequence == null || editable == null) {
            return;
        }
        FinderCommentEditText finderCommentEditText = this.f125359a;
        if (finderCommentEditText.getPastedList().get(Long.valueOf(finderCommentEditText.getFeedId())) == null) {
            finderCommentEditText.getPastedList().put(Long.valueOf(finderCommentEditText.getFeedId()), new LinkedList<>());
        }
        LinkedList<String> linkedList = finderCommentEditText.getPastedList().get(Long.valueOf(finderCommentEditText.getFeedId()));
        if (linkedList != null) {
            linkedList.add(charSequence.toString());
        }
    }
}
