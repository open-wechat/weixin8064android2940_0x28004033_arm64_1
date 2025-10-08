package w1;

import android.view.ViewStructure;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f388282a = new c();

    public final int a(ViewStructure structure, int i16) {
        o.g(structure, "structure");
        return structure.addChildCount(i16);
    }

    public final ViewStructure b(ViewStructure structure, int i16) {
        o.g(structure, "structure");
        return structure.newChild(i16);
    }

    public final void c(ViewStructure structure, int i16, int i17, int i18, int i19, int i26, int i27) {
        o.g(structure, "structure");
        structure.setDimens(i16, i17, i18, i19, i26, i27);
    }

    public final void d(ViewStructure structure, int i16, String str, String str2, String str3) {
        o.g(structure, "structure");
        structure.setId(i16, str, str2, str3);
    }
}
