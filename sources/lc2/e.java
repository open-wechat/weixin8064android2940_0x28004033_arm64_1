package lc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveMentionsUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import nz.r;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297450f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f297451g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f297452h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f297453i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public int c() {
        ViewGroup viewGroup = this.f297456d;
        View viewFindViewById = viewGroup.findViewById(R.id.t08);
        o.f(viewFindViewById, "findViewById(...)");
        this.f297451g = (TextView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R.id.t07);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f297452h = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.t09);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f297453i = (TextView) viewFindViewById3;
        if (!this.f297450f) {
            this.f297450f = true;
            z3 z3Var = z3.f97244a;
            String strB = b();
            ((mz.m) ((r) n0.c(r.class))).getClass();
            z3Var.a(strB, "", fx1.b.c(), "person_page_message", e());
        }
        Object context = viewGroup.getContext();
        y yVar = context instanceof y ? (y) context : null;
        if (yVar == null) {
            m2.s("LiveMentionsPersonalItem", "registerRedDot: lifecycleOwner is null", null);
            return 0;
        }
        xc2.e eVar = xc2.e.f422337a;
        eVar.k(yVar, "LiveMentionLeft", new c(this));
        eVar.k(yVar, "LiveMentionRight", new d(this));
        return 0;
    }

    @Override // lc2.g
    public void d() throws JSONException {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_message", e());
        xc2.e eVar = xc2.e.f422337a;
        xc2.b[] bVarArr = xc2.b.f422332d;
        String strValueOf = String.valueOf(14);
        xc2.a[] aVarArr = xc2.a.f422331d;
        eVar.n(strValueOf, "LiveMentionLeft", 3);
        eVar.n(String.valueOf(14), "LiveMentionRight", 3);
        xc2.e.d(eVar, "LiveMentionLeft", false, false, 6, null);
        xc2.e.d(eVar, "LiveMentionRight", false, false, 6, null);
        Intent intent = new Intent();
        ViewGroup viewGroup = this.f297456d;
        Intent intent2 = !(viewGroup.getContext() instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(viewGroup.getContext(), FinderLiveMentionsUI.class);
        Context context = viewGroup.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/personal/LiveMentionsPersonalItem", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/personal/LiveMentionsPersonalItem", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final String e() {
        int i16;
        xc2.e eVar = xc2.e.f422337a;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) eVar.g("LiveMentionLeft").getValue();
        kr2 kr2Var = aVar != null ? aVar.f99558b : null;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar2 = (com.tencent.mm.plugin.finder.extension.reddot.a) eVar.g("LiveMentionRight").getValue();
        kr2 kr2Var2 = aVar2 != null ? aVar2.f99558b : null;
        if (kr2Var == null || kr2Var.f403372d != 2 || (i16 = kr2Var.f403373e) <= 0) {
            i16 = kr2Var2 != null ? 1 : 0;
        }
        lf0.g gVar = new lf0.g();
        gVar.o("red_count", i16);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
