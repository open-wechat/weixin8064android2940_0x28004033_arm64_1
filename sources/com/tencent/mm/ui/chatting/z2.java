package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final ChatFooterCustom f193338a;

    /* renamed from: b, reason: collision with root package name */
    public final String f193339b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f193340c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f193341d;

    public z2(ChatFooterCustom chatFooterCustom, String str) {
        this.f193339b = null;
        this.f193338a = chatFooterCustom;
        this.f193339b = str;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ChattingSportFooterHandler", "initFooter", null);
        ChatFooterCustom chatFooterCustom = this.f193338a;
        View viewFindViewById = chatFooterCustom.findViewById(R.id.blq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = chatFooterCustom.findViewById(R.id.blk);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout = (LinearLayout) chatFooterCustom.findViewById(R.id.bll);
        this.f193340c = linearLayout;
        linearLayout.setWeightSum(1.0f);
        FrameLayout frameLayout = (FrameLayout) this.f193340c.getChildAt(0);
        this.f193341d = frameLayout;
        frameLayout.setVisibility(0);
        this.f193341d.setOnClickListener(new y2(this));
        FrameLayout frameLayout2 = this.f193341d;
        frameLayout2.setBackgroundColor(frameLayout2.getContext().getResources().getColor(R.color.BW_95));
        zn1.a aVar = (zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class));
        String str = this.f193339b;
        if (aVar.d(str)) {
            ((TextView) this.f193341d.findViewById(R.id.bln)).setText(R.string.jja);
        } else if (nt0.s1.D(str)) {
            ((TextView) this.f193341d.findViewById(R.id.bln)).setText(R.string.hqh);
        } else {
            ((TextView) this.f193341d.findViewById(R.id.bln)).setText(R.string.bq8);
        }
        ((TextView) this.f193341d.findViewById(R.id.bln)).setTextColor(this.f193341d.getContext().getResources().getColor(R.color.FG_1));
        ((TextView) this.f193341d.findViewById(R.id.bln)).setTextSize(0, this.f193341d.getContext().getResources().getDimension(R.dimen.f36736j4));
        Context context = this.f193341d.getContext();
        WeImageView weImageView = (WeImageView) this.f193341d.findViewById(R.id.blm);
        if (weImageView != null) {
            weImageView.setVisibility(0);
            weImageView.setImageDrawable(gk.e(context, R.raw.icons_outlined_error, context.getResources().getColor(R.color.FG_1)));
            weImageView.setIconColor(context.getResources().getColor(R.color.FG_1));
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.f36511cs);
            layoutParams.width = (int) context.getResources().getDimension(R.dimen.f36511cs);
            weImageView.setLayoutParams(layoutParams);
        }
        for (int i16 = 1; i16 < 6; i16++) {
            View childAt = this.f193340c.getChildAt(i16);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(childAt, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(childAt, "com/tencent/mm/ui/chatting/ChattingChatroomDismissFooterHandler", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
