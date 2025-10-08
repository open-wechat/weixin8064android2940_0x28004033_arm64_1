package com.tencent.mm.plugin.topstory.ui.home;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f165059d;

    public m1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f165059d = topStorySettingVisibilityDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f165059d.finish();
    }
}
