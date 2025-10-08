package ah0;

/* loaded from: classes7.dex */
public final class b implements z {

    /* renamed from: a, reason: collision with root package name */
    public final Long[] f3253a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3254b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3255c;

    /* renamed from: d, reason: collision with root package name */
    public final a f3256d;

    public b(Long[] idKeyArray, int i16, String name, a generator) {
        kotlin.jvm.internal.o.g(idKeyArray, "idKeyArray");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(generator, "generator");
        this.f3253a = idKeyArray;
        this.f3254b = i16;
        this.f3255c = name;
        this.f3256d = generator;
    }

    @Override // ah0.z
    public void b(String key, boolean z16, w level, String str, boolean z17, boolean z18, di5.a message) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(message, "message");
        if (z16) {
            return;
        }
        e("assertTrue", key, (String) message.invoke(), z17, z18, level, str);
    }

    @Override // ah0.z
    public void c(String key, boolean z16, w level, String str, boolean z17, boolean z18, di5.a message) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(message, "message");
        if (z16) {
            e("assertFalse", key, (String) message.invoke(), z17, z18, level, str);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, boolean r22, ah0.w r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ah0.b.e(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, ah0.w, java.lang.String):void");
    }
}
