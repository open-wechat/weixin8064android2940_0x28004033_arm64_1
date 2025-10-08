package ki1;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContentFloatBallEduView f289691d;

    public b(ContentFloatBallEduView contentFloatBallEduView) {
        this.f289691d = contentFloatBallEduView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/ContentFloatBallEduView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContentFloatBallEduView contentFloatBallEduView = this.f289691d;
        contentFloatBallEduView.setVisibility(8);
        PopupWindow.OnDismissListener onDismissListener = contentFloatBallEduView.f87986i;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/ContentFloatBallEduView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
