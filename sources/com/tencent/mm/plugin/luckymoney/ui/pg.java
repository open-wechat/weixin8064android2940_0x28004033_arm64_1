package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class pg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rg f138684d;

    public pg(rg rgVar) {
        this.f138684d = rgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        rg rgVar = this.f138684d;
        tw4.u7.i(rgVar.f138760f.f138808a.getContext(), rgVar.f138760f.f138808a.getContext().getResources().getString(R.string.goc), R.raw.voice_to_short);
    }
}
