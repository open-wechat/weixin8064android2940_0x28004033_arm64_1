package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z9 implements mq.b {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.h0 f128475a;

    /* renamed from: b */
    public final /* synthetic */ FinderEmojiView f128476b;

    /* renamed from: c */
    public final /* synthetic */ ca f128477c;

    /* renamed from: d */
    public final /* synthetic */ TextView f128478d;

    /* renamed from: e */
    public final /* synthetic */ View f128479e;

    /* renamed from: f */
    public final /* synthetic */ View f128480f;

    /* renamed from: g */
    public final /* synthetic */ View f128481g;

    /* renamed from: h */
    public final /* synthetic */ NeatTextView f128482h;

    /* renamed from: i */
    public final /* synthetic */ TextView f128483i;

    public z9(kotlin.jvm.internal.h0 h0Var, FinderEmojiView finderEmojiView, ca caVar, TextView textView, View view, View view2, View view3, NeatTextView neatTextView, TextView textView2) {
        this.f128475a = h0Var;
        this.f128476b = finderEmojiView;
        this.f128477c = caVar;
        this.f128478d = textView;
        this.f128479e = view;
        this.f128480f = view2;
        this.f128481g = view3;
        this.f128482h = neatTextView;
        this.f128483i = textView2;
    }

    @Override // mq.b
    public void a(int i16) {
        IEmojiInfo iEmojiInfo = (IEmojiInfo) this.f128475a.f292782d;
        boolean z16 = iEmojiInfo != null && iEmojiInfo.H0();
        ca caVar = this.f128477c;
        FinderEmojiView finderEmojiView = this.f128476b;
        if (!z16 && i16 != 1) {
            if (i16 == 0 || i16 != -1) {
                return;
            }
            ah0.v.V(new y9(finderEmojiView, caVar));
            return;
        }
        finderEmojiView.setAlpha(1.0f);
        StringBuilder sb6 = new StringBuilder("showEmojiView emojiView height=");
        sb6.append(finderEmojiView.getHeight());
        sb6.append(" posY=");
        sb6.append(finderEmojiView.getY());
        sb6.append(" location=");
        int[] iArr = new int[2];
        finderEmojiView.getLocationInWindow(iArr);
        ArrayList arrayList = new ArrayList(2);
        for (int i17 = 0; i17 < 2; i17++) {
            arrayList.add(Integer.valueOf(iArr[i17]));
        }
        sb6.append(arrayList);
        sb6.append(';');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", sb6.toString(), null);
        TextView prefix = this.f128478d;
        kotlin.jvm.internal.o.f(prefix, "$prefix");
        View contentContainer = this.f128479e;
        kotlin.jvm.internal.o.f(contentContainer, "$contentContainer");
        View postfixRightLikeIcon = this.f128480f;
        kotlin.jvm.internal.o.f(postfixRightLikeIcon, "$postfixRightLikeIcon");
        View postfixContainer = this.f128481g;
        kotlin.jvm.internal.o.f(postfixContainer, "$postfixContainer");
        NeatTextView commentText = this.f128482h;
        kotlin.jvm.internal.o.f(commentText, "$commentText");
        TextView commentPostfix = this.f128483i;
        kotlin.jvm.internal.o.f(commentPostfix, "$commentPostfix");
        caVar.getClass();
        contentContainer.post(new aa(contentContainer, prefix, commentPostfix, caVar, postfixRightLikeIcon, postfixContainer, commentText));
    }
}
