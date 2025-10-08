package wz4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingEmojiMvvmView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingEmojiMvvmView f418581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ju0.f f418582e;

    public g(ChattingEmojiMvvmView chattingEmojiMvvmView, ju0.f fVar) {
        this.f418581d = chattingEmojiMvvmView;
        this.f418582e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingEmojiMvvmView$onUpdateViewModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pz4.l lVar = pz4.l.f331996a;
        Context context = this.f418581d.getContext();
        ju0.f fVar = this.f418582e;
        lVar.f(context, fVar.p(), fVar.getAppId(), fVar.getAppName());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingEmojiMvvmView$onUpdateViewModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
