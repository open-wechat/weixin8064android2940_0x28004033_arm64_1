package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f111097d;

    public z4(i5 i5Var) {
        this.f111097d = i5Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        i5 i5Var = this.f111097d;
        i5.N3(i5Var);
        TextView textView = (TextView) i5Var.F3(R.id.f42028te3);
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        return oh5.f0.f319900a;
    }
}
