package r75;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f343059d = new o1();

    public o1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        c0 it = (c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object objNewInstance = Class.forName(it.f343015a).getConstructor(Context.class, AttributeSet.class).newInstance(a3.f181960a, q0.f343066d);
        if (objNewInstance instanceof View) {
            return (View) objNewInstance;
        }
        return null;
    }
}
