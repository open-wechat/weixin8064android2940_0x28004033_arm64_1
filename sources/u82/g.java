package u82;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class g extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f371452h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f371453i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f371454m;

    /* renamed from: n, reason: collision with root package name */
    public View f371455n;

    /* renamed from: o, reason: collision with root package name */
    public View f371456o;

    /* renamed from: p, reason: collision with root package name */
    public View f371457p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f371458q;

    /* renamed from: r, reason: collision with root package name */
    public int f371459r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, tb2.e buContext, di5.a closeClick, di5.a windowClose) {
        super(context, false, null, false, 14, null);
        o.g(context, "context");
        o.g(buContext, "buContext");
        o.g(closeClick, "closeClick");
        o.g(windowClose, "windowClose");
        this.f371452h = buContext;
        this.f371453i = closeClick;
        this.f371454m = windowClose;
    }

    public static final void w(g gVar, int i16) {
        gVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", i16);
        jSONObject.put("type", 2);
        jSONObject.put("status", gVar.f371459r);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434364m2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dqb;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.s7e);
        o.f(viewFindViewById, "findViewById(...)");
        this.f371455n = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f40426bz2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f371456o = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.f43864sa3);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f371457p = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.chx);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f371458q = (TextView) viewFindViewById4;
        View view = this.f371455n;
        if (view == null) {
            o.o("stopCloseBtn");
            throw null;
        }
        view.setOnClickListener(new d(this));
        View view2 = this.f371456o;
        if (view2 == null) {
            o.o("closeBtn");
            throw null;
        }
        view2.setOnClickListener(new e(this));
        View view3 = this.f371457p;
        if (view3 == null) {
            o.o("windowCloseBtn");
            throw null;
        }
        view3.setOnClickListener(new f(this));
        TextView textView = this.f371458q;
        if (textView != null) {
            sj.a(textView);
        } else {
            o.o("contentText");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws JSONException {
        super.u();
        this.f371459r = 0;
        tb2.e eVar = this.f371452h;
        boolean zF3 = ((ae2.g) eVar.a(ae2.g.class)).F3();
        Context context = this.f111732d;
        if (zF3) {
            this.f371459r = 1;
            TextView textView = this.f371458q;
            if (textView == null) {
                o.o("contentText");
                throw null;
            }
            textView.setText(context.getResources().getString(R.string.mjp));
        } else if (((ae2.g) eVar.a(ae2.g.class)).f2622w > 0) {
            this.f371459r = 2;
            TextView textView2 = this.f371458q;
            if (textView2 == null) {
                o.o("contentText");
                throw null;
            }
            textView2.setText(context.getResources().getString(R.string.mj9, Integer.valueOf(((ae2.g) eVar.a(ae2.g.class)).f2622w)));
        } else {
            a();
        }
        x(1);
        x(2);
        x(3);
    }

    public final void x(int i16) throws JSONException {
        if (this.f371459r > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", this.f371459r);
            jSONObject.put("type", 1);
            jSONObject.put("element", i16);
            m mVarC = n0.c(p0.class);
            o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.f434364m2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }
}
