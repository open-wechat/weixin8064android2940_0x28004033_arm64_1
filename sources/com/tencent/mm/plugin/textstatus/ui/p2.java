package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class p2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f164234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f164235f;

    public p2(StatusAlbumUI statusAlbumUI, Activity activity, String str) {
        this.f164233d = statusAlbumUI;
        this.f164234e = activity;
        this.f164235f = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Resources resources;
        Resources resources2;
        if (menuItem.getItemId() == R.id.jgi) {
            Activity activity = this.f164234e;
            String string = (activity == null || (resources2 = activity.getResources()) == null) ? null : resources2.getString(R.string.jv5);
            Activity activity2 = this.f164234e;
            this.f164233d.f163531m = tw4.e1.P(activity, string, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(R.string.jv5), false, false, null);
            rg0.j1.d().g(new t54.a(this.f164235f, 2));
            f64.o.g(f64.o.f226133a, this.f164234e, 43L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
    }
}
