package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f188787a;

    public a3(h3 h3Var) {
        this.f188787a = h3Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        outline.setAlpha(0.35f);
        int iF = is4.a.f(this.f188787a.b(), R.dimen.f36459bj);
        int i16 = -iF;
        outline.setRoundRect(i16, i16, view.getWidth() + iF, view.getHeight() + iF, is4.a.f(r0.b(), R.dimen.f36506cn));
    }
}
