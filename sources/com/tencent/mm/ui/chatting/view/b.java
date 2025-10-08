package com.tencent.mm.ui.chatting.view;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f190324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f190325e;

    public b(c cVar, int[] iArr) {
        this.f190325e = cVar;
        this.f190324d = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[2];
        c cVar = this.f190325e;
        ChattingAvatarImageView chattingAvatarImageView = cVar.f190329d;
        int i16 = ChattingAvatarImageView.f190272p;
        View contentView = chattingAvatarImageView.f144093i.getContentView();
        contentView.getLocationOnScreen(iArr);
        View viewFindViewById = contentView.findViewById(R.id.o_p);
        View viewFindViewById2 = contentView.findViewById(R.id.qqi);
        boolean z16 = cVar.f190329d.f190274n;
        int[] iArr2 = this.f190324d;
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.leftMargin = ((iArr2[0] + (cVar.f190329d.getWidth() / 2)) - iArr[0]) - (viewFindViewById.getWidth() / 2);
            viewFindViewById.setLayoutParams(layoutParams);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.measure(0, 0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewFindViewById2.getLayoutParams();
        layoutParams2.leftMargin = ((iArr2[0] + (cVar.f190329d.getWidth() / 2)) - iArr[0]) - (viewFindViewById2.getMeasuredWidth() / 2);
        viewFindViewById2.setLayoutParams(layoutParams2);
    }
}
