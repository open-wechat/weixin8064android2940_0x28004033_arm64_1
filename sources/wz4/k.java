package wz4;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingVideoMvvmView;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingVideoMvvmView f418594d;

    public k(ChattingVideoMvvmView chattingVideoMvvmView) {
        this.f418594d = chattingVideoMvvmView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.ChattingVideoMvvmView", "invoke reset mask wh", null);
        ChattingVideoMvvmView chattingVideoMvvmView = this.f418594d;
        ImageView imageViewC = chattingVideoMvvmView.getHolder().c();
        ViewGroup.LayoutParams layoutParams = chattingVideoMvvmView.getHolder().c().getLayoutParams();
        layoutParams.width = chattingVideoMvvmView.getHolder().b().getWidth();
        layoutParams.height = chattingVideoMvvmView.getHolder().b().getHeight();
        imageViewC.setLayoutParams(layoutParams);
    }
}
