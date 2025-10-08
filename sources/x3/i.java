package x3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class i extends p {

    /* renamed from: a */
    public static Class f419677a;

    /* renamed from: b */
    public static Constructor f419678b;

    /* renamed from: c */
    public static Method f419679c;

    /* renamed from: d */
    public static Method f419680d;

    /* renamed from: e */
    public static boolean f419681e;

    public static boolean g(Object obj, String str, int i16, boolean z16) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        h();
        try {
            return ((Boolean) f419679c.invoke(obj, str, Integer.valueOf(i16), Boolean.valueOf(z16))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e16) {
            throw new RuntimeException(e16);
        }
    }

    public static void h() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f419681e) {
            return;
        }
        f419681e = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f419678b = constructor;
        f419677a = cls;
        f419679c = method2;
        f419680d = method;
    }

    @Override // x3.p
    public Typeface a(Context context, w3.g gVar, Resources resources, int i16) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        h();
        try {
            Object objNewInstance = f419678b.newInstance(new Object[0]);
            for (w3.h hVar : gVar.f388704a) {
                File fileD = r.d(context);
                if (fileD == null) {
                    return null;
                }
                try {
                    if (!r.b(fileD, resources, hVar.f388710f)) {
                        return null;
                    }
                    if (!g(objNewInstance, fileD.getPath(), hVar.f388706b, hVar.f388707c)) {
                        return null;
                    }
                    fileD.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileD.delete();
                }
            }
            h();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f419677a, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f419680d.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e16) {
                throw new RuntimeException(e16);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e17) {
            throw new RuntimeException(e17);
        }
    }

    @Override // x3.p
    public Typeface b(Context context, CancellationSignal cancellationSignal, d4.n[] nVarArr, int i16) throws IOException {
        String str;
        if (nVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(f(nVarArr, i16).f208049a, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                } catch (ErrnoException unused) {
                }
                File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                if (file != null && file.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceC = c(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceC;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
