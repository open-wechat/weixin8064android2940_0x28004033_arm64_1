package ef4;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.v1 f220967a;

    public f0(List wording, Context context) {
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(context, "context");
        this.f220967a = new com.tencent.mm.ui.widget.dialog.v1(context);
        View viewInflate = View.inflate(context, R.layout.f45596d61, null);
        View viewFindViewById = viewInflate.findViewById(R.id.c_3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((Button) viewFindViewById).setOnClickListener(new e0(this));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.f43501oa0);
        Iterator it = wording.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = (int) context.getResources().getDimension(R.dimen.f36550dv);
            TextView textView = new TextView(context);
            textView.setLayoutParams(layoutParams);
            textView.setText(str);
            linearLayout.addView(textView);
        }
        this.f220967a.k(viewInflate);
    }
}
