package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: classes11.dex */
public class t extends gl.n0 {
    public static final ht4.e0 E = gl.n0.initAutoDBInfo(t.class);

    static {
        if (vs4.c.a()) {
            boolean z16 = false;
            int i16 = 0;
            for (Field field : q.class.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.getName().equals("_hellAccFlag_")) {
                    i16++;
                }
            }
            if (i16 > 212) {
                m2.e("MicroMsg.AppMessage", "AppMessage.Content should not add new field!!! (%d) is over the limit(%d)!!!", Integer.valueOf(i16), 212);
            } else {
                m2.j("MicroMsg.AppMessage", "AppMessage.Content nonStaticFieldCount: %d", Integer.valueOf(i16));
                z16 = true;
            }
            nh5.a.g(null, z16);
        }
    }

    @Override // gl.n0, ht4.f0
    public ht4.e0 getDBInfo() {
        return E;
    }
}
