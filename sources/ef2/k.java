package ef2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.happybubble.BubbleLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class k extends l55.e implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        o.g(context, "context");
        l55.d[] dVarArr = {l55.d.TOP};
        l55.d dVar = dVarArr[0];
        if (dVar != null) {
            this.f296082h = dVar;
        } else {
            this.f296083i = dVarArr;
        }
        BubbleLayout bubbleLayout = new BubbleLayout(context, null);
        bubbleLayout.setBubbleColor(context.getResources().getColor(R.color.f35334e));
        bubbleLayout.setBubbleRadius(is4.a.b(context, 4));
        bubbleLayout.setShadowColor(0);
        bubbleLayout.setLookWidth(is4.a.b(context, 0));
        bubbleLayout.setLookLength(is4.a.b(context, 0));
        this.f296078d = bubbleLayout;
        setCanceledOnTouchOutside(false);
        if (getWindow() != null) {
            getWindow().clearFlags(2);
        }
        this.f296079e = LayoutInflater.from(context).inflate(R.layout.dmq, (ViewGroup) null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/ui/FinderMegaVideoProgressRemindDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/ui/FinderMegaVideoProgressRemindDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
