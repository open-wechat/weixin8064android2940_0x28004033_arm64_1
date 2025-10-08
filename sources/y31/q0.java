package y31;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.bb;

/* loaded from: classes4.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f429019d;

    /* renamed from: e */
    public final /* synthetic */ int f429020e;

    /* renamed from: f */
    public final /* synthetic */ bb f429021f;

    /* renamed from: g */
    public final /* synthetic */ int f429022g;

    /* renamed from: h */
    public final /* synthetic */ String f429023h;

    /* renamed from: i */
    public final /* synthetic */ LinkedList f429024i;

    /* renamed from: m */
    public final /* synthetic */ y0 f429025m;

    public q0(y0 y0Var, p5 p5Var, int i16, bb bbVar, int i17, String str, LinkedList linkedList) {
        this.f429025m = y0Var;
        this.f429019d = p5Var;
        this.f429020e = i16;
        this.f429021f = bbVar;
        this.f429022g = i17;
        this.f429023h = str;
        this.f429024i = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f429025m;
        y0Var.getClass();
        p5 p5Var = this.f429019d;
        String string = this.f429022g == 2 ? p5Var.getF139119d().getString(R.string.jf) : p5Var.getF139119d().getString(R.string.jg);
        String string2 = p5Var.getF139119d().getString(R.string.jh);
        String string3 = p5Var.getF139119d().getString(R.string.je);
        String string4 = p5Var.getF139119d().getString(R.string.jd);
        LayoutInflater layoutInflater = (LayoutInflater) p5Var.getF139119d().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ed, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.wb);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.wc);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.wd);
        textView.setText(this.f429023h);
        textView2.setText(string4);
        textView2.setOnClickListener(new u0(y0Var, p5Var));
        linearLayout.removeAllViews();
        LinkedList linkedList = this.f429024i;
        if (linkedList == null || linkedList.size() <= 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView2.getLayoutParams();
            layoutParams.leftMargin = 0;
            textView2.setLayoutParams(layoutParams);
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                TextView textView3 = (TextView) layoutInflater.inflate(R.layout.e8, (ViewGroup) null);
                textView3.setText(str);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.bottomMargin = p5Var.F.getResources().getDimensionPixelOffset(R.dimen.m5);
                textView3.setLayoutParams(layoutParams2);
                linearLayout.addView(textView3);
            }
        }
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "show the auto fill data protocol dialog!", null);
        Context f139119d = p5Var.getF139119d();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = string;
        aVar.L = viewInflate;
        aVar.B = false;
        aVar.A = false;
        aVar.f198338v = string2;
        bb bbVar = this.f429021f;
        int i16 = this.f429020e;
        aVar.E = new w0(y0Var, bbVar, p5Var, i16);
        aVar.f198339w = string3;
        aVar.F = new v0(y0Var, bbVar, p5Var, i16);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(f139119d, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
