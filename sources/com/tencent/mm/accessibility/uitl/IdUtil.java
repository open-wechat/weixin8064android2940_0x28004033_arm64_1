package com.tencent.mm.accessibility.uitl;

import com.tencent.mm.R;
import com.tencent.mm.accessibility.type.IdType;
import com.tencent.mm.sdk.platformtools.a3;
import gl.d4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/accessibility/uitl/IdUtil;", "", "()V", "ID_MASK", "", "LAYOUT_ID_MASK", "STRING_MASK", "nameCache", "", "", "getName", d4.COL_ID, "getType", "Lcom/tencent/mm/accessibility/type/IdType;", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class IdUtil {
    private static final int ID_MASK = 2131296256;
    private static final int LAYOUT_ID_MASK = 2131492864;
    private static final int STRING_MASK = 2131755008;
    public static final IdUtil INSTANCE = new IdUtil();
    private static final Map<Integer, String> nameCache = new LinkedHashMap();
    public static final int $stable = 8;

    private IdUtil() {
    }

    public final String getName(int id6) {
        try {
            Map<Integer, String> map = nameCache;
            Integer numValueOf = Integer.valueOf(id6);
            String resourceName = map.get(numValueOf);
            if (resourceName == null) {
                resourceName = a3.f181960a.getResources().getResourceName(id6);
                o.f(resourceName, "getResourceName(...)");
                map.put(numValueOf, resourceName);
            }
            return resourceName;
        } catch (Throwable unused) {
            nameCache.put(Integer.valueOf(id6), "unknow Resource");
            return "unknow Resource";
        }
    }

    public final IdType getType(int id6) {
        return (id6 & R.layout.f43931a) == R.layout.f43931a ? IdType.Layout : (id6 & R.id.f38987b) == R.id.f38987b ? IdType.Id : (id6 & R.string.f45673a) == R.string.f45673a ? IdType.String : IdType.Unknow;
    }
}
