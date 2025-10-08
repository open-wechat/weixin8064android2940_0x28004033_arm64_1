package q02;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f332052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(1);
        this.f332052d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_dark_more))) {
            return "";
        }
        boolean zEquals = "1".equals(it.getTag(R.id.nwn));
        o oVar = this.f332052d;
        String string = zEquals ? oVar.getContext().getString(R.string.h_t) : oVar.getContext().getString(R.string.jzq);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
