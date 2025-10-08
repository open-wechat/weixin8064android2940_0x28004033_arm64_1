package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class vb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f195261d;

    public vb(wb wbVar) {
        this.f195261d = wbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wb wbVar = this.f195261d;
        wbVar.f195279f.f195302d.f194503f.remove(wbVar.f195277d);
        wbVar.f195279f.f195302d.f194504g.notifyDataSetChanged();
    }
}
