package a02;

import gl.m3;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends m3 {
    static {
        m3.initAutoDBInfo(a.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        String str = this.field_name;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.api.tag.FavTagInfo");
        str.equals(((a) obj).field_name);
        return true;
    }

    public int hashCode() {
        return a.class.hashCode();
    }
}
