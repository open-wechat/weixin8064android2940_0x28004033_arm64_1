package com.tencent.mm.plugin.finder.member.preview;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.o40;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import s65.q3;
import tw4.u7;

/* loaded from: classes2.dex */
public final class i0 extends j1 {

    /* renamed from: v, reason: collision with root package name */
    public final int f114311v;

    /* renamed from: w, reason: collision with root package name */
    public View f114312w;

    /* renamed from: x, reason: collision with root package name */
    public final jd0 f114313x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(MMActivity context, int i16, int i17, boolean z16, int i18, String authorFinderUsername) {
        super(context, i16, i17, z16, 0, false, 48, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f114311v = i18;
        this.f114313x = new o40(i17, null, false, authorFinderUsername, 6, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        MMActivity mMActivity = this.f101159d;
        int i17 = this.f114311v;
        if (i17 == 0) {
            u7.m(mMActivity, getResources().getString(R.string.emv));
            return;
        }
        if (i17 == 1) {
            u7.m(mMActivity, getResources().getString(R.string.emu));
        } else if (i17 == 6) {
            u7.m(mMActivity, getResources().getString(R.string.lrb));
        } else {
            if (i17 != 7) {
                return;
            }
            u7.m(mMActivity, getResources().getString(R.string.emv));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean P() {
        return true;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.f114313x;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View view = this.f114312w;
        return view == null ? this.f101159d.findViewById(R.id.f40819dg3) : view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public m2 s() {
        if (this.f114311v == 6) {
            return new a(this.f101159d, this.f101169q, (int) a3.f181960a.getResources().getDimension(R.dimen.f36506cn), false, 8, null);
        }
        ((xc0) this.f114313x).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f114311v == 6 ? new FinderLinearLayoutManager(context) : this.f114313x.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
