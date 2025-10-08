package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ja extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public View f191563b;

    /* renamed from: c, reason: collision with root package name */
    public FrameLayout f191564c;

    /* renamed from: d, reason: collision with root package name */
    public yw0.n f191565d;

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public void create(View view) {
        super.create(view);
        this.checkBox = view != null ? (CheckBox) view.findViewById(R.id.bkf) : null;
        this.maskView = view != null ? view.findViewById(R.id.bpa) : null;
        this.f191563b = view != null ? view.findViewById(R.id.f40331bk4) : null;
        this.f191564c = view != null ? (FrameLayout) view.findViewById(R.id.r_5) : null;
        View view2 = this.f191563b;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFunctionGuideList$AppMsgFunctionGuideListHolder", "create", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFunctionGuideList$AppMsgFunctionGuideListHolder", "create", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.userTV;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.timeTV;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }
}
