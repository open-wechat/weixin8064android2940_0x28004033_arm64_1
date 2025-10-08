package ng3;

import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import oh5.f0;
import wq4.gc3;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileFollowMoreView f311162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f311163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gc3 f311164f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f311165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BizProfileFollowMoreView bizProfileFollowMoreView, boolean z16, gc3 gc3Var, Integer num) {
        super(0);
        this.f311162d = bizProfileFollowMoreView;
        this.f311163e = z16;
        this.f311164f = gc3Var;
        this.f311165g = num;
    }

    @Override // di5.a
    public Object invoke() {
        BizProfileFollowMoreView bizProfileFollowMoreView = this.f311162d;
        MMProcessBar mMProcessBar = bizProfileFollowMoreView.f145425h;
        if (mMProcessBar == null) {
            kotlin.jvm.internal.o.o("loading");
            throw null;
        }
        mMProcessBar.setVisibility(8);
        TextView textView = bizProfileFollowMoreView.f145422e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("othersLikeTv");
            throw null;
        }
        boolean z16 = this.f311163e;
        textView.setVisibility(z16 ? 0 : 8);
        TextView textView2 = bizProfileFollowMoreView.f145423f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("moreTv");
            throw null;
        }
        textView2.setVisibility(z16 ? 0 : 8);
        WxRecyclerView wxRecyclerView = bizProfileFollowMoreView.f145421d;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        wxRecyclerView.setVisibility(z16 ? 0 : 8);
        TextView textView3 = bizProfileFollowMoreView.f145426i;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("noDataTips");
            throw null;
        }
        textView3.setVisibility(z16 ? 8 : 0);
        gc3 gc3Var = this.f311164f;
        bizProfileFollowMoreView.setMoreUrl(gc3Var != null ? gc3Var.f399789e : null);
        bizProfileFollowMoreView.setFocusBtnWidth(this.f311165g);
        WxRecyclerAdapter wxRecyclerAdapter = bizProfileFollowMoreView.f145427m;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }
}
