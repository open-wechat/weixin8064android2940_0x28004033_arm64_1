package dq4;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes4.dex */
public class a0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f215551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HelperHeaderPreference f215552e;

    public a0(HelperHeaderPreference helperHeaderPreference, View view) {
        this.f215552e = helperHeaderPreference;
        this.f215551d = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws Resources.NotFoundException {
        View view = this.f215551d;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        HelperHeaderPreference helperHeaderPreference = this.f215552e;
        int iB = is4.a.b(helperHeaderPreference.f186180d, 60);
        int iH = nk.h(helperHeaderPreference.f186180d);
        int iA = nk.a(helperHeaderPreference.f186180d);
        m2.j("MicroMsg.HelperHeaderPreference", "actionBarHeight=%s ,statusBarHeight=%s , rootTop:%s", Integer.valueOf(iA), Integer.valueOf(iH), Integer.valueOf(i16));
        if (iH > 0 && iA > 0) {
            iB = iA + is4.a.f(helperHeaderPreference.f186180d, R.dimen.f36506cn);
        }
        if (i16 == 0) {
            iB += iH;
        }
        if (iB == view.getPaddingTop()) {
            return true;
        }
        view.setPadding(view.getPaddingLeft(), iB, view.getPaddingRight(), view.getPaddingBottom());
        return false;
    }
}
