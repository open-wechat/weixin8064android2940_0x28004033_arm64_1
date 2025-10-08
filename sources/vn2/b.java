package vn2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.view.crit.LiveCritBuffAnimView;

/* loaded from: classes3.dex */
public final class b extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ LiveCritBuffAnimView f385017a;

    public b(LiveCritBuffAnimView liveCritBuffAnimView) {
        this.f385017a = liveCritBuffAnimView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            return;
        }
        LinearLayout linearLayout = this.f385017a.f123956d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }
}
