package y62;

import android.view.View;
import android.widget.TextView;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class fi implements com.tencent.mm.plugin.finder.view.o1 {

    /* renamed from: a */
    public final /* synthetic */ ti f430643a;

    public fi(ti tiVar) {
        this.f430643a = tiVar;
    }

    public void a() {
        ti tiVar = this.f430643a;
        int iQ3 = tiVar.Q3();
        LinkedList linkedList = tiVar.A;
        boolean z16 = ((TextView) linkedList.get(iQ3)).getText().toString().length() == 0;
        ((TextView) linkedList.get(iQ3)).setText("");
        if (z16) {
            int i16 = iQ3 - 1;
            if (i16 < 0) {
                i16 = 0;
            }
            TextView textView = (TextView) linkedList.get(i16);
            kotlin.jvm.internal.o.d(textView);
            tiVar.S3(textView);
            ((TextView) linkedList.get(i16)).setText("");
        } else {
            TextView textView2 = (TextView) ph5.n0.Y(linkedList, iQ3);
            if (textView2 != null) {
                tiVar.S3(textView2);
            }
        }
        View view = tiVar.f431810r;
        if (view != null) {
            view.setEnabled(false);
        }
        TextView textView3 = tiVar.f431817y;
        if (textView3 != null) {
            textView3.setVisibility(4);
        }
        tiVar.U3();
        ti.O3(tiVar);
    }
}
