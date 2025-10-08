package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.app.Dialog;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes13.dex */
public class mb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f95607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f95608f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f95609g;

    public mb(Dialog dialog, Activity activity, String str, List list) {
        this.f95606d = dialog;
        this.f95607e = activity;
        this.f95608f = str;
        this.f95609g = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95606d.dismiss();
        Activity activity = this.f95607e;
        com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.c9u), null, activity, null, null);
        ob.f(activity, this.f95608f, this.f95609g, true);
    }
}
