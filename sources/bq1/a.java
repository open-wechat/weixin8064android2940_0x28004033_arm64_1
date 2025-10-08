package bq1;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public abstract class a {
    public static void a(Field field) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = Field.class.getDeclaredField("accessFlags");
            declaredField.setAccessible(true);
            declaredField.setInt(field, field.getModifiers() & (-17));
        } catch (Exception e16) {
            m2.e("MicroMsg.HookUtils", e16.getMessage(), null);
        }
    }
}
