package oe3;

import com.tencent.mm.plugin.performance.elf.AbstractProcessChecker;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class i {

    /* renamed from: a */
    public static final HashMap f319187a = new HashMap();

    public static AbstractProcessChecker a(Class cls) {
        HashMap map = f319187a;
        if (map.containsKey(cls)) {
            return (AbstractProcessChecker) map.get(cls);
        }
        try {
            AbstractProcessChecker abstractProcessChecker = (AbstractProcessChecker) cls.newInstance();
            map.put(cls, abstractProcessChecker);
            return abstractProcessChecker;
        } catch (IllegalAccessException | InstantiationException unused) {
            return null;
        }
    }
}
