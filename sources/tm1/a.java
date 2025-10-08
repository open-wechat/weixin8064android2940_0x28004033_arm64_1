package tm1;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.p0;
import com.tencent.mm.plugin.card.ui.s4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import r53.i3;
import rg0.j1;

/* loaded from: classes13.dex */
public class a extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365756b;

    @Override // tm1.m
    public void c() {
        this.f365756b = b(R.id.b7d);
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365756b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void e() {
        s4 s4Var = this.f365826a;
        qm1.g gVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89559f;
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        MMActivity mMActivity = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89558e;
        p0 p0Var = ((com.tencent.mm.plugin.card.ui.b0) s4Var).U;
        fm1.k kVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).H;
        if (!gVar.i()) {
            if (!gVar.j()) {
                d(8);
                return;
            }
            if (TextUtils.isEmpty(jVar.x0().V)) {
                View view = this.f365756b;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view2 = this.f365756b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewB = b(R.id.f39081bu);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewB, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) b(R.id.f39087c1)).setText(jVar.x0().V);
            return;
        }
        View view3 = this.f365756b;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewB2 = b(R.id.f39081bu);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewB2, arrayList5.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB2.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewB2, "com/tencent/mm/plugin/card/ui/view/CardAcceptHeaderView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = (ImageView) b(R.id.f39080bt);
        TextView textView = (TextView) b(R.id.f39082bv);
        TextView textView2 = (TextView) b(R.id.f39087c1);
        if (p0Var.f89728d != null) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String strK2 = ((u1) ((i3) j1.s(i3.class))).fa().n(p0Var.f89728d, true).k2();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, strK2, textSize));
        }
        if (p0Var.f89725a == 23) {
            if (!TextUtils.isEmpty(jVar.x0().V)) {
                textView2.setText(jVar.x0().V);
            } else if (TextUtils.isEmpty(jVar.x0().f397589y)) {
                textView2.setText(mMActivity.getString(R.string.aul, kVar.d()));
            } else {
                textView2.setText(mMActivity.getString(R.string.aul, jVar.x0().f397589y));
            }
        } else if (jVar.Z() != null && !TextUtils.isEmpty(jVar.Z().f409245d)) {
            textView2.setText(jVar.Z().f409245d);
        } else if (TextUtils.isEmpty(jVar.x0().f397589y)) {
            if (jVar.v0()) {
                textView2.setText(mMActivity.getString(R.string.atg, kVar.d()));
            } else {
                textView2.setText(mMActivity.getString(R.string.asm, kVar.d()));
            }
        } else if (jVar.v0()) {
            textView2.setText(mMActivity.getString(R.string.atg, jVar.x0().f397589y));
        } else {
            textView2.setText(mMActivity.getString(R.string.asm, jVar.x0().f397589y));
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).ma(imageView, p0Var.f89728d, 0.15f);
        imageView.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
    }
}
