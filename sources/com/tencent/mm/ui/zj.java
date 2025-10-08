package com.tencent.mm.ui;

import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zj implements View.OnApplyWindowInsetsListener {

    /* renamed from: d */
    public final /* synthetic */ bk f199319d;

    public zj(bk bkVar) {
        this.f199319d = bkVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        LinkedList linkedList;
        synchronized (this.f199319d.f186390e) {
            ck ckVar = this.f199319d.f186390e;
            new WindowInsets(windowInsets);
            ckVar.getClass();
        }
        synchronized (this.f199319d.f186390e.f193365a) {
            linkedList = new LinkedList(this.f199319d.f186390e.f193365a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((View.OnApplyWindowInsetsListener) it.next()).onApplyWindowInsets(view, windowInsets);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
