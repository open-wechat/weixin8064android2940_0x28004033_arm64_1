package com.tencent.mm.plugin.music.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMainUI f142041d;

    public z(MusicMainUI musicMainUI) {
        this.f142041d = musicMainUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/MusicMainUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MusicMainUI.f141884J;
        MusicMainUI musicMainUI = this.f142041d;
        Future future = musicMainUI.E;
        if (future != null) {
            future.cancel(false);
        }
        musicMainUI.E = null;
        if (musicMainUI.f141885e.isChecked()) {
            iv0.m.f();
            musicMainUI.f141885e.setChecked(true);
        } else {
            musicMainUI.f141897t = true;
            if (ca3.t.g().a().g()) {
                ca3.t.g().a().resume();
            } else {
                ca3.t.g().n(null);
            }
            musicMainUI.f141885e.setChecked(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/music/ui/MusicMainUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
