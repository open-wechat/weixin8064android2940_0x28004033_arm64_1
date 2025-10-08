package ah0;

import android.view.View;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ di5.a f3261d;

    /* renamed from: e */
    public final /* synthetic */ View f3262e;

    /* renamed from: f */
    public final /* synthetic */ g f3263f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(di5.a aVar, View view, g gVar) {
        super(0);
        this.f3261d = aVar;
        this.f3262e = view;
        this.f3263f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f3261d.invoke();
        this.f3262e.removeOnLayoutChangeListener(this.f3263f);
        return f0.f319900a;
    }
}
