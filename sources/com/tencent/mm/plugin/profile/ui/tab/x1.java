package com.tencent.mm.plugin.profile.ui.tab;

import android.text.TextPaint;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v2 f145471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(v2 v2Var) {
        super(0);
        this.f145471d = v2Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextPaint textPaint = new TextPaint();
        v2 v2Var = this.f145471d;
        textPaint.setTextSize(v2Var.f145397e.getResources().getDimension(R.dimen.b3) * is4.a.q(v2Var.f145397e));
        return textPaint;
    }
}
