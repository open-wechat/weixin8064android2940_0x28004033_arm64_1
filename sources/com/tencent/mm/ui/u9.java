package com.tencent.mm.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class u9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f197707d;

    public u9(MMActivity mMActivity) {
        this.f197707d = mMActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMActivity mMActivity = this.f197707d;
        Intent intent = mMActivity.getIntent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/ui/MMActivity$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/ui/MMActivity$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
