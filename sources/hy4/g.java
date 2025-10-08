package hy4;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import com.tencent.mm.ui.tools.TestTimeForChatting;
import com.tencent.mm.ui.tools.rb;
import ix4.c0;
import ix4.k0;

/* loaded from: classes7.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f265722d;

    public g(i iVar) {
        this.f265722d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = null;
        m2.j("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "overtimeTask execute called", null);
        i iVar = this.f265722d;
        ((c0) ((k0) iVar.f265727c.f315255c.a(k0.class))).f274990f.f275057e = true;
        nx4.c cVar = iVar.f265727c;
        ((ChattingUIFragment) cVar.f315266n).O0(true);
        cVar.getClass();
        m2.j("MicroMsg.ChattingContext", "setIsEnterOverTimeCalled:true", null);
        cVar.f315272t = true;
        View view2 = ((ChattingUIFragment) cVar.f315266n).getView();
        if (view2 != null) {
            Object parent = view2.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        if (view instanceof TestTimeForChatting) {
            view.requestLayout();
            TestTimeForChatting testTimeForChatting = (TestTimeForChatting) view;
            if (testTimeForChatting.f197013e != null) {
                testTimeForChatting.post(new rb(testTimeForChatting));
            }
        }
        MMChattingListView mMChattingListView = ((ChattingUIFragment) cVar.f315266n).A;
        mMChattingListView.getClass();
        if (Looper.getMainLooper().isCurrentThread()) {
            mMChattingListView.f190305v1 = true;
        }
    }
}
