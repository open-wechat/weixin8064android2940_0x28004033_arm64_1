package com.unionpay;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public final class u implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204697a;

    public u(UPPayWapActivity uPPayWapActivity) {
        this.f204697a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) {
        boolean z16 = Boolean.parseBoolean(str);
        View view = this.f204697a.f204662m;
        if (view != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/unionpay/UPPayWapActivity", "a", "(Lcom/unionpay/UPPayWapActivity;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/unionpay/UPPayWapActivity", "a", "(Lcom/unionpay/UPPayWapActivity;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (b0Var != null) {
            ((y) b0Var).a(UPPayWapActivity.E6("0", oa.b.SUCCESS, null));
        }
    }
}
