package g43;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f236041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f236041d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        CharSequence text = ((TextView) it.findViewById(R.id.j9v)).getText();
        CharSequence text2 = ((TextView) it.findViewById(R.id.j9p)).getText();
        if (((ImageView) it.findViewById(R.id.k9w)).getVisibility() != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((Object) text);
            sb6.append(',');
            sb6.append((Object) text2);
            sb6.append('}');
            return sb6.toString();
        }
        return ((Object) text) + ',' + ((Object) text2) + ',' + this.f236041d.getString(R.string.kr6);
    }
}
