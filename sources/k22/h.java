package k22;

import android.view.View;
import android.widget.TextView;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f285824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str) {
        super(1);
        this.f285824d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof TextView) {
            ((TextView) it).setText(this.f285824d);
        }
        return f0.f319900a;
    }
}
