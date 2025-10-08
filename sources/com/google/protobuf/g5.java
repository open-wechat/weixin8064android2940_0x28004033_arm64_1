package com.google.protobuf;

/* loaded from: classes14.dex */
public class g5 implements m8 {

    /* renamed from: a, reason: collision with root package name */
    public static final g5 f26750a = new g5();

    @Override // com.google.protobuf.m8
    public l8 a(Class cls) {
        if (!n5.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (l8) n5.getDefaultInstance(cls.asSubclass(n5.class)).buildMessageInfo();
        } catch (Exception e16) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e16);
        }
    }

    @Override // com.google.protobuf.m8
    public boolean b(Class cls) {
        return n5.class.isAssignableFrom(cls);
    }
}
