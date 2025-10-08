package om1;

import gl.z9;
import ht4.e0;

/* loaded from: classes4.dex */
public class l extends z9 {

    /* renamed from: v, reason: collision with root package name */
    public static final e0 f320887v = z9.initAutoDBInfo(l.class);

    public boolean equals(Object obj) {
        return (obj instanceof l) && this.field_card_id == ((l) obj).field_card_id;
    }

    @Override // gl.z9, ht4.f0
    public e0 getDBInfo() {
        return f320887v;
    }

    public int hashCode() {
        String str = this.field_card_id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
