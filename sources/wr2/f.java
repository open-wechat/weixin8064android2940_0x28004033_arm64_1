package wr2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import iw1.f0;
import java.util.List;
import lq1.v;
import oh5.l;
import ph5.c1;
import x90.x;
import yr2.o;

/* loaded from: classes7.dex */
public final class f extends b {
    @Override // wr2.b
    public int n() {
        return R.layout.bb_;
    }

    @Override // wr2.b
    public void o(s0 holder, yr2.c cVar, int i16, int i17, boolean z16, List list) {
        o item = (o) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean z17 = l1.I.a().f8934g;
        Context context = holder.f20431e;
        if (z17) {
            TextView textView = (TextView) holder.n(R.id.odf);
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.f35981rb));
            }
            TextView textView2 = (TextView) holder.n(R.id.gcj);
            if (textView2 != null) {
                textView2.setTextColor(context.getResources().getColor(R.color.r_));
            }
        } else {
            TextView textView3 = (TextView) holder.n(R.id.odf);
            if (textView3 != null) {
                textView3.setTextColor(context.getResources().getColor(R.color.f35979r9));
            }
            TextView textView4 = (TextView) holder.n(R.id.gcj);
            if (textView4 != null) {
                textView4.setTextColor(context.getResources().getColor(R.color.f35978r8));
            }
        }
        TextView textView5 = (TextView) holder.itemView.findViewById(R.id.odf);
        int i18 = 0;
        String str = item.f438976o;
        if (str == null || str.length() == 0) {
            textView5.setText(textView5.getResources().getString(R.string.fer, item.f438972h));
        } else {
            textView5.setText(str);
        }
        TextView textView6 = (TextView) holder.itemView.findViewById(R.id.gcj);
        String str2 = item.f438978q;
        if (str2 == null || str2.length() == 0) {
            textView6.setVisibility(8);
        } else {
            textView6.setVisibility(0);
            x xVar = (x) n0.c(x.class);
            Context context2 = textView6.getContext();
            float textSize = textView6.getTextSize();
            ((w90.e) xVar).getClass();
            textView6.setText(a0.j(context2, str2, textSize));
        }
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(holder.itemView, "finder_live_msg_notify");
        v vVarAe = aVar.ae(holder.itemView, 40, 26236);
        View view = holder.itemView;
        l[] lVarArr = new l[12];
        lVarArr[0] = new l("feed_id", item.f438973i);
        lVarArr[1] = new l("live_id", item.f438974m);
        lVarArr[2] = new l("comment_scene", "temp_7");
        String str3 = item.f438979r;
        if (str3 == null) {
            str3 = "";
        }
        lVarArr[3] = new l("finder_username", str3);
        lVarArr[4] = new l("session_buffer", "");
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[5] = new l("behaviour_session_id", strYa);
        ((by1.g) ((f0) n0.c(f0.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[6] = new l("finder_tab_context_id", strD);
        ((by1.g) ((f0) n0.c(f0.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[7] = new l("finder_context_id", strC);
        lVarArr[8] = new l("live_enter_status", 1);
        lVarArr[9] = new l("share_username", "");
        lVarArr[10] = new l("share_username", "");
        String str4 = item.f438980s;
        if (str4 != null) {
            if (str4.length() == 0) {
                i18 = 1;
            }
        }
        lVarArr[11] = new l("live_notice_type", Integer.valueOf(i18));
        ((kq1.a) vVarAe).Xd(view, c1.j(lVarArr));
    }

    @Override // wr2.b
    public void p(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
