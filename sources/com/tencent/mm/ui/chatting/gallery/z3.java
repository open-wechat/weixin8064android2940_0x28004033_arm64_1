package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class z3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189560a;

    public z3(ImageGalleryUI imageGalleryUI) {
        this.f189560a = imageGalleryUI;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        if (view == null || outline == null) {
            return;
        }
        outline.setAlpha(0.35f);
        int iF = is4.a.f(this.f189560a.getContext(), R.dimen.f36459bj);
        int i16 = -iF;
        outline.setRoundRect(i16, i16, view.getWidth() + iF, view.getHeight() + iF, is4.a.f(r0.getContext(), R.dimen.f36506cn));
    }
}
