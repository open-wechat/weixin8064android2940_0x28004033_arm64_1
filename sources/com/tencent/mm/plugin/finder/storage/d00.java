package com.tencent.mm.plugin.finder.storage;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class d00 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final d00 f119507d = new d00();

    public d00() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int iIntValue = ((Number) obj).intValue();
        try {
            Class<?> cls = Class.forName("com.tencent.mm.uitool.UITool");
            Object obj3 = cls.getDeclaredField("INSTANCE").get(cls);
            if (iIntValue > 0) {
                cls.getDeclaredMethod("setEnabled", Integer.TYPE).invoke(obj3, Integer.valueOf(iIntValue));
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.UIToolCommon", "enable UIToolCommon", new Object[0]);
                t55.b.f361674b = true;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LOCAL_UITOOL_ENABLE_INT_SYNC, Integer.valueOf(iIntValue));
            } else {
                cls.getDeclaredMethod("setDisabled", new Class[0]).invoke(obj3, new Object[0]);
                t55.b.f361674b = false;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LOCAL_UITOOL_ENABLE_INT_SYNC, 0);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderConfig", e16, "fail to enable uitool", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
