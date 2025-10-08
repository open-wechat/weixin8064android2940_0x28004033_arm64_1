package com.tencent.mm.plugin.profile.ui.tab;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;

/* loaded from: classes7.dex */
public class h0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f145231d;

    public h0(v vVar) {
        this.f145231d = vVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws Resources.NotFoundException {
        int[] iArr = new int[2];
        v vVar = this.f145231d;
        View view = vVar.f145372h;
        view.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        MMActivity mMActivity = vVar.f145371g;
        int iF = is4.a.f(mMActivity, R.dimen.a8h);
        int iH = nk.h(mMActivity);
        int iA = nk.a(mMActivity);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "actionBarHeight=%s ,statusBarHeight=%s , rootTop:%s", Integer.valueOf(iA), Integer.valueOf(iH), Integer.valueOf(i16));
        if (iA > 0) {
            iF = iA;
        }
        if (i16 == 0) {
            iF += iH;
        }
        if (vVar.g()) {
            iF = 0;
        }
        if (iF == view.getPaddingTop()) {
            return true;
        }
        view.setPadding(view.getPaddingLeft(), iF, view.getPaddingRight(), view.getPaddingBottom());
        return false;
    }
}
