package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes7.dex */
public class ro implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ so f151989d;

    public ro(so soVar) {
        this.f151989d = soVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f151989d.f152020d.f151358r.notifyDataSetChanged();
    }
}
