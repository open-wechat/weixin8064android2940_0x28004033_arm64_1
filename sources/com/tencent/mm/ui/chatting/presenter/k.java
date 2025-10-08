package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f189941d;

    public k(m mVar) {
        this.f189941d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f189941d;
        n nVar = mVar.f189956d;
        ox4.f fVar = nVar.f189964f.f189997f;
        if (fVar != null) {
            fVar.v3(nVar.f189962d, false);
            mVar.f189956d.f189964f.f189998g.notifyDataSetChanged();
        }
    }
}
