package fw4;

import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSharedElementDemo2 f233960d;

    public q(RepairerSharedElementDemo2 repairerSharedElementDemo2) {
        this.f233960d = repairerSharedElementDemo2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        CharSequence text;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo2$loadBtns$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button button = view instanceof Button ? (Button) view : null;
        this.f233960d.O6((button == null || (text = button.getText()) == null || (string = text.toString()) == null) ? 1 : Integer.parseInt(string));
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo2$loadBtns$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
