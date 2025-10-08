package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class bp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cp f151432d;

    public bp(cp cpVar) {
        this.f151432d = cpVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        cp cpVar = this.f151432d;
        fp fpVar = cpVar.f151463e;
        if (fpVar != null) {
            int size = cpVar.f151470o.f151362v.size();
            int i16 = cpVar.f151466h;
            lo loVar = (lo) fpVar;
            loVar.getClass();
            ep.f151542a += size;
            String str = UnfamiliarContactDetailUI.C;
            UnfamiliarContactDetailUI unfamiliarContactDetailUI = loVar.f151792a;
            unfamiliarContactDetailUI.M6(false);
            unfamiliarContactDetailUI.f151352i.setText(unfamiliarContactDetailUI.getString(R.string.k2o) + "(" + unfamiliarContactDetailUI.f151361u.size() + ")");
            wo woVar = unfamiliarContactDetailUI.f151358r;
            if (woVar != null) {
                woVar.notifyDataSetChanged();
            }
            if (i16 < size) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UnfamiliarContactUI", "[onDelSuccess] realDeleteCount:%s count:%s", Integer.valueOf(i16), Integer.valueOf(size));
                tw4.e1.r(unfamiliarContactDetailUI.getContext(), unfamiliarContactDetailUI.getString(R.string.k2l, Integer.valueOf(size - i16)), "");
            }
            cpVar.f151470o.f151362v.clear();
        }
    }
}
