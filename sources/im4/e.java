package im4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import o10.d0;
import q10.t;

/* loaded from: classes9.dex */
public final class e extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f271080b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(fVar);
        this.f271080b = fVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e holder, js2.g data, Object... extraData) {
        o.g(context, "context");
        o.g(holder, "holder");
        o.g(data, "data");
        o.g(extraData, "extraData");
        f fVar = (f) data;
        d dVar = (d) holder;
        t tVar = (t) n0.c(t.class);
        View view = dVar.f271079g;
        f fVar2 = this.f271080b;
        boolean z16 = fVar2.f283906d;
        ((d0) tVar).getClass();
        e3.h(view, z16);
        if (fVar.f271082r == null) {
            View view2 = dVar.f271073a;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = dVar.f271073a;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = dVar.f271074b;
        String string = "";
        String str = null;
        if (imageView != null) {
            int iH = is4.a.h(context, R.dimen.f36579eo);
            pe0.k kVar = new pe0.k(iH, iH);
            kVar.f326714d = 0.5f;
            op.d dVar2 = fVar.f271082r;
            String str2 = dVar2 != null ? dVar2.f321259d : null;
            if (str2 == null) {
                str2 = "";
            }
            ((qy2.g) ((pe0.n0) n0.c(pe0.n0.class))).aa(imageView, str2, kVar);
        }
        TextView textView = dVar.f271075c;
        if (textView != null) {
            textView.setText(fVar2.f271083s);
        }
        ImageView imageView2 = dVar.f271076d;
        if (imageView2 != null) {
            if (oj.C()) {
                op.d dVar3 = fVar.f271082r;
                if (dVar3 != null) {
                    str = dVar3.f321261f;
                }
            } else {
                op.d dVar4 = fVar.f271082r;
                if (dVar4 != null) {
                    str = dVar4.f321260e;
                }
            }
            if (str == null) {
                str = "";
            }
            int iH2 = is4.a.h(context, R.dimen.f36506cn);
            ((qy2.g) ((pe0.n0) n0.c(pe0.n0.class))).aa(imageView2, str, new pe0.k(iH2, iH2));
            int i16 = str.length() > 0 ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i16));
            Collections.reverse(arrayList3);
            ie0.a.d(imageView2, arrayList3.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(imageView2, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        op.d dVar5 = fVar2.f271082r;
        int i17 = dVar5 != null ? dVar5.f321263h : 0;
        if (i17 == 1) {
            string = context.getString(R.string.nvh);
        } else if (i17 == 2) {
            string = context.getString(R.string.nvg);
        } else if (i17 == 3) {
            string = context.getString(R.string.nvf);
        }
        o.d(string);
        TextView textView2 = dVar.f271077e;
        if (textView2 != null) {
            textView2.setText(string);
        }
        TextView textView3 = dVar.f271077e;
        if (textView3 != null) {
            int i18 = string.length() > 0 ? 0 : 8;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(i18));
            Collections.reverse(arrayList4);
            ie0.a.d(textView3, arrayList4.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(textView3, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (fVar2.f283909g != -8) {
            TextView textView4 = dVar.f271078f;
            if (textView4 == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(textView4, arrayList5.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(textView4, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView5 = dVar.f271078f;
        if (textView5 != null) {
            textView5.setText(context.getString(R.string.nuh));
        }
        TextView textView6 = dVar.f271078f;
        if (textView6 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(textView6, arrayList6.toArray(), "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(textView6, "com/tencent/mm/plugin/weshop/fts/FTSWeShopDataItem$FTSWeShopViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // js2.f
    public View c(Context context, ViewGroup parent, View view) {
        o.g(context, "context");
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e87, parent, false);
        d dVar = this.f271080b.f271085u;
        o.e(dVar, "null cannot be cast to non-null type com.tencent.mm.plugin.weshop.fts.FTSWeShopDataItem.FTSWeShopViewHolder");
        dVar.f271074b = (ImageView) viewInflate.findViewById(R.id.a_4);
        dVar.f271075c = (TextView) viewInflate.findViewById(R.id.odf);
        dVar.f271073a = viewInflate.findViewById(R.id.mem);
        dVar.f271076d = (ImageView) viewInflate.findViewById(R.id.tql);
        dVar.f271077e = (TextView) viewInflate.findViewById(R.id.nxa);
        dVar.f271078f = (TextView) viewInflate.findViewById(R.id.mgb);
        dVar.f271079g = viewInflate.findViewById(R.id.d0v);
        viewInflate.setTag(dVar);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    @Override // js2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r11, android.view.View r12, js2.g r13, java.lang.Object... r14) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im4.e.d(android.content.Context, android.view.View, js2.g, java.lang.Object[]):boolean");
    }
}
