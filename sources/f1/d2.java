package f1;

import android.view.KeyEvent;

/* loaded from: classes15.dex */
public final class d2 implements a2 {

    /* renamed from: a */
    public final /* synthetic */ a2 f224999a;

    public d2(a2 a2Var) {
        this.f224999a = a2Var;
    }

    @Override // f1.a2
    public z1 a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        z1 z1Var = null;
        if (event.isShiftPressed() && event.isCtrlPressed()) {
            long jA = j2.c.a(event);
            int i16 = y2.f225408w;
            if (j2.a.a(jA, y2.f225393h)) {
                z1Var = z1.SELECT_LEFT_WORD;
            } else if (j2.a.a(jA, y2.f225394i)) {
                z1Var = z1.SELECT_RIGHT_WORD;
            } else if (j2.a.a(jA, y2.f225395j)) {
                z1Var = z1.SELECT_PREV_PARAGRAPH;
            } else if (j2.a.a(jA, y2.f225396k)) {
                z1Var = z1.SELECT_NEXT_PARAGRAPH;
            }
        } else if (event.isCtrlPressed()) {
            long jA2 = j2.c.a(event);
            int i17 = y2.f225408w;
            if (j2.a.a(jA2, y2.f225393h)) {
                z1Var = z1.LEFT_WORD;
            } else if (j2.a.a(jA2, y2.f225394i)) {
                z1Var = z1.RIGHT_WORD;
            } else if (j2.a.a(jA2, y2.f225395j)) {
                z1Var = z1.PREV_PARAGRAPH;
            } else if (j2.a.a(jA2, y2.f225396k)) {
                z1Var = z1.NEXT_PARAGRAPH;
            } else if (j2.a.a(jA2, y2.f225388c)) {
                z1Var = z1.DELETE_PREV_CHAR;
            } else if (j2.a.a(jA2, y2.f225404s)) {
                z1Var = z1.DELETE_NEXT_WORD;
            } else if (j2.a.a(jA2, y2.f225403r)) {
                z1Var = z1.DELETE_PREV_WORD;
            } else if (j2.a.a(jA2, y2.f225392g)) {
                z1Var = z1.DESELECT;
            }
        } else if (event.isShiftPressed()) {
            long jA3 = j2.c.a(event);
            int i18 = y2.f225408w;
            if (j2.a.a(jA3, y2.f225399n)) {
                z1Var = z1.SELECT_HOME;
            } else if (j2.a.a(jA3, y2.f225400o)) {
                z1Var = z1.SELECT_END;
            }
        }
        return z1Var == null ? this.f224999a.a(event) : z1Var;
    }
}
