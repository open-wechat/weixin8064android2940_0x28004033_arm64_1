package fe4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f228419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f228419d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        CharSequence text = ((TextView) it.findViewById(R.id.ivz)).getText();
        if (((ImageView) it.findViewById(R.id.ivy)).getVisibility() != 0) {
            return String.valueOf(text);
        }
        return ((Object) text) + ',' + this.f228419d.getString(R.string.kr6);
    }
}
