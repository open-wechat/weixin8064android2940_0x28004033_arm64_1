package q32;

import java.util.ArrayList;
import kotlin.jvm.internal.o;
import o32.g;
import ph5.c0;

/* loaded from: classes6.dex */
public final class a extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, String _title, String _keyName) {
        super(Boolean.valueOf(z16), _title);
        o.g(_title, "_title");
        o.g(_keyName, "_keyName");
        a(_keyName, new ArrayList(c0.i(Boolean.FALSE, Boolean.TRUE)), new ArrayList(c0.i("false", "true")));
    }
}
