package t32;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.la;
import wq4.hj0;

/* loaded from: classes7.dex */
public final class s1 extends yr2.g {

    /* renamed from: o, reason: collision with root package name */
    public final boolean f360512o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f360513p;

    /* renamed from: q, reason: collision with root package name */
    public final Intent f360514q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(String id6, String title, String desc, Bitmap bitmap, int i16, long j16, boolean z16, boolean z17, Intent intent) {
        super(id6, title, desc, bitmap, i16, j16);
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f360512o = z16;
        this.f360513p = z17;
        this.f360514q = intent;
    }

    @Override // yr2.c
    public int a() {
        return a3.a(R.color.f36263yz);
    }

    @Override // yr2.c
    public Drawable b() {
        return fv4.a.e(a3.f181964e, R.raw.icons_outlined_live, 0.0f);
    }

    @Override // yr2.c
    public String c() {
        String string = a3.f181960a.getString(R.string.dcl);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // yr2.c
    public boolean e() {
        return this.f360512o;
    }

    @Override // yr2.c
    public boolean f() {
        return this.f360513p;
    }

    @Override // yr2.c
    public void j() throws JSONException {
        long longExtra = this.f360514q.getLongExtra("KEY_OBJECT_ID", 0L);
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(longExtra));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedActionType", 38);
        jSONObject.put("feedActionSubType", 1);
        hj0Var.set(3, jSONObject.toString());
        ((w6) ((f5) bv4.n0.c(f5.class))).sg(null, 18054, hj0Var);
    }

    @Override // yr2.c
    public void n(c75.s0 holder, View view, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f("temp_34");
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f360514q);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/conv/FinderLiveMsgItem", "onItemClick", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/conv/FinderLiveMsgItem", "onItemClick", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // yr2.g
    public void r(c75.s0 holder, int i16, int i17, boolean z16, List list) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z17 = ((as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa()).f8934g;
        Context context = holder.f20431e;
        if (z17) {
            TextView textView = (TextView) holder.n(R.id.odf);
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.f35981rb));
            }
            TextView textView2 = (TextView) holder.n(R.id.po8);
            if (textView2 != null) {
                textView2.setTextColor(context.getResources().getColor(R.color.r_));
            }
        } else {
            TextView textView3 = (TextView) holder.n(R.id.odf);
            if (textView3 != null) {
                textView3.setTextColor(context.getResources().getColor(R.color.f35979r9));
            }
            TextView textView4 = (TextView) holder.n(R.id.po8);
            if (textView4 != null) {
                textView4.setTextColor(context.getResources().getColor(R.color.f35977r7));
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.a_4);
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.a86);
        TextView textView5 = (TextView) holder.itemView.findViewById(R.id.odf);
        TextView textView6 = (TextView) holder.itemView.findViewById(R.id.po8);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = textView5.getContext();
        float textSize = textView5.getTextSize();
        ((w90.e) xVar).getClass();
        textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, this.f438952h, textSize));
        textView6.setText(this.f438953i);
        textView6.requestLayout();
        Bitmap bitmap = this.f438954m;
        if (bitmap != null) {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmap);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            imageView.setVisibility(8);
        }
        int i18 = this.f438955n;
        if (i18 != 1 && i18 != 2) {
            imageView2.setVisibility(8);
            return;
        }
        FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
        finderAuthInfo.setAuthIconType(i18);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        kotlin.jvm.internal.o.d(imageView2);
        la.a(g1Var, imageView2, finderAuthInfo, 0, 4, null);
    }
}
