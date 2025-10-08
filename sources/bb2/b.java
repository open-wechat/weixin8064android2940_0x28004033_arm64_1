package bb2;

import android.view.View;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f13992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(0);
        this.f13992d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f13992d;
        int childCount = dVar.getBubbleLayout().getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = dVar.getBubbleLayout().getChildAt(i17);
            o.f(childAt, "getChildAt(...)");
            if (childAt.getVisibility() == 0) {
                i16++;
            }
        }
        if (i16 < 3) {
            dVar.setBubbleLayoutScale(1.0f);
        } else {
            dVar.setBubbleLayoutScale(0.6f);
        }
        return f0.f319900a;
    }
}
