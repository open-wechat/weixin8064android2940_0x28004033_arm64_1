package tl2;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import fk2.g0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFinderFragment f365440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(MMFinderFragment mMFinderFragment) {
        super(0);
        this.f365440d = mMFinderFragment;
    }

    @Override // di5.a
    public Object invoke() {
        MMFinderFragment mMFinderFragment = this.f365440d;
        View view = mMFinderFragment.getView();
        FragmentActivity activity = mMFinderFragment.getActivity();
        if (view != null && activity != null) {
            g0.f230330a.g(view, activity);
        }
        return f0.f319900a;
    }
}
