package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class e7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o55.r f95237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f95238g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f95239h;

    public e7(int i16, q7 q7Var, String str, o55.r rVar, int i17, int i18, int i19) {
        this.f95235d = q7Var;
        this.f95236e = str;
        this.f95237f = rVar;
        this.f95238g = i18;
        this.f95239h = i19;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        q7 q7Var = this.f95235d;
        if (itemId != 1) {
            if (itemId == 2) {
                MMActivity mMActivity = q7Var.f95674a;
                String string = mMActivity.getString(R.string.f46340t2);
                MMActivity mMActivity2 = q7Var.f95674a;
                tw4.e1.A(mMActivity, string, "", mMActivity2.getString(R.string.f46338t0), mMActivity2.getString(R.string.baz), new d7(this.f95235d, this.f95236e, this.f95238g, this.f95239h, this.f95237f), null, R.color.f36314a31);
                return;
            }
            return;
        }
        n0 n0Var = FavChangeTagUI.f94757f;
        MMActivity mMActivity3 = q7Var.f95674a;
        String tag = this.f95236e;
        kotlin.jvm.internal.o.f(tag, "$tag");
        n0Var.a(mMActivity3, tag, new c7(q7Var, tag, this.f95238g, this.f95239h));
        ql3.f.INSTANCE.c(29434, 3);
        this.f95237f.a();
    }
}
