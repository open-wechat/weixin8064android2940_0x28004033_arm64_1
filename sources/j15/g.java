package j15;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.halfscreen.HalfScreenTransparentActivity;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ HalfScreenTransparentActivity f276085d;

    public g(HalfScreenTransparentActivity halfScreenTransparentActivity) {
        this.f276085d = halfScreenTransparentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = HalfScreenTransparentActivity.f195642h;
        HalfScreenTransparentActivity halfScreenTransparentActivity = this.f276085d;
        halfScreenTransparentActivity.getClass();
        try {
            l15.a halfScreenParam = (l15.a) ((oh5.n) halfScreenTransparentActivity.f195644f).getValue();
            h hVar = new h(halfScreenTransparentActivity);
            kotlin.jvm.internal.o.g(halfScreenParam, "halfScreenParam");
            Class cls = halfScreenParam.f295156e;
            halfScreenParam.f295157f = hVar;
            MMHalfScreenDialogFragment mMHalfScreenDialogFragment = (MMHalfScreenDialogFragment) cls.getDeclaredConstructor(Context.class, l15.a.class).newInstance(halfScreenTransparentActivity, halfScreenParam);
            if (mMHalfScreenDialogFragment != null) {
                mMHalfScreenDialogFragment.show(halfScreenTransparentActivity.getSupportFragmentManager(), "halfScreenDialog");
            }
            halfScreenTransparentActivity.f195643e = mMHalfScreenDialogFragment;
        } catch (Exception e16) {
            m2.e("MMHalfScreen.TransparentActivity", "showHalfScreen: %s", e16.toString());
        }
    }
}
