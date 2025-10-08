package d55;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.ui.widget.cedit.api.MMFlexEditText;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public static final Constructor a(k kVar, String str) throws NoSuchMethodException, SecurityException {
        kVar.getClass();
        if (str == null) {
            throw new IllegalArgumentException("name is null.");
        }
        HashMap map = MMFlexEditText.f198160q;
        Object constructor = map.get(str);
        if (constructor == null) {
            constructor = Class.forName(str).getConstructor(Context.class, AttributeSet.class);
            o.f(constructor, "getConstructor(...)");
            map.put(str, constructor);
        }
        return (Constructor) constructor;
    }
}
