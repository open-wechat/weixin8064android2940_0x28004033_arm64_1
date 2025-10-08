package gh3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.o2;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import nt0.ba;
import rn0.f0;
import xp4.l0;
import xp4.m0;

/* loaded from: classes7.dex */
public final class c0 {

    /* renamed from: a */
    public View f247140a;

    /* renamed from: b */
    public View f247141b;

    /* renamed from: c */
    public View f247142c;

    /* renamed from: d */
    public ImageView f247143d;

    /* renamed from: e */
    public ImageView f247144e;

    /* renamed from: f */
    public MMNeat7extView f247145f;

    /* renamed from: g */
    public TextView f247146g;

    /* renamed from: h */
    public final /* synthetic */ d0 f247147h;

    public c0(d0 d0Var) {
        this.f247147h = d0Var;
    }

    public void a(ba baVar, int i16, String str) throws Exception {
        d0 d0Var = this.f247147h;
        ReaderAppUI readerAppUI = d0Var.B;
        View.OnClickListener onClickListenerK6 = readerAppUI.K6(baVar, readerAppUI.f145844i, i16, 0, str);
        View view = this.f247140a;
        if (view == null) {
            return;
        }
        view.setOnClickListener(onClickListenerK6);
        this.f247140a.setTag(Integer.valueOf(i16));
        this.f247140a.setTag(R.id.ljk, Integer.valueOf(i16));
        ReaderAppUI readerAppUI2 = d0Var.B;
        readerAppUI2.f145850r.i(this.f247140a, new p(readerAppUI2, false), readerAppUI2.f145853u);
        this.f247145f.b(baVar.f());
        baVar.i();
        String strD = f0.d(baVar.f314141t);
        if (x8.K0(strD)) {
            View view2 = this.f247141b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppWeiShiSlot", "fillData", "(Lcom/tencent/mm/model/ReaderAppInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppWeiShiSlot", "fillData", "(Lcom/tencent/mm/model/ReaderAppInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.f247146g.setText(strD);
            View view3 = this.f247141b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppWeiShiSlot", "fillData", "(Lcom/tencent/mm/model/ReaderAppInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$NewsHistoryAdapter$ReaderAppWeiShiSlot", "fillData", "(Lcom/tencent/mm/model/ReaderAppInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f247145f.setTextColor(readerAppUI2.getContext().getResources().getColor(R.color.vk));
        this.f247142c.setBackgroundResource(R.drawable.ap3);
        int textSize = (int) (this.f247146g.getTextSize() * 1.7d);
        ViewGroup.LayoutParams layoutParams = this.f247144e.getLayoutParams();
        layoutParams.height = textSize;
        layoutParams.width = textSize;
        this.f247144e.setLayoutParams(layoutParams);
        ImageView imageView = this.f247143d;
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        int i17 = d0Var.f247157w;
        layoutParams2.height = i17;
        imageView.setLayoutParams(layoutParams2);
        String strC = baVar.c();
        ImageView imageView2 = this.f247143d;
        b0 b0Var = new b0(this);
        String strD2 = o2.d(strC);
        int iE = (int) ((yi1.e.f437041a.e(readerAppUI2.getContext()) - (ReaderAppUI.f145839v * 52.0f)) / 2.0f);
        float dimensionPixelSize = imageView2.getResources().getDimensionPixelSize(R.dimen.a8y);
        vu0.a aVarB = vu0.a.b();
        wu0.f fVar = new wu0.f();
        fVar.f417296q = R.drawable.gt;
        fVar.f417281b = true;
        fVar.C = "reader_weishi";
        fVar.f417289j = iE;
        fVar.f417290k = i17;
        fVar.f417305z = new m0(0);
        fVar.A = new xp4.v(0);
        fVar.f417285f = au.a.b(strD2);
        aVarB.k(strD2, imageView2, fVar.a(), null, new l0(0, iE, d0Var.f247157w, true, true, dimensionPixelSize, b0Var));
    }

    public void b() {
        View view = this.f247140a;
        if (view == null) {
            return;
        }
        this.f247143d = (ImageView) view.findViewById(R.id.pkz);
        this.f247145f = (MMNeat7extView) this.f247140a.findViewById(R.id.odc);
        this.f247146g = (TextView) this.f247140a.findViewById(R.id.oxt);
        this.f247144e = (ImageView) this.f247140a.findViewById(R.id.kwn);
        this.f247141b = this.f247140a.findViewById(R.id.kxc);
        this.f247142c = this.f247140a.findViewById(R.id.pkw);
    }
}
