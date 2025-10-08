package com.tencent.mm.plugin.topstory.ui.webview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import tw4.t4;

/* loaded from: classes3.dex */
public class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f165269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f165270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f165271f;

    public r(l lVar, Context context, String str) {
        this.f165271f = lVar;
        this.f165269d = context;
        this.f165270e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem == null) {
            return;
        }
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl shareImage ItemId click:%s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        String str = this.f165270e;
        Context context = this.f165269d;
        l lVar = this.f165271f;
        if (itemId == 1) {
            lVar.getClass();
            WeakReference weakReference = new WeakReference(context);
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, new t(lVar, weakReference));
            return;
        }
        if (menuItem.getItemId() == 0) {
            lVar.getClass();
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            WeakReference weakReference2 = new WeakReference(context);
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, new w(lVar, weakReference2));
        }
    }
}
