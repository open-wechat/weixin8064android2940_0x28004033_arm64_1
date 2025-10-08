package com.tencent.mm.ui.chatting;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c3 {

    /* renamed from: a, reason: collision with root package name */
    public final ChatFooterCustom f186874a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f186875b;

    /* renamed from: c, reason: collision with root package name */
    public FrameLayout f186876c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f186877d = new b3(this);

    public c3(ChatFooterCustom chatFooterCustom) {
        this.f186874a = chatFooterCustom;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingDownloaderFooterHandler", "initFooter", null);
        ChatFooterCustom chatFooterCustom = this.f186874a;
        chatFooterCustom.setVisibility(8);
        View viewFindViewById = chatFooterCustom.findViewById(R.id.blq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = chatFooterCustom.findViewById(R.id.blk);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout = (LinearLayout) chatFooterCustom.findViewById(R.id.bll);
        this.f186875b = linearLayout;
        linearLayout.setWeightSum(1.0f);
        FrameLayout frameLayout = (FrameLayout) this.f186875b.getChildAt(0);
        this.f186876c = frameLayout;
        frameLayout.setVisibility(0);
        this.f186876c.setOnClickListener(this.f186877d);
        ((TextView) this.f186876c.findViewById(R.id.bln)).setText(R.string.bsk);
        View viewFindViewById3 = this.f186876c.findViewById(R.id.blm);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        for (int i16 = 1; i16 < 6; i16++) {
            View childAt = this.f186875b.getChildAt(i16);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(childAt, arrayList4.toArray(), "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(childAt, "com/tencent/mm/ui/chatting/ChattingDownloaderFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
