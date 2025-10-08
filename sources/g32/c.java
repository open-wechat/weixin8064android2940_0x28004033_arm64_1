package g32;

import wq4.jz;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f235382d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jz jzVar = (jz) obj;
        return "id:" + jzVar.getLong(0) + " code:" + jzVar.getLong(1);
    }
}
