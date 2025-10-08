package oc2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.ui.sj;
import kotlin.jvm.internal.o;
import md2.n4;

/* loaded from: classes.dex */
public final class c extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final kc f317835h;

    /* renamed from: i */
    public View f317836i;

    /* renamed from: m */
    public TextView f317837m;

    /* renamed from: n */
    public TextView f317838n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, kc kcVar) {
        super(context, context.getResources().getConfiguration().orientation == 2, n4.f304134d, false, 8, null);
        o.g(context, "context");
        this.f317835h = kcVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dlf;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.oqh);
        o.f(viewFindViewById, "findViewById(...)");
        this.f317837m = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b0n);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f317836i = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.qxe);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f317838n = (TextView) viewFindViewById3;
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
        TextView textView = this.f317837m;
        if (textView == null) {
            o.o("tvTitle");
            throw null;
        }
        sj.a(textView);
        View view = this.f317836i;
        if (view == null) {
            o.o("btnIKnow");
            throw null;
        }
        view.setOnClickListener(new a(this));
        TextView textView2 = this.f317838n;
        if (textView2 != null) {
            textView2.setOnClickListener(new b(this));
        } else {
            o.o("tvGoSettings");
            throw null;
        }
    }
}
