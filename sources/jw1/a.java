package jw1;

import android.view.MotionEvent;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes9.dex */
public final class a implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (str == null || !i0.w(str, "com/tencent/mm/ui/chatting/ChattingListEventListener$ChattingListTouchListener", false) || !o.b(str2, "onTouch") || !o.b(str3, "(Landroid/view/View;Landroid/view/MotionEvent;)Z") || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj2 = objArr[1];
        if (obj2 instanceof MotionEvent) {
            o.e(obj2, "null cannot be cast to non-null type android.view.MotionEvent");
            if ((((MotionEvent) obj2).getAction() & 255) == 0) {
                ex1.a.f224468k = false;
                ((ArrayList) ex1.a.f224467j).clear();
                ex1.a.f("temp_6");
            }
        }
    }
}
