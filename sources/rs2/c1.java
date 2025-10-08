package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class c1 extends js2.f {

    /* renamed from: b */
    public int f348991b;

    /* renamed from: c */
    public final /* synthetic */ e1 f348992c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, int i16) {
        super(e1Var);
        this.f348992c = e1Var;
        this.f348991b = i16;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        View viewInflate;
        int i16;
        e1 e1Var = (e1) gVar;
        d1 d1Var = (d1) eVar;
        if (this.f348991b == 3) {
            d1Var.f349011a.setVisibility(8);
            View view = d1Var.f349015e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyContentViewItem", "fillingHeaderAndTitle", "(Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyMsgContentViewHolder;Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyContentViewItem", "fillingHeaderAndTitle", "(Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyMsgContentViewHolder;Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            d1Var.f349017g.setVisibility(0);
            e3.a(e1Var.f349029v, d1Var.f349017g);
        } else {
            d1Var.f349011a.setVisibility(0);
            View view2 = d1Var.f349015e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyContentViewItem", "fillingHeaderAndTitle", "(Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyMsgContentViewHolder;Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyContentViewItem", "fillingHeaderAndTitle", "(Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem$FTSServiceNotifyMsgContentViewHolder;Lcom/tencent/mm/plugin/fts/ui/item/FTSServiceNotifyMsgContentDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            d1Var.f349017g.setVisibility(8);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(d1Var.f349012b, e1Var.f349026s);
            e3.a(e1Var.f349027t, d1Var.f349013c);
            e3.a(e1Var.f349029v, d1Var.f349014d);
        }
        TextView textView = d1Var.f349016f;
        CharSequence charSequence = e1Var.f349028u;
        e1 e1Var2 = this.f348992c;
        fs2.i iVarA = fs2.i.a(charSequence, e1Var2.f283907e);
        iVarA.f233073h = textView.getPaint();
        e3.a(es2.q.d(iVarA).f233078a, d1Var.f349016f);
        String strG = e1Var.g();
        List list = e1Var.f349030w;
        if (list == null || ((ArrayList) list).isEmpty() || x8.K0(strG)) {
            d1Var.f349018h.removeAllViews();
            d1Var.f349018h.setVisibility(8);
            return;
        }
        Iterator it = ((ArrayList) e1Var.f349030w).iterator();
        int iMax = 0;
        while (it.hasNext()) {
            String str = ((vn0.b) it.next()).f384990a;
            if (x8.K0(str)) {
                i16 = 0;
            } else {
                int i17 = 0;
                i16 = 0;
                while (i17 < str.length()) {
                    int i18 = i17 + 1;
                    i16 = str.substring(i17, i18).matches("[\u0391-\uffe5]") ? i16 + 2 : i16 + 1;
                    i17 = i18;
                }
            }
            iMax = Math.max((i16 + 1) / 2, iMax);
        }
        int iMin = Math.min(iMax, 8);
        Iterator it5 = ((ArrayList) e1Var.f349030w).iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            vn0.b bVar = (vn0.b) it5.next();
            String str2 = bVar.f384991b;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.toLowerCase().contains((strG != null ? strG : "").toLowerCase())) {
                if (i19 < d1Var.f349018h.getChildCount()) {
                    viewInflate = d1Var.f349018h.getChildAt(i19);
                } else {
                    viewInflate = LayoutInflater.from(context).inflate(R.layout.aw4, (ViewGroup) null);
                    d1Var.f349018h.addView(viewInflate);
                }
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.i29);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.i2i);
                textView2.setText(bVar.f384990a);
                textView2.setEms(iMin);
                fs2.i iVarA2 = fs2.i.a(bVar.f384991b, e1Var2.f283907e);
                iVarA2.f233073h = textView3.getPaint();
                textView3.setText(es2.q.d(iVarA2).f233078a);
                i19++;
            }
        }
        if (i19 < d1Var.f349018h.getChildCount()) {
            LinearLayout linearLayout = d1Var.f349018h;
            linearLayout.removeViews(i19, linearLayout.getChildCount() - i19);
        }
        d1Var.f349018h.setVisibility(0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bd2, viewGroup, false);
        d1 d1Var = this.f348992c.f349032y;
        d1Var.f349011a = (ViewGroup) viewInflate.findViewById(R.id.hhp);
        d1Var.f349012b = (ImageView) viewInflate.findViewById(R.id.a_4);
        d1Var.f349013c = (TextView) viewInflate.findViewById(R.id.kbq);
        d1Var.f349014d = (TextView) viewInflate.findViewById(R.id.gxw);
        d1Var.f349015e = viewInflate.findViewById(R.id.hho);
        d1Var.f349016f = (TextView) viewInflate.findViewById(R.id.odf);
        d1Var.f349017g = (TextView) viewInflate.findViewById(R.id.hjp);
        d1Var.f349018h = (LinearLayout) viewInflate.findViewById(R.id.i2b);
        viewInflate.setTag(d1Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        e1 e1Var = (e1) gVar;
        Intent intent = new Intent();
        boolean z16 = x8.f182599a;
        intent.putExtra("Chat_User", "notifymessage");
        intent.putExtra("finish_direct", true);
        intent.putExtra("from_service_notify_content_search", true);
        intent.putExtra("need_hight_item", true);
        intent.putExtra("chat_from_scene", 6);
        intent.putExtra("msg_local_id", e1Var.f349025r);
        if (this.f348991b == 3) {
            intent.putExtra("key_notify_message_real_username", e1Var.f349026s);
        }
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        return true;
    }
}
