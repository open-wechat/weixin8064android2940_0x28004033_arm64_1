package com.tencent.mm.ui.conversation;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class k5 implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f194899a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f194900b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b4 f194901c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f194903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o5 f194904f;

    public k5(int i16, ViewGroup.LayoutParams layoutParams, b4 b4Var, int i17, float f16, o5 o5Var) {
        this.f194899a = i16;
        this.f194900b = layoutParams;
        this.f194901c = b4Var;
        this.f194902d = i17;
        this.f194903e = f16;
        this.f194904f = o5Var;
    }

    @Override // gw4.a
    public final void a(float f16) {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        int i16 = this.f194899a;
        ViewGroup.LayoutParams layoutParams = this.f194900b;
        layoutParams.height = (int) (i16 + ((0 - i16) * f16));
        b4 b4Var = this.f194901c;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f - f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$2", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$2", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b4Var.f194571s.setLayoutParams(layoutParams);
        b4Var.f194569q = layoutParams.height;
        b4Var.f194571s.requestLayout();
        int i17 = this.f194902d;
        float f17 = i17 + (f16 * (this.f194903e - i17));
        ConversationListView conversationListView = this.f194904f.f195043f;
        if (conversationListView != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) conversationListView.T.getLayoutParams();
            boolean z16 = f17 < 0.0f;
            int i18 = layoutParams2.height;
            View viewFindViewById = conversationListView.getRootView().findViewById(R.id.huj);
            if (viewFindViewById != null) {
                viewFindViewById.getHeight();
            }
            int dimension = (int) conversationListView.getResources().getDimension(R.dimen.f36707i9);
            int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
            if (height <= 0) {
                height = conversationListView.f194388w;
            }
            if (z16) {
                layoutParams2.height = height;
            } else {
                float f18 = height;
                if (f17 < f18) {
                    f17 = f18;
                }
                layoutParams2.height = (int) f17;
            }
            if (i18 != layoutParams2.height) {
                conversationListView.p();
                if ((!z16 || Math.abs(f17) <= height + dimension) && !conversationListView.p() && (rVar = conversationListView.f194377m) != null) {
                    ((com.tencent.mm.plugin.taskbar.ui.z) rVar).d(true);
                }
                conversationListView.T.requestLayout();
            }
        }
    }
}
