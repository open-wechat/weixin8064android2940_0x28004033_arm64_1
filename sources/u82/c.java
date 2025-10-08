package u82;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class c extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f371443h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f371444i;

    /* renamed from: m, reason: collision with root package name */
    public WeButton f371445m;

    /* renamed from: n, reason: collision with root package name */
    public WeButton f371446n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f371447o;

    /* renamed from: p, reason: collision with root package name */
    public int f371448p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, tb2.e buContext, di5.a closeClick) {
        super(context, false, null, false, 14, null);
        o.g(context, "context");
        o.g(buContext, "buContext");
        o.g(closeClick, "closeClick");
        this.f371443h = buContext;
        this.f371444i = closeClick;
    }

    public static final void w(c cVar, int i16) {
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", i16);
        jSONObject.put("type", 2);
        jSONObject.put("status", cVar.f371448p);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434366n2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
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
        this.f371445m = (WeButton) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f40426bz2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f371446n = (WeButton) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.chx);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f371447o = (TextView) viewFindViewById3;
        WeButton weButton = this.f371445m;
        if (weButton == null) {
            o.o("stopCloseBtn");
            throw null;
        }
        weButton.setOnClickListener(new a(this));
        WeButton weButton2 = this.f371446n;
        if (weButton2 == null) {
            o.o("closeBtn");
            throw null;
        }
        weButton2.setOnClickListener(new b(this));
        WeButton weButton3 = this.f371446n;
        if (weButton3 == null) {
            o.o("closeBtn");
            throw null;
        }
        Context context = this.f111732d;
        weButton3.setText(context.getResources().getString(R.string.f47706mo4));
        WeButton weButton4 = this.f371445m;
        if (weButton4 == null) {
            o.o("stopCloseBtn");
            throw null;
        }
        weButton4.setText(context.getResources().getString(R.string.eqf));
        View viewFindViewById4 = rootView.findViewById(R.id.f43864sa3);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseLinkTipsPanel", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseLinkTipsPanel", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f371447o;
        if (textView != null) {
            sj.a(textView);
        } else {
            o.o("contentText");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        x(1);
        x(2);
    }

    public final void x(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", this.f371448p);
        jSONObject.put("type", 1);
        jSONObject.put("element", i16);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434366n2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
