package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.it6;
import wq4.nw2;

/* loaded from: classes10.dex */
public class o extends BaseAdapter {

    /* renamed from: f, reason: collision with root package name */
    public n f139674f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f139675g;

    /* renamed from: h, reason: collision with root package name */
    public final LayoutInflater f139676h;

    /* renamed from: i, reason: collision with root package name */
    public final int f139677i;

    /* renamed from: d, reason: collision with root package name */
    public final List f139672d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public SparseArray f139673e = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f139678m = false;

    public o(Context context, int i16) {
        this.f139675g = context;
        this.f139677i = i16;
        this.f139676h = LayoutInflater.from(context);
    }

    public static boolean c(nw2 nw2Var) {
        it6 it6Var = nw2Var.f406085e;
        if (it6Var == null || it6Var.f401868e == null || !f(nw2Var)) {
            return false;
        }
        sf4.g gVarB = sf4.g.b();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(nw2Var.f406084d.f404401d);
        sb6.append("");
        return gVarB.c(sb6.toString()) != null;
    }

    public static boolean f(nw2 nw2Var) {
        MallNews mallNewsC = sf4.g.b().c(nw2Var.f406084d.f404401d + "");
        if (mallNewsC != null && !x8.K0(mallNewsC.f169804g)) {
            if (mallNewsC.f169804g.equals(nw2Var.f406085e.f401867d + "")) {
                return "0".equals(mallNewsC.f169801d);
            }
        }
        int i16 = nw2Var.f406085e.f401867d;
        String str = nw2Var.f406084d.f404402e;
        MallNews mallNews = new MallNews(nw2Var.f406084d.f404401d + "");
        mallNews.f169804g = nw2Var.f406085e.f401867d + "";
        sf4.g.b().a(mallNews);
        return true;
    }

    public final void a(View view, m mVar) {
        if (view == null) {
            return;
        }
        k kVar = (k) view.getTag();
        nw2 nw2Var = mVar.f139666a;
        int i16 = mVar.f139667b;
        if (oj.C()) {
            kVar.f139647f = nw2Var.f406084d.f404403f.f407636e;
        } else {
            kVar.f139647f = nw2Var.f406084d.f404403f.f407635d;
        }
        g43.f.a(kVar.f139643b, kVar.f139647f, R.raw.mall_index_icon_default);
        kVar.f139645d.setText(nw2Var.f406084d.f404402e);
        d(kVar.f139645d, b.f139561e);
        String str = nw2Var.f406090m;
        if (str != null) {
            kVar.f139646e.setText(str);
            kVar.f139646e.setVisibility(0);
            d(kVar.f139646e, b.f139561e);
            this.f139678m = true;
        } else {
            kVar.f139646e.setText("");
            kVar.f139646e.setVisibility(8);
        }
        it6 it6Var = nw2Var.f406085e;
        if (it6Var == null || it6Var.f401868e == null || !f(nw2Var)) {
            kVar.f139644c.setImageBitmap(null);
            kVar.f139644c.setVisibility(8);
        } else {
            if (oj.C()) {
                kVar.f139648g = nw2Var.f406085e.f401868e.f407636e;
            } else {
                kVar.f139648g = nw2Var.f406085e.f401868e.f407635d;
            }
            g43.f.a(kVar.f139644c, kVar.f139648g, 0);
            kVar.f139644c.setVisibility(0);
            ((RelativeLayout.LayoutParams) kVar.f139644c.getLayoutParams()).setMargins((b.f139561e / 2) - 1, is4.a.b(a3.f181960a, 7), 0, 0);
            int i17 = nw2Var.f406084d.f404401d;
        }
        View view2 = kVar.f139642a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapterV2", "fillFunctionItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/mall/ui/FunctionListAdapterV2$MallFunctionWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/FunctionListAdapterV2", "fillFunctionItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/mall/ui/FunctionListAdapterV2$MallFunctionWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kVar.f139642a.setOnClickListener(new j(this, i16, nw2Var));
    }

    public final void d(TextView textView, int i16) {
        textView.setMaxEms(new StaticLayout(textView.getText(), textView.getPaint(), i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineEnd(0));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f139672d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r24, android.view.View r25, android.view.ViewGroup r26) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mall.ui.o.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
