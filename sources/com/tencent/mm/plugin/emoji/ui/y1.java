package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Fade;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f93032d;

    /* renamed from: e */
    public final /* synthetic */ View f93033e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(EmojiEditorActivity emojiEditorActivity, View view) {
        super(0);
        this.f93032d = emojiEditorActivity;
        this.f93033e = view;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f93032d.f92380m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        Fade fade = new Fade(1);
        fade.f8065f = 100L;
        n5.g1.a(viewGroup, fade);
        View view = this.f93033e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupViews$2$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupViews$2$4", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
