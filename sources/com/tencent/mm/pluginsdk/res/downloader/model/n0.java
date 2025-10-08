package com.tencent.mm.pluginsdk.res.downloader.model;

import com.tencent.mm.sdk.platformtools.m2;
import gl.n9;
import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public class n0 extends n9 {
    public static final ht4.e0 N1 = n9.initAutoDBInfo(n0.class);

    @Override // gl.n9, ht4.f0
    public ht4.e0 getDBInfo() {
        return N1;
    }

    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb6 = new StringBuilder("ResDownloaderRecord {");
        try {
            for (Field field : n0.class.getSuperclass().getDeclaredFields()) {
                if (field.getName().startsWith(ht4.f0.FIELD_PREFIX)) {
                    field.setAccessible(true);
                    Object obj = field.get(this);
                    sb6.append(field.getName().replaceFirst(ht4.f0.FIELD_PREFIX, ""));
                    sb6.append(" = ");
                    sb6.append(obj);
                    sb6.append(", ");
                }
            }
        } catch (IllegalAccessException e16) {
            m2.n("MicroMsg.ResDownloaderRecord", e16, "", new Object[0]);
        }
        try {
            Field field2 = n0.class.getSuperclass().getSuperclass().getField("systemRowid");
            field2.setAccessible(true);
            sb6.append("systemRowid = ");
            sb6.append(field2.get(this));
        } catch (IllegalAccessException e17) {
            m2.n("MicroMsg.ResDownloaderRecord", e17, "", new Object[0]);
        } catch (NoSuchFieldException e18) {
            m2.n("MicroMsg.ResDownloaderRecord", e18, "", new Object[0]);
        }
        sb6.append(" }");
        return sb6.toString();
    }
}
