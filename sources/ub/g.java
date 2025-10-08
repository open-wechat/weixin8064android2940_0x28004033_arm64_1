package ub;

import com.tencent.mapsdk.internal.rv;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f371712a = new HashSet(Arrays.asList(Boolean.class.getName(), Character.class.getName(), Float.class.getName(), Double.class.getName(), Byte.class.getName(), Short.class.getName(), Integer.class.getName(), Long.class.getName()));

    public static String a(Object obj) throws NoSuchMethodException, SecurityException {
        j jVar = (j) obj;
        List listM = ((c) jVar).m();
        Integer num = (Integer) b(listM, "count");
        ci.b.a(num, "count");
        if (num.intValue() == 0) {
            return "";
        }
        Object objB = b(listM, "value");
        ci.b.a(objB, "value");
        boolean z16 = objB instanceof a;
        boolean z17 = true;
        if (!(z16 && ((a) objB).f371695h == q.CHAR)) {
            if (!(z16 && ((a) objB).f371695h == q.BYTE)) {
                throw new UnsupportedOperationException("Could not find char array in " + jVar);
            }
            a aVar = (a) objB;
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = a.class.getDeclaredMethod("m", cls, cls);
                declaredMethod.setAccessible(true);
                return new String((byte[]) declaredMethod.invoke(aVar, 0, num), Charset.forName(rv.f32703b));
            } catch (IllegalAccessException e16) {
                throw new RuntimeException(e16);
            } catch (NoSuchMethodException e17) {
                throw new RuntimeException(e17);
            } catch (InvocationTargetException e18) {
                throw new RuntimeException(e18);
            }
        }
        a aVar2 = (a) objB;
        Integer num2 = 0;
        Iterator it = ((ArrayList) listM).iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = false;
                break;
            }
            if (((b) it.next()).f371698a.f371711b.equals("offset")) {
                break;
            }
        }
        if (z17) {
            num2 = (Integer) b(listM, "offset");
            ci.b.a(num2, "offset");
        }
        int iIntValue = num2.intValue();
        int iIntValue2 = num.intValue();
        CharBuffer charBufferAsCharBuffer = ByteBuffer.wrap(aVar2.m(iIntValue, iIntValue2)).order(vb.a.f380736a).asCharBuffer();
        char[] cArr = new char[iIntValue2];
        charBufferAsCharBuffer.get(cArr);
        return new String(cArr);
    }

    public static Object b(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f371698a.f371711b.equals(str)) {
                return bVar.f371699b;
            }
        }
        throw new IllegalArgumentException("Field " + str + " does not exists");
    }
}
