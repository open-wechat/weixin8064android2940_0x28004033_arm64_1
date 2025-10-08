package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z2 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ h3 f189559a;

    public z2(h3 h3Var) {
        this.f189559a = h3Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        outline.setAlpha(0.35f);
        int iF = is4.a.f(this.f189559a.b(), R.dimen.bj);
        int i16 = -iF;
        outline.setRoundRect(i16, i16, view.getWidth() + iF, view.getHeight() + iF, is4.a.f(r0.b(), R.dimen.cn));
    }
}
