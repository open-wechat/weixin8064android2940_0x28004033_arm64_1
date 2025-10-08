package com.tencent.mm.ui.tools;

/* loaded from: classes7.dex */
public class rb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TestTimeForChatting f197394d;

    public rb(TestTimeForChatting testTimeForChatting) {
        this.f197394d = testTimeForChatting;
    }

    @Override // java.lang.Runnable
    public void run() {
        sb sbVar = this.f197394d.f197013e;
        if (sbVar != null) {
            sbVar.a();
        }
    }
}
