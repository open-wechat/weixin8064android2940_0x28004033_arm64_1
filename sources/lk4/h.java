package lk4;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public enum h {
    HVGAME_MENU_ACTION_DEFAULT(0),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_JUMP_H5(1),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_EXIT(2),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_SHARE_TO_FRIEND(3),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_COLLECT(4),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_REFRESH(7),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_ADD_TO_DESKTOP(8),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_COMPLAINT(9),
    /* JADX INFO: Fake field, exist only in values array */
    HVGAME_MENU_ACTION_CUSTOM(10);


    /* renamed from: f, reason: collision with root package name */
    public static final EnumMap f298586f = new EnumMap(h.class);

    /* renamed from: d, reason: collision with root package name */
    public final int f298588d;

    static {
        Iterator it = EnumSet.allOf(h.class).iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            f298586f.put((EnumMap) hVar, (h) Integer.valueOf(hVar.f298588d));
        }
    }

    h(int i16) {
        this.f298588d = i16;
    }
}
