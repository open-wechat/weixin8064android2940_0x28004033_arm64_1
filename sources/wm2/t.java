package wm2;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f393646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c0 c0Var) {
        super(1);
        this.f393646d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String highlightTopic = (String) obj;
        kotlin.jvm.internal.o.g(highlightTopic, "highlightTopic");
        c0 c0Var = this.f393646d;
        c0Var.e(highlightTopic);
        c0Var.b();
        return oh5.f0.f319900a;
    }
}
