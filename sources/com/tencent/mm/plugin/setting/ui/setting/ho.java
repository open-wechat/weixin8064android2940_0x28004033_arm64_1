package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes7.dex */
public class ho implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ io f151649d;

    public ho(io ioVar) {
        this.f151649d = ioVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        io ioVar = this.f151649d;
        ioVar.f151679f.f151358r.notifyDataSetChanged();
        ioVar.f151679f.M6(false);
    }
}
