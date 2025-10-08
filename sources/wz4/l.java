package wz4;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingVideoMvvmView;

/* loaded from: classes7.dex */
public final class l implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingVideoMvvmView f418595d;

    public l(ChattingVideoMvvmView chattingVideoMvvmView) {
        this.f418595d = chattingVideoMvvmView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        ChattingVideoMvvmView chattingVideoMvvmView = this.f418595d;
        if (chattingVideoMvvmView.getHolder().c().getWidth() == chattingVideoMvvmView.getHolder().b().getWidth() && chattingVideoMvvmView.getHolder().c().getHeight() == chattingVideoMvvmView.getHolder().b().getHeight()) {
            return;
        }
        chattingVideoMvvmView.post(new k(chattingVideoMvvmView));
    }
}
