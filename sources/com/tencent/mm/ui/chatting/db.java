package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public final class db implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ eb f188467d;

    public db(eb ebVar) {
        this.f188467d = ebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eb ebVar = this.f188467d;
        if (ebVar.f188507d) {
            ebVar.b();
        }
    }
}
