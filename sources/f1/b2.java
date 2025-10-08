package f1;

import android.view.KeyEvent;

/* loaded from: classes15.dex */
public final class b2 implements a2 {

    /* renamed from: a */
    public final /* synthetic */ di5.l f224958a;

    public b2(di5.l lVar) {
        this.f224958a = lVar;
    }

    @Override // f1.a2
    public z1 a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        j2.b bVar = new j2.b(event);
        di5.l lVar = this.f224958a;
        if (((Boolean) lVar.invoke(bVar)).booleanValue() && event.isShiftPressed()) {
            long jA = j2.c.a(event);
            int i16 = y2.f225408w;
            if (j2.a.a(jA, y2.f225391f)) {
                return z1.REDO;
            }
            return null;
        }
        boolean zBooleanValue = ((Boolean) lVar.invoke(new j2.b(event))).booleanValue();
        z1 z1Var = z1.CUT;
        z1 z1Var2 = z1.PASTE;
        if (zBooleanValue) {
            long jA2 = j2.c.a(event);
            int i17 = y2.f225408w;
            if (j2.a.a(jA2, y2.f225387b) ? true : j2.a.a(jA2, y2.f225401p)) {
                return z1.COPY;
            }
            if (!j2.a.a(jA2, y2.f225389d)) {
                if (!j2.a.a(jA2, y2.f225390e)) {
                    if (j2.a.a(jA2, y2.f225386a)) {
                        return z1.SELECT_ALL;
                    }
                    if (j2.a.a(jA2, y2.f225391f)) {
                        return z1.UNDO;
                    }
                    return null;
                }
                return z1Var;
            }
            return z1Var2;
        }
        if (event.isCtrlPressed()) {
            return null;
        }
        if (event.isShiftPressed()) {
            long jA3 = j2.c.a(event);
            int i18 = y2.f225408w;
            if (j2.a.a(jA3, y2.f225393h)) {
                return z1.SELECT_LEFT_CHAR;
            }
            if (j2.a.a(jA3, y2.f225394i)) {
                return z1.SELECT_RIGHT_CHAR;
            }
            if (j2.a.a(jA3, y2.f225395j)) {
                return z1.SELECT_UP;
            }
            if (j2.a.a(jA3, y2.f225396k)) {
                return z1.SELECT_DOWN;
            }
            if (j2.a.a(jA3, y2.f225397l)) {
                return z1.SELECT_PAGE_UP;
            }
            if (j2.a.a(jA3, y2.f225398m)) {
                return z1.SELECT_PAGE_DOWN;
            }
            if (j2.a.a(jA3, y2.f225399n)) {
                return z1.SELECT_LINE_START;
            }
            if (j2.a.a(jA3, y2.f225400o)) {
                return z1.SELECT_LINE_END;
            }
            if (!j2.a.a(jA3, y2.f225401p)) {
                return null;
            }
        } else {
            long jA4 = j2.c.a(event);
            int i19 = y2.f225408w;
            if (j2.a.a(jA4, y2.f225393h)) {
                return z1.LEFT_CHAR;
            }
            if (j2.a.a(jA4, y2.f225394i)) {
                return z1.RIGHT_CHAR;
            }
            if (j2.a.a(jA4, y2.f225395j)) {
                return z1.UP;
            }
            if (j2.a.a(jA4, y2.f225396k)) {
                return z1.DOWN;
            }
            if (j2.a.a(jA4, y2.f225397l)) {
                return z1.PAGE_UP;
            }
            if (j2.a.a(jA4, y2.f225398m)) {
                return z1.PAGE_DOWN;
            }
            if (j2.a.a(jA4, y2.f225399n)) {
                return z1.LINE_START;
            }
            if (j2.a.a(jA4, y2.f225400o)) {
                return z1.LINE_END;
            }
            if (j2.a.a(jA4, y2.f225402q)) {
                return z1.NEW_LINE;
            }
            if (j2.a.a(jA4, y2.f225403r)) {
                return z1.DELETE_PREV_CHAR;
            }
            if (j2.a.a(jA4, y2.f225404s)) {
                return z1.DELETE_NEXT_CHAR;
            }
            if (!j2.a.a(jA4, y2.f225405t)) {
                if (!j2.a.a(jA4, y2.f225406u)) {
                    if (j2.a.a(jA4, y2.f225407v)) {
                        return z1.TAB;
                    }
                    return null;
                }
                return z1Var;
            }
        }
        return z1Var2;
    }
}
