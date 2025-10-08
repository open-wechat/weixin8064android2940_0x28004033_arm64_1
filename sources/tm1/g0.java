package tm1;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class g0 extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365773b;

    /* renamed from: c, reason: collision with root package name */
    public View f365774c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f365775d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f365776e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f365777f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f365778g;

    /* renamed from: h, reason: collision with root package name */
    public View f365779h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f365780i;

    /* renamed from: j, reason: collision with root package name */
    public MMActivity f365781j;

    /* renamed from: k, reason: collision with root package name */
    public final View.OnClickListener f365782k = new f0(this);

    @Override // tm1.m
    public void c() {
        this.f365773b = b(R.id.mtv);
        this.f365774c = b(R.id.mtx);
        this.f365775d = (ImageView) b(R.id.mtp);
        this.f365776e = (TextView) b(R.id.mtq);
        this.f365777f = (TextView) b(R.id.mts);
        this.f365778g = (ImageView) b(R.id.mtr);
        View view = this.f365773b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365779h = b(R.id.mtt);
        this.f365780i = (LinearLayout) b(R.id.mtu);
        View view2 = this.f365779h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365781j = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89558e;
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365773b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0173  */
    @Override // tm1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.g0.e():void");
    }
}
