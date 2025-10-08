package ko2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.oi3;

/* loaded from: classes3.dex */
public final class r0 implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ u0 f292689a;

    public r0(u0 u0Var) {
        this.f292689a = u0Var;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        TextView textView;
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        View root = this.f292689a.getRoot();
        if (root == null || (textView = (TextView) root.findViewById(R.id.ol4)) == null) {
            return;
        }
        j42.n.b(textView, true);
        textView.setText(String.valueOf(data.f406582d));
    }
}
