package com.tencent.mm.plugin.pwdgroup.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import sg3.d;
import tg3.a;
import tg3.b;

/* loaded from: classes13.dex */
public class MMCallBackScrollView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public int f145562d;

    /* renamed from: e, reason: collision with root package name */
    public int f145563e;

    /* renamed from: f, reason: collision with root package name */
    public b f145564f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f145565g;

    public MMCallBackScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f145563e = 0;
        this.f145565g = new a(this);
    }

    public final void a(int i16) {
        b bVar = this.f145564f;
        if (bVar == null || this.f145563e == i16) {
            return;
        }
        this.f145563e = i16;
        View view = ((d) bVar).f356022a.G;
        if (view != null) {
            if (i16 == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$13", "onScrollStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$13", "onScrollStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$13", "onScrollStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$13", "onScrollStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.f145562d = getScrollY();
        int action = motionEvent.getAction();
        if (action == 1) {
            q3 q3Var = this.f145565g;
            if (q3Var != null) {
                q3Var.sendMessageDelayed(q3Var.obtainMessage(), 5L);
            }
        } else if (action == 2) {
            a(1);
        }
        return zOnTouchEvent;
    }

    public void setMMOnScrollListener(b bVar) {
        this.f145564f = bVar;
    }

    public MMCallBackScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f145563e = 0;
        this.f145565g = new a(this);
    }
}
