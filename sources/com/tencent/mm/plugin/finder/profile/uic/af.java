package com.tencent.mm.plugin.finder.profile.uic;

import android.text.TextPaint;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class af extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ bf f116600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(bf bfVar) {
        super(0);
        this.f116600d = bfVar;
    }

    @Override // di5.a
    public Object invoke() {
        TextPaint textPaint = new TextPaint();
        bf bfVar = this.f116600d;
        textPaint.setTextSize(bfVar.getActivity().getResources().getDimension(R.dimen.b3) * is4.a.q(bfVar.getContext()));
        return textPaint;
    }
}
