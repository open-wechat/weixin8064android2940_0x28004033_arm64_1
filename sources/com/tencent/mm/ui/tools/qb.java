package com.tencent.mm.ui.tools;

/* loaded from: classes7.dex */
public class qb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TestTimeForChatting f197380d;

    public qb(TestTimeForChatting testTimeForChatting) {
        this.f197380d = testTimeForChatting;
    }

    @Override // java.lang.Runnable
    public void run() {
        sb sbVar = this.f197380d.f197013e;
        if (sbVar != null) {
            sbVar.a();
        }
    }
}
