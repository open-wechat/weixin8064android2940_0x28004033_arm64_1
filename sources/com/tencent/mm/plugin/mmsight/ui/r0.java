package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Point;
import android.widget.TextView;

/* loaded from: classes8.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f140612d;

    /* renamed from: e */
    public final /* synthetic */ MMSightRecordViewTestUI f140613e;

    public r0(MMSightRecordViewTestUI mMSightRecordViewTestUI, TextView textView) {
        this.f140613e = mMSightRecordViewTestUI;
        this.f140612d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f140612d;
        textView.setText("");
        MMSightRecordViewTestUI mMSightRecordViewTestUI = this.f140613e;
        textView.append(String.format("picture size: %s, ratio: %s\n", mMSightRecordViewTestUI.f140411e.getPictureSize(), Float.valueOf(Math.min(mMSightRecordViewTestUI.f140411e.getPictureSize().x, mMSightRecordViewTestUI.f140411e.getPictureSize().y) / Math.max(mMSightRecordViewTestUI.f140411e.getPictureSize().x, mMSightRecordViewTestUI.f140411e.getPictureSize().y))));
        textView.append(String.format("video size: %s, ratio: %s\n", mMSightRecordViewTestUI.f140411e.getVideoSize(), Float.valueOf(Math.min(mMSightRecordViewTestUI.f140411e.getVideoSize().x, mMSightRecordViewTestUI.f140411e.getVideoSize().y) / Math.max(mMSightRecordViewTestUI.f140411e.getVideoSize().x, mMSightRecordViewTestUI.f140411e.getVideoSize().y))));
        textView.append(String.format("preview size limit: %s\n", Integer.valueOf(mMSightRecordViewTestUI.f140412f)));
        textView.append(String.format("display ratio: %s\n", Float.valueOf(mMSightRecordViewTestUI.f140413g)));
        textView.append(String.format("view size: %s, ratio: %s\n", new Point(mMSightRecordViewTestUI.f140411e.getWidth(), mMSightRecordViewTestUI.f140411e.getHeight()), Float.valueOf(mMSightRecordViewTestUI.f140411e.getWidth() / mMSightRecordViewTestUI.f140411e.getHeight())));
    }
}
