package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f189952d;

    public l(m mVar) {
        this.f189952d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f189952d;
        s sVar = mVar.f189956d.f189964f;
        if (sVar.f189997f != null) {
            sVar.f189998g.notifyDataSetChanged();
            n nVar = mVar.f189956d;
            s sVar2 = nVar.f189964f;
            sVar2.f189997f.v3(nVar.f189962d, sVar2.f190000i.isEmpty());
        }
    }
}
