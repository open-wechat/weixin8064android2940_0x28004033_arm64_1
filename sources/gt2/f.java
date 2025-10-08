package gt2;

import android.provider.MediaStore;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f255781d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return MediaStore.Files.getContentUri("external");
    }
}
