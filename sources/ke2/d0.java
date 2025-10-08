package ke2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import g4.w1;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlinx.coroutines.x0;
import md2.k4;
import od2.d7;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.rl;
import wq4.tp1;
import wq4.y36;
import yc2.i4;
import yc2.q3;

/* loaded from: classes9.dex */
public final class d0 extends LinearLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f288843r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f288844d;

    /* renamed from: e, reason: collision with root package name */
    public k72.r0 f288845e;

    /* renamed from: f, reason: collision with root package name */
    public d7 f288846f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f288847g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f288848h;

    /* renamed from: i, reason: collision with root package name */
    public bv f288849i;

    /* renamed from: m, reason: collision with root package name */
    public final ScrollView f288850m;

    /* renamed from: n, reason: collision with root package name */
    public final LinearLayout f288851n;

    /* renamed from: o, reason: collision with root package name */
    public y36 f288852o;

    /* renamed from: p, reason: collision with root package name */
    public final Set f288853p;

    /* renamed from: q, reason: collision with root package name */
    public final rl f288854q;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(Context context, AttributeSet attributeSet, int i16, rl tabData, int i17, int i18, kotlin.jvm.internal.i iVar) {
        attributeSet = (i18 & 2) != 0 ? null : attributeSet;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tabData, "tabData");
        super(context, attributeSet, i16);
        this.f288844d = i17;
        this.f288853p = new LinkedHashSet();
        LayoutInflater.from(context).inflate(R.layout.dsr, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.s7j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ScrollView scrollView = (ScrollView) viewFindViewById;
        this.f288850m = scrollView;
        View viewFindViewById2 = scrollView.findViewById(R.id.rvs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f288851n = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f43276s71);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f288848h = (RecyclerView) viewFindViewById3;
        this.f288854q = tabData;
    }

    public final void a(int i16, int i17, String tabName, Integer num, String str) throws JSONException {
        kotlin.jvm.internal.o.g(tabName, "tabName");
        if (k4.f304092a.B1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.R1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("element", 2);
            jSONObject.put("tab_id", i17);
            jSONObject.put("tab_name", tabName);
            if (num != null) {
                jSONObject.put("tab_sub_id", num.intValue());
            }
            if (str != null) {
                jSONObject.put("tab_sub_name", str);
            }
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434358i2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16);
        jSONObject2.put("element", 2);
        jSONObject2.put("tab_id", i17);
        jSONObject2.put("tab_name", tabName);
        if (num != null) {
            jSONObject2.put("tab_sub_id", num.intValue());
        }
        if (str != null) {
            jSONObject2.put("tab_sub_name", str);
        }
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void b(int i16, tp1 tp1Var, x0 x0Var) throws JSONException {
        w1 w1Var = new w1(this.f288851n);
        int i17 = 0;
        while (true) {
            if (!w1Var.hasNext()) {
                rl rlVar = this.f288854q;
                LinkedList sub_board_type_info_list = rlVar.f409147f;
                kotlin.jvm.internal.o.f(sub_board_type_info_list, "sub_board_type_info_list");
                this.f288852o = (y36) ph5.n0.Y(sub_board_type_info_list, i16);
                StringBuilder sb6 = new StringBuilder("select sub tab ");
                y36 y36Var = this.f288852o;
                sb6.append(y36Var != null ? y36Var.f414878e : null);
                m2.j("FinderLiveRequestSongTabView", sb6.toString(), null);
                y36 y36Var2 = this.f288852o;
                if (y36Var2 != null) {
                    int i18 = rlVar.f409145d;
                    String board_name = rlVar.f409146e;
                    kotlin.jvm.internal.o.f(board_name, "board_name");
                    a(2, i18, board_name, Integer.valueOf(y36Var2.f414877d), y36Var2.f414878e);
                }
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new c0(tp1Var, this, null), 3, null);
                    return;
                }
                return;
            }
            Object next = w1Var.next();
            int i19 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            View viewFindViewById = ((View) next).findViewById(R.id.s9r);
            TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            if (textView != null) {
                if (i16 == i17) {
                    sj.a(textView);
                    textView.setTextColor(getContext().getColor(R.color.f35552f5));
                } else {
                    sj.c(textView);
                    textView.setTextColor(getContext().getColor(R.color.f35361a84));
                }
            }
            i17 = i19;
        }
    }

    public final Set<String> getExposedSet() {
        return this.f288853p;
    }

    public final RecyclerView getSongRv() {
        return this.f288848h;
    }
}
