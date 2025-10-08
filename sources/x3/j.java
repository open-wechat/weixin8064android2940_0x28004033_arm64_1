package x3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes11.dex */
public class j extends p {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f419682a;

    /* renamed from: b, reason: collision with root package name */
    public static final Constructor f419683b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f419684c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f419685d;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f419683b = constructor;
        f419682a = cls;
        f419684c = method2;
        f419685d = method;
    }

    public static boolean g(Object obj, ByteBuffer byteBuffer, int i16, int i17, boolean z16) {
        try {
            return ((Boolean) f419684c.invoke(obj, byteBuffer, Integer.valueOf(i16), null, Integer.valueOf(i17), Boolean.valueOf(z16))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // x3.p
    public Typeface a(Context context, w3.g gVar, Resources resources, int i16) throws IllegalAccessException, InstantiationException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f419683b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (w3.h hVar : gVar.f388704a) {
            int i17 = hVar.f388710f;
            File fileD = r.d(context);
            if (fileD == null) {
                map = null;
            } else {
                try {
                    if (r.b(fileD, resources, i17)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileD);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } finally {
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                    } else {
                        map = null;
                    }
                } finally {
                    fileD.delete();
                }
            }
            if (map == null) {
                return null;
            }
            if (!g(objNewInstance, map, hVar.f388709e, hVar.f388706b, hVar.f388707c)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance((Class<?>) f419682a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            return (Typeface) f419685d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    @Override // x3.p
    public Typeface b(Context context, CancellationSignal cancellationSignal, d4.n[] nVarArr, int i16) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        Typeface typeface;
        try {
            objNewInstance = f419683b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        t0.n nVar = new t0.n();
        for (d4.n nVar2 : nVarArr) {
            Uri uri = nVar2.f208049a;
            ByteBuffer byteBufferE = (ByteBuffer) nVar.getOrDefault(uri, null);
            if (byteBufferE == null) {
                byteBufferE = r.e(context, cancellationSignal, uri);
                nVar.put(uri, byteBufferE);
            }
            if (byteBufferE == null) {
                return null;
            }
            if (!g(objNewInstance, byteBufferE, nVar2.f208050b, nVar2.f208051c, nVar2.f208052d)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance((Class<?>) f419682a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            typeface = (Typeface) f419685d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            typeface = null;
        }
        if (typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i16);
    }
}
