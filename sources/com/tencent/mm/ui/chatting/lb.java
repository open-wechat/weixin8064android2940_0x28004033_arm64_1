package com.tencent.mm.ui.chatting;

import android.webkit.ValueCallback;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class lb implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ mb f189713a;

    public lb(mb mbVar) {
        this.f189713a = mbVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            return;
        }
        mb mbVar = this.f189713a;
        if (num != null && -17 == num.intValue()) {
            tw4.u7.g(mbVar.getContext(), mbVar.getContext().getString(R.string.cf6));
        } else {
            tw4.u7.g(mbVar.getContext(), mbVar.getContext().getString(R.string.ibr));
        }
        if (mbVar.f189759f == 3) {
            com.tencent.mm.plugin.multitalk.model.e3.sa().h();
        }
    }
}
