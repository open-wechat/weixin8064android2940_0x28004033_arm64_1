package fe4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f228420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(1);
        this.f228420d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.py0);
        TextView textView2 = (TextView) it.findViewById(R.id.pxn);
        View viewFindViewById = it.findViewById(R.id.pxw);
        TextView textView3 = (TextView) it.findViewById(R.id.pxy);
        View viewFindViewById2 = it.findViewById(R.id.pxo);
        TextView textView4 = (TextView) it.findViewById(R.id.pxq);
        StringBuilder sb6 = new StringBuilder(textView.getText());
        sb6.append(" ");
        if (textView2.getVisibility() == 0) {
            sb6.append(textView2.getText());
            sb6.append(" ");
        }
        int visibility = viewFindViewById.getVisibility();
        h hVar = this.f228420d;
        if (visibility == 0) {
            sb6.append(hVar.getContext().getString(R.string.lhh));
            sb6.append(", ");
            sb6.append(hVar.getContext().getString(R.string.lgl, hVar.getContext().getString(R.string.lhb), textView3.getText()));
        }
        if (viewFindViewById2.getVisibility() == 0) {
            sb6.append(hVar.getContext().getString(R.string.lhf));
            sb6.append(", ");
            sb6.append(hVar.getContext().getString(R.string.lgl, hVar.getContext().getString(R.string.lhb), textView4.getText()));
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
