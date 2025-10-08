package com.tencent.mm.plugin.multitalk.model;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes12.dex */
public class l2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f141235a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f141236b;

    public void a(Activity activity) {
        if (this.f141236b) {
            return;
        }
        this.f141236b = true;
        u7.n(activity, activity.getResources().getText(R.string.kak).toString());
    }
}
