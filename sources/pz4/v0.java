package pz4;

import android.graphics.Rect;
import android.view.View;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f332017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f332018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View view, int i16, di5.p pVar) {
        super(0);
        this.f332017d = view;
        this.f332018e = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f332017d;
        Object tag = view.getTag(-208931566);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z16 = a1.b(view) && view.getVisibility() == 0 && view.getLocalVisibleRect(new Rect());
        di5.p pVar = this.f332018e;
        if (bool == null) {
            if (z16) {
                Boolean bool2 = Boolean.TRUE;
                pVar.invoke(view, bool2);
                view.setTag(-208931566, bool2);
            }
        } else if (!kotlin.jvm.internal.o.b(bool, Boolean.valueOf(z16))) {
            pVar.invoke(view, Boolean.valueOf(z16));
            view.setTag(-208931566, Boolean.valueOf(z16));
        }
        return oh5.f0.f319900a;
    }
}
