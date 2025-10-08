package com.tencent.mm.ui.chatting;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class t7 {

    /* renamed from: a */
    public final ChatFooterCustom f190197a;

    /* renamed from: b */
    public LinearLayout f190198b;

    /* renamed from: c */
    public FrameLayout f190199c;

    /* renamed from: d */
    public final View.OnClickListener f190200d = new s7(this);

    public t7(ChatFooterCustom chatFooterCustom) {
        this.f190197a = chatFooterCustom;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ChattingSportFooterHandler", "initFooter", null);
        ChatFooterCustom chatFooterCustom = this.f190197a;
        View viewFindViewById = chatFooterCustom.findViewById(R.id.blq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = chatFooterCustom.findViewById(R.id.blk);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout = (LinearLayout) chatFooterCustom.findViewById(R.id.bll);
        this.f190198b = linearLayout;
        linearLayout.setWeightSum(1.0f);
        FrameLayout frameLayout = (FrameLayout) this.f190198b.getChildAt(0);
        this.f190199c = frameLayout;
        frameLayout.setVisibility(0);
        this.f190199c.setOnClickListener(this.f190200d);
        ((TextView) this.f190199c.findViewById(R.id.bln)).setText(R.string.c5_);
        View viewFindViewById3 = this.f190199c.findViewById(R.id.blm);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        for (int i16 = 1; i16 < 6; i16++) {
            View childAt = this.f190198b.getChildAt(i16);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(childAt, arrayList4.toArray(), "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(childAt, "com/tencent/mm/ui/chatting/ChattingSportFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
