package o6;

import android.graphics.drawable.ColorDrawable;
import bm5.f0;
import bm5.m;
import coil.size.Size;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class i implements g {

    /* renamed from: a, reason: collision with root package name */
    public static final i f316769a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final e f316770b = new e(new ColorDrawable(), false);

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f316771c = new bm5.h();

    @Override // o6.g
    public boolean a(m source, String str) {
        o.g(source, "source");
        return false;
    }

    @Override // o6.g
    public Object b(l6.a aVar, m mVar, Size size, k kVar, Continuation continuation) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            mVar.e1(f316771c);
            ai5.b.a(mVar, null);
            return f316770b;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(mVar, th6);
                throw th7;
            }
        }
    }
}
