package androidx.compose.ui.platform;

import android.view.KeyEvent;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AndroidComposeView androidComposeView) {
        super(1);
        this.f6373d = androidComposeView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y1.d dVar;
        KeyEvent it = ((j2.b) obj).f276117a;
        kotlin.jvm.internal.o.g(it, "it");
        AndroidComposeView androidComposeView = this.f6373d;
        androidComposeView.getClass();
        long jA = j2.c.a(it);
        if (j2.a.a(jA, j2.a.f276112g)) {
            dVar = new y1.d(it.isShiftPressed() ? 2 : 1);
        } else if (j2.a.a(jA, j2.a.f276110e)) {
            dVar = new y1.d(4);
        } else if (j2.a.a(jA, j2.a.f276109d)) {
            dVar = new y1.d(3);
        } else if (j2.a.a(jA, j2.a.f276107b)) {
            dVar = new y1.d(5);
        } else if (j2.a.a(jA, j2.a.f276108c)) {
            dVar = new y1.d(6);
        } else {
            if (j2.a.a(jA, j2.a.f276111f) ? true : j2.a.a(jA, j2.a.f276113h) ? true : j2.a.a(jA, j2.a.f276115j)) {
                dVar = new y1.d(7);
            } else {
                dVar = j2.a.a(jA, j2.a.f276106a) ? true : j2.a.a(jA, j2.a.f276114i) ? new y1.d(8) : null;
            }
        }
        if (dVar != null) {
            if (j2.c.b(it) == 2) {
                return Boolean.valueOf(((y1.m) androidComposeView.getFocusManager()).b(dVar.f428639a));
            }
        }
        return Boolean.FALSE;
    }
}
