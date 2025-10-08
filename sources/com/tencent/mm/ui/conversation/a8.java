package com.tencent.mm.ui.conversation;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;

/* loaded from: classes.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b8 f194537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(b8 b8Var) {
        super(1);
        this.f194537d = b8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = ((NoMeasuredTextView) it.findViewById(R.id.kbq)).getText().toString();
        Object parent = it.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        if (kotlin.jvm.internal.o.b(((View) parent).getTag(R.id.apj), Boolean.TRUE)) {
            string = string + '\uff0c' + this.f194537d.getContext().getResources().getString(R.string.an8);
        }
        return string + '\uff0c' + ((NoMeasuredTextView) it.findViewById(R.id.otg)).getText().toString() + '\uff0c' + ((NoMeasuredTextView) it.findViewById(R.id.ht5)).getText().toString();
    }
}
