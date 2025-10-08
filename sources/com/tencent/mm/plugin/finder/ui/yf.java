package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes.dex */
public final class yf implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSettingInteractiveInfoUI f122286a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IconPreference f122287b;

    public yf(FinderSettingInteractiveInfoUI finderSettingInteractiveInfoUI, IconPreference iconPreference) {
        this.f122286a = finderSettingInteractiveInfoUI;
        this.f122287b = iconPreference;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new xf((Bitmap) obj, this.f122286a, this.f122287b));
    }
}
