package com.tencent.mm.ui.chatting.component.biz;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.w3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f187094f;

    public c0(a aVar, boolean z16, String str) {
        this.f187094f = aVar;
        this.f187092d = z16;
        this.f187093e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f187092d;
        a aVar = this.f187094f;
        if (!z16) {
            View view = aVar.C;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/biz/BizComponent$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/component/biz/BizComponent$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                aVar.C = null;
                return;
            }
            return;
        }
        if (aVar.C == null) {
            w3.d(aVar.f186947d.f315264l, R.id.f43721u55);
            aVar.C = aVar.f186947d.c(R.id.s7o);
        }
        View view2 = aVar.C;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/biz/BizComponent$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/biz/BizComponent$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iB = is4.a.b(aVar.f186947d.g(), 60);
            ViewGroup viewGroupD = aVar.f186947d.o().d();
            if (viewGroupD.getTag(R.id.bgd) instanceof Integer) {
                int iIntValue = ((Integer) viewGroupD.getTag(R.id.bgd)).intValue();
                if (iB != iIntValue) {
                    int i16 = iB - iIntValue;
                    viewGroupD.setTag(R.id.bgd, Integer.valueOf(i16));
                    viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop() + i16, viewGroupD.getPaddingRight(), viewGroupD.getPaddingBottom());
                }
            } else {
                viewGroupD.setTag(R.id.bgd, Integer.valueOf(iB));
                viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop() + iB, viewGroupD.getPaddingRight(), viewGroupD.getPaddingBottom());
            }
            ((TextView) aVar.f186947d.c(R.id.f40110sg1)).setText(this.f187093e);
        }
    }
}
