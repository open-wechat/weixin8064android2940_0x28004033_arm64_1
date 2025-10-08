package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h7 f111317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(h7 h7Var) {
        super(0);
        this.f111317d = h7Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        h7 h7Var = this.f111317d;
        EditText editText = h7Var.K;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            WeImageView weImageView = h7Var.L;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
        } else {
            kotlinx.coroutines.q2 q2Var = h7Var.V;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            h7Var.V = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new a7(h7Var, string, null), 3, null);
            WeImageView weImageView2 = h7Var.L;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
            TextView textView = h7Var.T;
            if (textView == null) {
                kotlin.jvm.internal.o.o("tvCancel");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget$initContentView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget$initContentView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
