package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ma0;

/* loaded from: classes13.dex */
public class o extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365827b;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365827b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        if (this.f365827b == null) {
            this.f365827b = ((ViewStub) b(R.id.b9m)).inflate();
        }
        if (((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E.d()) {
            this.f365827b.setBackgroundResource(R.drawable.f37920l8);
        }
        this.f365827b.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
        ma0 ma0Var = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E.x0().M;
        if (TextUtils.isEmpty(ma0Var.f404798h)) {
            View viewB = b(R.id.b9h);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ((TextView) b(R.id.b9g)).setText(ma0Var.f404798h);
            View viewB2 = b(R.id.b9h);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB2, "com/tencent/mm/plugin/card/ui/view/CardDetailFieldView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = (ImageView) b(R.id.b9l);
        LinkedList linkedList = ma0Var.f404797g;
        if (linkedList == null || linkedList.size() <= 0 || TextUtils.isEmpty((CharSequence) ma0Var.f404797g.get(0))) {
            imageView.setVisibility(8);
            return;
        }
        String str = (String) ma0Var.f404797g.get(0);
        imageView.setVisibility(0);
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = gm1.q.m(str);
        fVar.f417281b = true;
        fVar.f417299t = false;
        fVar.f417280a = true;
        vu0.a.b().h(str, imageView, fVar.a());
    }
}
