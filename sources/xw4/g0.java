package xw4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public View f428056a;

    /* renamed from: b, reason: collision with root package name */
    public View f428057b;

    /* renamed from: c, reason: collision with root package name */
    public View f428058c;

    public g0(a0 a0Var) {
    }

    public final void a(boolean z16, boolean z17, boolean z18) {
        View view = this.f428056a;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f428057b;
        int i17 = z17 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f428058c;
        int i18 = z18 ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "updateViewStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
