package com.tencent.mm.ui.tools;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public int f197092a;

    /* renamed from: b, reason: collision with root package name */
    public final y45.w3 f197093b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f197094c = false;

    /* renamed from: d, reason: collision with root package name */
    public final tw4.g4 f197095d;

    /* renamed from: e, reason: collision with root package name */
    public int f197096e;

    /* renamed from: f, reason: collision with root package name */
    public final int f197097f;

    public e(Activity activity, y45.w3 w3Var) {
        this.f197095d = new tw4.g4(activity);
        this.f197093b = w3Var;
        int iB = eo.a.b(activity, (int) activity.getResources().getDimension(activity.getResources().getConfiguration().orientation == 2 ? R.dimen.f36437ax : R.dimen.f36438ay));
        this.f197092a = iB;
        this.f197096e = iB * 3;
        this.f197097f = (int) activity.getResources().getDimension(R.dimen.f36936op);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarMenuViewHelper", "mDefaultNormalActionbarHeight: %s, needTitleCenterMode: %s.", Integer.valueOf(this.f197092a), Boolean.valueOf(w3Var.f429955a));
    }
}
