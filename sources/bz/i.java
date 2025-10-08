package bz;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import nt0.y7;

/* loaded from: classes.dex */
public final class i implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f18673a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f18674b = new HashMap();

    public i() {
        m2.j("EcsGetContactHelper", "init EcsGetContactHelper", null);
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            m2.e("EcsGetContactHelper", "getContactCallBack return a empty username", null);
            return;
        }
        HashMap map = f18673a;
        HashMap map2 = f18674b;
        if (z16) {
            di5.l lVar = (di5.l) map2.get(str);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            map.remove(str);
            return;
        }
        m2.s("EcsGetContactHelper", "getContactCallBack failed.", null);
        Integer num = (Integer) map.get(str);
        if (num == null) {
            num = 0;
        }
        map.put(str, Integer.valueOf(num.intValue() + 1));
        di5.l lVar2 = (di5.l) map2.get(str);
        if (lVar2 != null) {
            lVar2.invoke(Boolean.FALSE);
        }
    }
}
