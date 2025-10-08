package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes.dex */
public final class xf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSettingInteractiveInfoUI f122252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IconPreference f122253f;

    public xf(Bitmap bitmap, FinderSettingInteractiveInfoUI finderSettingInteractiveInfoUI, IconPreference iconPreference) {
        this.f122251d = bitmap;
        this.f122252e = finderSettingInteractiveInfoUI;
        this.f122253f = iconPreference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f122251d;
        if (bitmap != null) {
            FinderSettingInteractiveInfoUI finderSettingInteractiveInfoUI = this.f122252e;
            int dimension = (int) finderSettingInteractiveInfoUI.getContext().getResources().getDimension(R.dimen.f36518cz);
            IconPreference iconPreference = this.f122253f;
            if (iconPreference == null) {
                return;
            }
            String string = finderSettingInteractiveInfoUI.getContext().getString(R.string.cuo);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            AppCompatActivity context = finderSettingInteractiveInfoUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            iconPreference.S(j42.q0.j(string, context, '#', new BitmapDrawable(bitmap), R.color.a0c, dimension));
        }
    }
}
