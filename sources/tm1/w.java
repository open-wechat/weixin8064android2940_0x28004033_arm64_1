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
public class w extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365847b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f365848c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f365849d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f365850e;

    @Override // tm1.m
    public void c() {
        this.f365847b = b(R.id.gfb);
        this.f365848c = (ImageView) b(R.id.gf_);
        this.f365849d = (TextView) b(R.id.gfd);
        this.f365850e = (TextView) b(R.id.gfc);
        View view = this.f365847b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365847b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void e() {
        s4 s4Var = this.f365826a;
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        MMActivity mMActivity = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89558e;
        p0 p0Var = ((com.tencent.mm.plugin.card.ui.b0) s4Var).U;
        View view = this.f365847b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardFromUserNameView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f365849d;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String strK2 = ((u1) ((i3) j1.s(i3.class))).fa().n(p0Var.f89728d, true).k2();
        float textSize = this.f365849d.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, strK2, textSize));
        if (jVar.Z() != null && !TextUtils.isEmpty(jVar.Z().f409245d)) {
            TextView textView2 = this.f365850e;
            x90.x xVar2 = (x90.x) n0.c(x90.x.class);
            String str = jVar.Z().f409245d;
            float textSize2 = this.f365850e.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, str, textSize2));
        } else if (TextUtils.isEmpty(jVar.x0().f397589y)) {
            if (jVar.v0()) {
                this.f365850e.setText(mMActivity.getString(R.string.atg, ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).H.d()));
            } else {
                this.f365850e.setText(mMActivity.getString(R.string.asm, ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).H.d()));
            }
        } else if (jVar.v0()) {
            this.f365850e.setText(mMActivity.getString(R.string.atg, jVar.x0().f397589y));
        } else {
            this.f365850e.setText(mMActivity.getString(R.string.asm, jVar.x0().f397589y));
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(this.f365848c, p0Var.f89728d);
        this.f365848c.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
    }
}
