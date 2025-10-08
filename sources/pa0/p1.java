package pa0;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fragment f326049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f326050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(Fragment fragment, Context context) {
        super(0);
        this.f326049d = fragment;
        this.f326050e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f326049d;
        boolean z16 = fragment instanceof MMFragment;
        Context context = this.f326050e;
        if (z16) {
            MMFragment mMFragment = (MMFragment) fragment;
            mMFragment.getContentView();
            com.tencent.mm.ui.widget.snackbar.j.b(context.getResources().getString(R.string.jyw), context.getResources().getString(R.string.f46571zl), mMFragment.getContext(), new n1(context), null);
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getResources().getString(R.string.jyw), activity.getResources().getString(R.string.f46571zl), activity, new o1(context), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingAddToPlayListFeatureService", "showSuccessTips invalid context", null);
        }
        return oh5.f0.f319900a;
    }
}
