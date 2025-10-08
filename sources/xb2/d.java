package xb2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b32.g1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import md2.j4;
import oe2.o1;
import oe2.p1;
import oe2.w;
import org.json.JSONObject;
import pp2.f5;
import pp2.la;
import wq4.rv1;
import x90.x;
import y62.kt;
import yc2.p0;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class d extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final wb2.a f422175h;

    /* renamed from: i, reason: collision with root package name */
    public final rv1 f422176i;

    /* renamed from: m, reason: collision with root package name */
    public View f422177m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(wb2.a plugin, rv1 finderLiveNoticeInfo) {
        super(((kt) plugin).f431135a.B3(), false, null, false, 12, null);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(finderLiveNoticeInfo, "finderLiveNoticeInfo");
        this.f422175h = plugin;
        this.f422176i = finderLiveNoticeInfo;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dtk;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.gz9);
        if (textView != null) {
            sj.a(textView);
        }
        TextView textView2 = (TextView) rootView.findViewById(R.id.t1c);
        if (textView2 != null) {
            sj.a(textView2);
        }
        this.f422177m = rootView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        w52.g gVar = this.f111735g;
        View viewFindViewById = gVar.f389042c.f198616d.findViewById(R.id.f6a);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = gVar.f389042c.f198616d.findViewById(R.id.ava);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view = this.f422177m;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.fdo);
        b32.g gVar2 = b32.h.f11556a;
        kt ktVar = (kt) this.f422175h;
        s1 s1VarB = gVar2.b(((v0) ktVar.b().a(v0.class)).f444185n);
        if (s1VarB != null) {
            p1 p1Var = p1.f319052a;
            fj0.d dVarA = p1Var.a();
            w wVar = new w(s1VarB.getAvatarUrl(), null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(o1.f319029h));
            View view2 = this.f422177m;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            TextView textView = (TextView) view2.findViewById(R.id.fed);
            if (textView != null) {
                x xVar = (x) n0.c(x.class);
                Context contextB3 = ktVar.f431135a.B3();
                String strG0 = s1VarB.G0();
                ((w90.e) xVar).getClass();
                textView.setText(a0.i(contextB3, strG0));
            }
            ((f5) n0.c(f5.class)).getClass();
            g1 g1Var = g1.f11555a;
            View view3 = this.f422177m;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            View viewFindViewById3 = view3.findViewById(R.id.fdn);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            la.a(g1Var, (ImageView) viewFindViewById3, s1VarB.field_authInfo, 0, 4, null);
        }
        View view4 = this.f422177m;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        TextView textView2 = (TextView) view4.findViewById(R.id.t1c);
        View view5 = this.f422177m;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        TextView textView3 = (TextView) view5.findViewById(R.id.t1d);
        View view6 = this.f422177m;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        TextView textView4 = (TextView) view6.findViewById(R.id.t1e);
        String strT = j4.t(j4.f304079a, this.f422176i, R.string.csf, false, false, true, 4, null);
        ArrayList arrayList3 = new ArrayList();
        rv1 rv1Var = this.f422176i;
        String string = rv1Var.getString(3);
        if (string != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                arrayList3.add(string);
            }
        }
        String string2 = rv1Var.getString(23);
        if (string2 != null) {
            if (!(string2.length() > 0)) {
                string2 = null;
            }
            if (string2 != null) {
                arrayList3.add(string2);
            }
        }
        arrayList3.add(strT);
        String str = (String) ph5.n0.Y(arrayList3, 0);
        if (str != null) {
            if (textView2 != null) {
                textView2.setText(str);
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        String str2 = (String) ph5.n0.Y(arrayList3, 1);
        if (str2 != null) {
            if (textView3 != null) {
                textView3.setText(str2);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        String str3 = (String) ph5.n0.Y(arrayList3, 2);
        if (str3 != null) {
            if (textView4 != null) {
                textView4.setText(str3);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        View view7 = this.f422177m;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById4 = view7.findViewById(R.id.rtj);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new a(this));
        }
        View view8 = this.f422177m;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById5 = view8.findViewById(R.id.ryw);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new c(this));
        }
        String string3 = rv1Var.getString(4);
        if (string3 == null) {
            string3 = "";
        }
        w(1, 1, string3);
        String string4 = rv1Var.getString(4);
        w(1, 2, string4 != null ? string4 : "");
        super.u();
    }

    public final void w(int i16, int i17, String str) {
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        q3 q3Var = q3.f434354g2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("type", i17);
        jSONObject.put("notice_id", str);
        p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
