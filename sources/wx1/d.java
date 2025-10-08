package wx1;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final n f417865a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f417866b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f417867c;

    /* renamed from: d, reason: collision with root package name */
    public final Field f417868d;

    /* renamed from: e, reason: collision with root package name */
    public final c f417869e;

    public d(n flowStatistics) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        o.g(flowStatistics, "flowStatistics");
        this.f417865a = flowStatistics;
        try {
            Field declaredField = BaseFinderFeed.class.getDeclaredField("feedObject");
            o.f(declaredField, "getDeclaredField(...)");
            this.f417866b = declaredField;
            declaredField.setAccessible(true);
            o30 o30Var = FinderItem.Companion;
            Method declaredMethod = FinderItem.class.getDeclaredMethod("getFinderObject", new Class[0]);
            o.f(declaredMethod, "getDeclaredMethod(...)");
            this.f417867c = declaredMethod;
            declaredMethod.setAccessible(true);
            Field declaredField2 = FinderObject.class.getDeclaredField(d4.COL_ID);
            o.f(declaredField2, "getDeclaredField(...)");
            this.f417868d = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FinderClickStatistics", e16, "init crash: " + e16.getMessage(), new Object[0]);
        }
        this.f417869e = new c(this);
    }

    public static final m a(d dVar, int i16, Map map) {
        dVar.getClass();
        if (i16 < 0) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((m) entry.getValue()).f417922p == i16) {
                return (m) entry.getValue();
            }
        }
        return null;
    }
}
