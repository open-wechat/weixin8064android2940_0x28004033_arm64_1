package oc2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.ui.sj;
import kotlin.jvm.internal.o;
import md2.n4;

/* loaded from: classes.dex */
public final class f extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final LiveRoomController f317841h;

    /* renamed from: i */
    public View f317842i;

    /* renamed from: m */
    public TextView f317843m;

    /* renamed from: n */
    public TextView f317844n;

    /* renamed from: o */
    public String f317845o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, LiveRoomController liveRoomController) {
        super(context, false, n4.f304134d, false, 8, null);
        o.g(context, "context");
        this.f317841h = liveRoomController;
        this.f317845o = "";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dns;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.r9_);
        o.f(viewFindViewById, "findViewById(...)");
        this.f317843m = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.r5_);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f317842i = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.r5e);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f317844n = (TextView) viewFindViewById3;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
        a();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        a();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        TextView textView = this.f317843m;
        if (textView == null) {
            o.o("tvTitle");
            throw null;
        }
        sj.a(textView);
        TextView textView2 = this.f317843m;
        if (textView2 == null) {
            o.o("tvTitle");
            throw null;
        }
        textView2.setText(this.f317845o);
        View view = this.f317842i;
        if (view == null) {
            o.o("btnGoToWrite");
            throw null;
        }
        view.setOnClickListener(new d(this));
        TextView textView3 = this.f317844n;
        if (textView3 != null) {
            textView3.setOnClickListener(new e(this));
        } else {
            o.o("btnStartLive");
            throw null;
        }
    }
}
