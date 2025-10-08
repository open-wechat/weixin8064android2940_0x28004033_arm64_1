package gx4;

import com.tencent.mm.ui.tools.TestTimeForChatting;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f256958d;

    public g(l lVar) {
        this.f256958d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f256958d;
        lVar.onSwipe(1.0f);
        TestTimeForChatting testTimeForChatting = lVar.f256974i;
        if (testTimeForChatting != null && lVar.f256971f != null) {
            testTimeForChatting.d();
        }
        lVar.f256972g.onEnterEnd();
        lVar.m();
    }
}
