package com.tencent.mm.xwebutil;

import android.view.View;
import android.webkit.ValueCallback;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f201453d;

    public f(ValueCallback valueCallback) {
        this.f201453d = valueCallback;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/xwebutil/FileReaderLogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f201453d.onReceiveValue("fileReaderMenuClicked");
        ie0.a.h(this, "com/tencent/mm/xwebutil/FileReaderLogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
