package com.tencent.mm.plugin.finder.search;

import android.text.SpannableString;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t4 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f118429a;

    /* renamed from: b, reason: collision with root package name */
    public final FTSEditTextView f118430b;

    /* renamed from: c, reason: collision with root package name */
    public final int f118431c;

    /* renamed from: d, reason: collision with root package name */
    public final int f118432d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f118433e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f118434f;

    /* renamed from: g, reason: collision with root package name */
    public final v5 f118435g;

    /* renamed from: h, reason: collision with root package name */
    public final ListView f118436h;

    /* renamed from: i, reason: collision with root package name */
    public final q4 f118437i;

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118438j;

    /* renamed from: k, reason: collision with root package name */
    public String f118439k;

    /* renamed from: l, reason: collision with root package name */
    public String f118440l;

    /* renamed from: m, reason: collision with root package name */
    public zo.s0 f118441m;

    /* renamed from: n, reason: collision with root package name */
    public p4 f118442n;

    public t4(MMActivity activity, FTSEditTextView editText, int i16, int i17, boolean z16, boolean z17, di5.l onSuggestionClickListener) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(editText, "editText");
        kotlin.jvm.internal.o.g(onSuggestionClickListener, "onSuggestionClickListener");
        this.f118429a = activity;
        this.f118430b = editText;
        this.f118431c = i16;
        this.f118432d = i17;
        this.f118433e = z16;
        this.f118434f = z17;
        this.f118435g = new v5(activity, z16, z17);
        View viewFindViewById = activity.findViewById(R.id.f43376ns4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById;
        this.f118436h = listView;
        this.f118439k = "";
        this.f118440l = "";
        m4 m4Var = new m4(this);
        ArrayList arrayList = editText.F;
        if (!arrayList.contains(m4Var)) {
            arrayList.add(m4Var);
        }
        q4 q4Var = new q4(this);
        this.f118437i = q4Var;
        listView.setAdapter((ListAdapter) q4Var);
        listView.setOnItemClickListener(new n4(this, onSuggestionClickListener));
        listView.setOnTouchListener(new o4(this));
        if (z16 || z17) {
            listView.setBackgroundColor(activity.getResources().getColor(R.color.f35990rk));
        }
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "dismissSuggestion", null);
        ListView listView = this.f118436h;
        listView.animate().cancel();
        listView.animate().alpha(0.0f).setDuration(300L).setListener(new s4(this)).start();
        p4 p4Var = this.f118442n;
        if (p4Var != null) {
            p4Var.a(8);
        }
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "ignore searchSuggestionContent", null);
        this.f118440l = "";
        this.f118438j = null;
        zo.s0 s0Var = this.f118441m;
        if (s0Var != null) {
            s0Var.e();
        }
        q4 q4Var = this.f118437i;
        q4Var.f118388d = null;
        q4Var.notifyDataSetChanged();
        a();
    }

    public final void c(int i16, int i17) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("searchsessionid", ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d);
        jSONObject.put("searchscene", i16);
        jSONObject.put("keyword", this.f118439k);
        StringBuilder sb6 = new StringBuilder();
        List<SpannableString> list = this.f118437i.f118388d;
        if (list != null) {
            int i18 = 0;
            for (SpannableString spannableString : list) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(i18);
                sb7.append('#');
                sb7.append((Object) spannableString);
                sb7.append('/');
                sb6.append(sb7.toString());
                i18++;
            }
            if (sb6.length() > 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        jSONObject.put("expose_suggestword", string);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        String strR = wk5.i0.r(string2, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        MMActivity context = this.f118429a;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        fk2.f3.Ma(f3Var, i17, "suggestword_panel", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }
}
