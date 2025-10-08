package ux1;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.List;

/* loaded from: classes9.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final Field f376711a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f376712b;

    /* renamed from: c, reason: collision with root package name */
    public final Field f376713c;

    /* renamed from: d, reason: collision with root package name */
    public final Field f376714d;

    /* renamed from: e, reason: collision with root package name */
    public final Field f376715e;

    public e0() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = IResponse.class.getDeclaredField("incrementList");
            kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
            this.f376711a = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = IResponse.class.getDeclaredField("lastBuffer");
            kotlin.jvm.internal.o.f(declaredField2, "getDeclaredField(...)");
            this.f376712b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = IResponse.class.getDeclaredField("pullType");
            kotlin.jvm.internal.o.f(declaredField3, "getDeclaredField(...)");
            this.f376713c = declaredField3;
            declaredField3.setAccessible(true);
            Field declaredField4 = IResponse.class.getDeclaredField("hasMore");
            kotlin.jvm.internal.o.f(declaredField4, "getDeclaredField(...)");
            this.f376714d = declaredField4;
            declaredField4.setAccessible(true);
            Field declaredField5 = IResponse.class.getDeclaredField("isNeedClear");
            kotlin.jvm.internal.o.f(declaredField5, "getDeclaredField(...)");
            this.f376715e = declaredField5;
            declaredField5.setAccessible(true);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.RefreshLoadMoreCallback", e16, "init crash: " + e16.getMessage(), new Object[0]);
        }
    }

    public final c0 a(Object[] args) throws IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(args, "args");
        Object obj = args[0];
        try {
            Field field = this.f376711a;
            if (field == null) {
                kotlin.jvm.internal.o.o("incrementList_Field");
                throw null;
            }
            Object obj2 = field.get(obj);
            List list = obj2 instanceof List ? (List) obj2 : null;
            Field field2 = this.f376712b;
            if (field2 == null) {
                kotlin.jvm.internal.o.o("lastBuffer_Field");
                throw null;
            }
            Object obj3 = field2.get(obj);
            com.tencent.mm.protobuf.g gVar = obj3 == null ? null : (com.tencent.mm.protobuf.g) obj3;
            Field field3 = this.f376713c;
            if (field3 == null) {
                kotlin.jvm.internal.o.o("pullType_Field");
                throw null;
            }
            Object obj4 = field3.get(obj);
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj4).intValue();
            Field field4 = this.f376714d;
            if (field4 == null) {
                kotlin.jvm.internal.o.o("hasMore_Field");
                throw null;
            }
            Object obj5 = field4.get(obj);
            kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            Field field5 = this.f376715e;
            if (field5 == null) {
                kotlin.jvm.internal.o.o("isNeedClear_Field");
                throw null;
            }
            Object obj6 = field5.get(obj);
            kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            return new c0(list, gVar, iIntValue, zBooleanValue, ((Boolean) obj6).booleanValue());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.RefreshLoadMoreCallback", e16, "getArgsOnFetchDone crash: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }
}
