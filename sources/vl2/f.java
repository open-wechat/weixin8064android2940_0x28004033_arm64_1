package vl2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import y32.p0;

/* loaded from: classes2.dex */
public final class f extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f384296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f384296d = h.a(new e(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b9v;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        StringBuilder sb6 = new StringBuilder("onCreateAfter ");
        Fragment fragment = getFragment();
        o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
        sb6.append(((FinderHomeTabFragment) fragment).f121578n);
        sb6.append("  tabType:");
        Fragment fragment2 = getFragment();
        o.e(fragment2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
        sb6.append(((FinderHomeTabFragment) fragment2).f121580p);
        m2.j(d05.o.TAG, sb6.toString(), null);
        TextView textView = ((p0) ((n) this.f384296d).getValue()).f429281b;
        StringBuilder sb7 = new StringBuilder("titleId is :");
        Fragment fragment3 = getFragment();
        o.e(fragment3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
        sb7.append(((FinderHomeTabFragment) fragment3).f121578n);
        textView.setText(sb7.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f384296d = h.a(new e(this));
    }
}
