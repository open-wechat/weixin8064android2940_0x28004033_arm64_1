package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class d extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365764b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f365765c;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365764b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdTitleView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAdTitleView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        if (this.f365764b == null) {
            View viewInflate = ((ViewStub) b(R.id.b7n)).inflate();
            this.f365764b = viewInflate;
            this.f365765c = (TextView) viewInflate.findViewById(R.id.b7o);
        }
        View view = this.f365764b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdTitleView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAdTitleView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365764b.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E;
        if (TextUtils.isEmpty(jVar.x0().M.f404799i)) {
            this.f365765c.setText(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).g(R.string.au6));
        } else {
            this.f365765c.setText(jVar.x0().M.f404799i);
        }
    }
}
