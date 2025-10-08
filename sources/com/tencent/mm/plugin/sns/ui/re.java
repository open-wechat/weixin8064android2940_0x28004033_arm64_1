package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class re extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f160457a;

    public re(SnsBrowseUI snsBrowseUI) {
        this.f160457a = snsBrowseUI;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$2");
        if (view == null || outline == null) {
            SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$2");
            return;
        }
        outline.setAlpha(0.35f);
        int iF = is4.a.f(this.f160457a.getContext(), R.dimen.f36459bj);
        int i16 = -iF;
        outline.setRoundRect(i16, i16, view.getWidth() + iF, view.getHeight() + iF, is4.a.f(r2.getContext(), R.dimen.f36506cn));
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$2");
    }
}
