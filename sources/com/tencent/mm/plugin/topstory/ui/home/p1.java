package com.tencent.mm.plugin.topstory.ui.home;

import android.content.DialogInterface;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class p1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f165087d;

    public p1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f165087d = topStorySettingVisibilityDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        Iterator it = ((HashSet) this.f165087d.f164932t).iterator();
        while (it.hasNext()) {
            rg0.j1.n().f345592b.d((k94.i) it.next());
        }
    }
}
