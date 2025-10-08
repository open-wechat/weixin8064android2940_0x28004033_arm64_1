package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class yc extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f193328a;

    public yc(TextPreviewUI textPreviewUI) {
        this.f193328a = textPreviewUI;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        if (view == null || outline == null) {
            return;
        }
        outline.setAlpha(0.35f);
        int iF = is4.a.f(this.f193328a.getContext(), R.dimen.f36459bj);
        int i16 = -iF;
        outline.setRoundRect(i16, i16, view.getWidth() + iF, view.getHeight() + iF, is4.a.f(r0.getContext(), R.dimen.f36506cn));
    }
}
