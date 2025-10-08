package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.view.MenuItem;

/* loaded from: classes12.dex */
public class d implements y45.x3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f197073a;

    public d(e eVar) {
        this.f197073a = eVar;
    }

    @Override // y45.x3
    public boolean a(Activity activity, MenuItem menuItem) {
        this.f197073a.getClass();
        if (activity == null) {
            return false;
        }
        activity.onOptionsItemSelected(menuItem);
        return true;
    }
}
