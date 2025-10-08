package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class bh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f106106d;

    /* renamed from: e */
    public final /* synthetic */ eh f106107e;

    public bh(ViewGroup viewGroup, eh ehVar) {
        this.f106106d = viewGroup;
        this.f106107e = ehVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("updateBgDecoration by running delay task. ");
        ViewGroup viewGroup = this.f106106d;
        sb6.append(viewGroup.getContext());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", sb6.toString(), null);
        Context context = viewGroup.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if ((mMActivity == null || mMActivity.isDestroyed()) ? false : true) {
            Context context2 = viewGroup.getContext();
            MMActivity mMActivity2 = context2 instanceof MMActivity ? (MMActivity) context2 : null;
            if ((mMActivity2 == null || mMActivity2.isFinishing()) ? false : true) {
                eh ehVar = this.f106107e;
                if (((zd2.v0) ehVar.P0(zd2.v0.class)).Q4()) {
                    return;
                }
                eh.s1(ehVar, ((vo2.d) ehVar.P0(vo2.d.class)).f385276g);
            }
        }
    }
}
