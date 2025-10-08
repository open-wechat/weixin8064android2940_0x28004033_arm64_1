package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileDescriptor;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final a1 f268715d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e16) {
            m2.e("MicroMsg.BindSocketToNetworkApi23Ability", "reflect descriptorField fail since " + e16, null);
            return null;
        }
    }
}
