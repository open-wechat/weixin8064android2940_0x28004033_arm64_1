package pi2;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.text.style.TypefaceSpan;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.ui.OrderConvert$onCreateViewHolder$1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import mi2.m;
import mi2.n;
import oh5.d;
import ph5.c1;
import pi2.j0;
import pi2.k0;
import wq4.p05;
import wq4.q05;

/* loaded from: classes7.dex */
public final class y extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f327521e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f327522f = oh5.h.a(p.f327498d);

    public static final void n(s0 s0Var, mi2.a aVar, int i16, TextView textView, String str, String str2, String str3) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        textView.setOnClickListener(new s(i16, s0Var, aVar, str2, str, str3));
    }

    @Override // c75.r
    public int e() {
        return R.layout.awk;
    }

    /* JADX WARN: Removed duplicated region for block: B:321:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01dd  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r40, c75.c r41, int r42, int r43, boolean r44, java.util.List r45) {
        /*
            Method dump skipped, instructions count: 3186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pi2.y.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.klh);
        wxRecyclerView.setLayoutManager(new OrderConvert$onCreateViewHolder$1(recyclerView.getContext()));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.order.ui.OrderConvert$onCreateViewHolder$2
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == n.class.hashCode()) {
                    return new k0();
                }
                if (type == m.class.hashCode()) {
                    return new j0();
                }
                o.d(null);
                throw new d();
            }
        }, new ArrayList(), false);
        wxRecyclerAdapter.f20418q = true;
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        wxRecyclerView.N(new x());
        wxRecyclerView.setNestedScrollingEnabled(false);
        TextView textView = (TextView) holder.n(R.id.l57);
        kotlin.jvm.internal.o.d(textView);
        j42.n.b(textView, false);
    }

    public final CharSequence o(q05 q05Var) {
        StringBuilder sb6 = new StringBuilder();
        LinkedList list = q05Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getPrice_wording_list(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append(((p05) it.next()).getString(1));
        }
        SpannableString spannableString = new SpannableString(sb6.toString());
        LinkedList<p05> list2 = q05Var.getList(0);
        kotlin.jvm.internal.o.f(list2, "getPrice_wording_list(...)");
        int length = 0;
        for (p05 p05Var : list2) {
            if (p05Var.getInteger(0) == 2) {
                try {
                    Typeface typefaceCreateFromAsset = Typeface.createFromAsset(a3.f181960a.getAssets(), "fonts/WeChatSansStd-Medium.ttf");
                    if (Build.VERSION.SDK_INT >= 28) {
                        TypefaceSpan typefaceSpan = new TypefaceSpan(typefaceCreateFromAsset);
                        String string = p05Var.getString(1);
                        spannableString.setSpan(typefaceSpan, length, (string != null ? string.length() : 0) + length, 17);
                    }
                } catch (Exception e16) {
                    m2.n("Finder.OrderConvert", e16, "set typeface span failed", new Object[0]);
                }
                RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.2142857f);
                String string2 = p05Var.getString(1);
                spannableString.setSpan(relativeSizeSpan, length, (string2 != null ? string2.length() : 0) + length, 17);
            }
            String string3 = p05Var.getString(1);
            length += string3 != null ? string3.length() : 0;
        }
        return spannableString;
    }

    public final void p(Context context, String str, String str2) {
        HashSet hashSet = this.f327521e;
        if (hashSet.contains(str2)) {
            return;
        }
        hashSet.add(str2);
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((ni2.a) zVar.a((AppCompatActivity) context).a(ni2.a.class)).B3("element_expose", c1.j(new oh5.l("element_name", str), new oh5.l("page_name", "order_list_page"), new oh5.l("order_id", str2)));
        m2.j("Finder.OrderConvert", "report expose element name = " + str + ", orderId = " + str2, null);
    }
}
