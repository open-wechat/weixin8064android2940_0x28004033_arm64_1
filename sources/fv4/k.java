package fv4;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public abstract class k {

    /* renamed from: a */
    public static volatile h f233880a;

    /* renamed from: b */
    public static LongSparseArray[] f233881b;

    /* renamed from: c */
    public static LongSparseArray f233882c;

    /* renamed from: d */
    public static j f233883d;

    /* renamed from: e */
    public static j f233884e;

    /* renamed from: f */
    public static LongSparseArray f233885f;

    /* renamed from: g */
    public static f f233886g;

    /* renamed from: h */
    public static Application f233887h;

    /* renamed from: i */
    public static Resources f233888i;

    /* renamed from: j */
    public static String f233889j;

    /* renamed from: k */
    public static Class f233890k;

    /* renamed from: l */
    public static volatile boolean f233891l;

    /* renamed from: m */
    public static final Map f233892m = new HashMap();

    /* renamed from: n */
    public static final ThreadLocal f233893n = new ThreadLocal();

    /* renamed from: o */
    public static final boolean f233894o = "xiaomi".equalsIgnoreCase(Build.BRAND);

    /* renamed from: p */
    public static final byte[] f233895p = new byte[0];

    /* renamed from: q */
    public static TypedValue f233896q = new TypedValue();

    /* renamed from: r */
    public static Method f233897r = null;

    /* renamed from: s */
    public static Method f233898s = null;

    public static g a(long j16, i iVar) {
        LongSparseArray longSparseArray;
        TypedValue typedValue;
        g gVar;
        try {
            longSparseArray = f233885f;
        } catch (Throwable th6) {
            gv4.d.c("MicroMsg.SVGResourceLoader", th6, "", new Object[0]);
            return null;
        }
        if (longSparseArray == null || longSparseArray.indexOfKey(j16) < 0) {
            byte[] bArr = f233895p;
            synchronized (bArr) {
                typedValue = f233896q;
                if (typedValue != null) {
                    f233896q = null;
                } else {
                    typedValue = null;
                }
            }
            if (typedValue == null) {
                typedValue = new TypedValue();
            }
            try {
                iVar.f233877c.getValue(iVar.f233875a, typedValue, true);
                long j17 = typedValue.assetCookie << 32;
                int i16 = typedValue.data;
                if (j16 == (j17 | i16)) {
                    synchronized (bArr) {
                        if (f233896q == null) {
                            f233896q = typedValue;
                        }
                    }
                    return null;
                }
                synchronized (bArr) {
                    if (f233896q == null) {
                        f233896q = typedValue;
                    }
                }
                Object[] objArr = {Integer.valueOf(iVar.f233875a), Long.valueOf(j16), Integer.valueOf(i16)};
                if (gv4.d.f256425a != null) {
                    m2.s("MicroMsg.SVGResourceLoader", "Found a res need justify, %s %s %s", objArr);
                }
                if (f233886g == null) {
                    f233886g = new f();
                }
                String strA = f233886g.a(f233888i.getAssets(), j16);
                if (strA == null) {
                    return null;
                }
                if (strA.endsWith(".svg")) {
                    String strSubstring = strA.substring(strA.lastIndexOf("/") + 1, strA.lastIndexOf("."));
                    int identifier = iVar.f233877c.getIdentifier(strSubstring, ShareConstants.DEXMODE_RAW, f233887h.getPackageName());
                    if (identifier == 0) {
                        gv4.d.b("MicroMsg.SVGResourceLoader", "Justified SVG failed, %s %s %s", Integer.valueOf(identifier), Long.valueOf(j16), strSubstring);
                        return null;
                    }
                    if (f233885f == null) {
                        f233885f = new LongSparseArray();
                    }
                    g gVar2 = new g(new i(identifier, iVar.f233877c, j16, i16), false);
                    gv4.d.b("MicroMsg.SVGResourceLoader", "Justified SVG done, %s %s %s", Integer.valueOf(identifier), Long.valueOf(j16), strSubstring);
                    f233885f.put(j16, gVar2);
                    return gVar2;
                }
                gv4.d.b("MicroMsg.SVGResourceLoader", "Found a res not SVG, %s %s", Long.valueOf(j16), strA);
                gVar = new g(null, true);
            } catch (Throwable th7) {
                synchronized (f233895p) {
                    if (f233896q == null) {
                        f233896q = typedValue;
                    }
                    throw th7;
                }
            }
            gv4.d.c("MicroMsg.SVGResourceLoader", th6, "", new Object[0]);
            return null;
        }
        gVar = (g) f233885f.get(j16);
        return gVar;
    }

    public static void b(Application application, Resources resources, int i16, TypedValue typedValue) throws Resources.NotFoundException {
        if (i16 == 0) {
            gv4.d.a("MicroMsg.SVGResourceLoader", "preloadDrawable Why this id is %d. TypedValue %s", Integer.valueOf(i16), typedValue);
            gv4.d.b("MicroMsg.SVGResourceLoader", Log.getStackTraceString(new Throwable()), new Object[0]);
        }
        resources.getValue(i16, typedValue, true);
        long j16 = (typedValue.assetCookie << 32) | typedValue.data;
        i iVar = new i(i16, application.getResources(), j16, typedValue.data);
        synchronized (f233882c) {
            f233882c.put(j16, iVar);
        }
    }

    public static void c(Context context, Object obj) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Field declaredField;
        if (obj == null) {
            throw new IllegalArgumentException("obj cannot be null");
        }
        Class<?> superclass = obj.getClass();
        while (true) {
            if (superclass == null) {
                declaredField = null;
                break;
            }
            try {
                declaredField = superclass.getDeclaredField("sPreloadedDrawables");
                declaredField.setAccessible(true);
                break;
            } catch (Exception unused) {
            } finally {
                superclass.getSuperclass();
            }
        }
        if (declaredField == null) {
            throw new NoSuchFieldException();
        }
        try {
            Object obj2 = declaredField.get(obj);
            if (obj2 == null) {
                gv4.d.a("MicroMsg.SVGResourceLoader", "mResourcePreloadDrawable is null!! OMG!!!", new Object[0]);
                return;
            }
            if (obj2 instanceof LongSparseArray[]) {
                LongSparseArray[] longSparseArrayArr = (LongSparseArray[]) obj2;
                f233881b = longSparseArrayArr;
                LongSparseArray longSparseArray = longSparseArrayArr[0];
                for (int i16 = 0; i16 < f233881b[0].size(); i16++) {
                    long jKeyAt = f233881b[0].keyAt(i16);
                    f233883d.put(jKeyAt, (Drawable.ConstantState) f233881b[0].get(jKeyAt));
                }
                for (int i17 = 0; i17 < f233881b[1].size(); i17++) {
                    long jKeyAt2 = f233881b[1].keyAt(i17);
                    f233884e.put(jKeyAt2, (Drawable.ConstantState) f233881b[1].get(jKeyAt2));
                }
                LongSparseArray[] longSparseArrayArr2 = f233881b;
                longSparseArrayArr2[0] = f233883d;
                longSparseArrayArr2[1] = f233884e;
                return;
            }
            if (!(obj2 instanceof LongSparseArray)) {
                gv4.d.a("MicroMsg.SVGResourceLoader", "mResourcePreloadDrawable is others!! OMG!", new Object[0]);
                return;
            }
            gv4.a aVar = new gv4.a(context.getResources(), "sPreloadedDrawables", null);
            LongSparseArray longSparseArray2 = (LongSparseArray) aVar.a();
            for (int i18 = 0; i18 < longSparseArray2.size(); i18++) {
                long jKeyAt3 = longSparseArray2.keyAt(i18);
                f233883d.put(jKeyAt3, (Drawable.ConstantState) longSparseArray2.get(jKeyAt3));
            }
            j jVar = f233883d;
            aVar.b();
            Field field = aVar.f256420d;
            if (field == null) {
                throw new NoSuchFieldException();
            }
            field.set(aVar.f256417a, jVar);
            if (aVar.a() == null) {
                gv4.d.a("MicroMsg.SVGResourceLoader", "resourcePreloadDrawable is null!! OMG!!", new Object[0]);
            }
        } catch (ClassCastException unused2) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public static h d(Application application, Resources resources) {
        if (f233880a == null) {
            synchronized (k.class) {
                if (f233880a == null) {
                    f233880a = new h(a.f233846d, application, resources);
                }
            }
        }
        return f233880a;
    }

    public static void e(Application application, String str) {
        f233889j = str;
        a.f233845c = str;
        float f16 = application.getResources().getDisplayMetrics().density;
        if (a.f233849g == null) {
            a.f233849g = Float.valueOf(f16 / 3.0f);
        }
        a.f233849g.floatValue();
        if (a.f233850h == null) {
            a.f233850h = Float.valueOf(f16 / 1.0f);
        }
        a.f233850h.floatValue();
        m2.j("MicroMsg.SVGCompat", "initDensity -> %s", Float.valueOf(f16));
        gv4.b.f256421a = str;
        f233887h = application;
        j(application);
    }

    public static Drawable f(Resources resources, int i16) throws XmlPullParserException, Resources.NotFoundException, NoSuchMethodException, IOException, SecurityException {
        Drawable drawableCreateFromResourceStream;
        TypedValue typedValue = new TypedValue();
        resources.getValue(i16, typedValue, true);
        int i17 = typedValue.type;
        ColorDrawable colorDrawable = i17 >= 28 && i17 <= 31 ? new ColorDrawable(typedValue.data) : null;
        if (f233897r == null) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = Resources.class.getDeclaredMethod("loadXmlResourceParser", String.class, cls, cls, String.class);
                f233897r = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e16) {
                m2.n("MicroMsg.SVGResourceLoader", e16, "", new Object[0]);
                m2.n("MicroMsg.SVGResourceLoader", e16, "", new Object[0]);
                return null;
            }
        }
        if (f233898s == null) {
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod2 = AssetManager.class.getDeclaredMethod("openNonAsset", cls2, String.class, cls2);
                f233898s = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException e17) {
                m2.n("MicroMsg.SVGResourceLoader", e17, "", new Object[0]);
                m2.n("MicroMsg.SVGResourceLoader", e17, "", new Object[0]);
                return null;
            }
        }
        if (colorDrawable != null) {
            return colorDrawable;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource is not a Drawable (color or path): " + typedValue);
        }
        String string = charSequence.toString();
        if (string.endsWith(".xml")) {
            try {
                XmlResourceParser xmlResourceParser = (XmlResourceParser) f233897r.invoke(resources, string, Integer.valueOf(i16), Integer.valueOf(typedValue.assetCookie), "drawable");
                drawableCreateFromResourceStream = Drawable.createFromXml(resources, xmlResourceParser);
                xmlResourceParser.close();
            } catch (Exception e18) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("File " + string + " from drawable resource ID #0x" + Integer.toHexString(i16));
                notFoundException.initCause(e18);
                throw notFoundException;
            }
        } else {
            try {
                InputStream inputStream = (InputStream) f233898s.invoke(resources.getAssets(), Integer.valueOf(typedValue.assetCookie), string, 2);
                drawableCreateFromResourceStream = Drawable.createFromResourceStream(resources, typedValue, inputStream, string, null);
                inputStream.close();
            } catch (Exception e19) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("File " + string + " from drawable resource ID #0x" + Integer.toHexString(i16));
                notFoundException2.initCause(e19);
                throw notFoundException2;
            }
        }
        return drawableCreateFromResourceStream;
    }

    public static void g(Application application, Resources resources, Class cls) {
        f233887h = application;
        f233888i = resources;
        if (cls == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((e) cls.newInstance()).load(d(application, f233888i));
            gv4.d.b("MicroMsg.SVGResourceLoader", "SVGCode wrapper size %s, spent %s", Integer.valueOf(d(application, f233888i).f233874d.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Resources.NotFoundException e16) {
            gv4.d.c("MicroMsg.SVGResourceLoader", e16, "We found one NotFoundException.", new Object[0]);
        }
    }

    public static void h(Application application, Resources resources) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Class<?> cls = f233890k;
        if (cls == null) {
            try {
                cls = Class.forName(f233889j + ".R$raw");
            } catch (ClassNotFoundException unused) {
                Object objA = gv4.b.a("WxSVGRawClass");
                cls = objA != null ? (Class) objA : null;
                if (cls == null) {
                    cls = null;
                }
            }
        }
        if (cls == null) {
            gv4.d.a("MicroMsg.SVGResourceLoader", "Raw class is null!", new Object[0]);
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        h hVarD = d(application, resources);
        try {
            a aVar = new a();
            for (Field field : declaredFields) {
                int i16 = field.getInt(null);
                if (aVar.g(application.getResources(), i16)) {
                    b(hVarD.f233871a, hVarD.f233872b, i16, hVarD.f233873c);
                }
            }
        } catch (IllegalAccessException | IllegalArgumentException unused2) {
        }
    }

    public static boolean i(Application application, Resources resources) throws ClassNotFoundException {
        String str = f233889j + ".svg.SVGPreload";
        try {
            gv4.d.b("MicroMsg.SVGResourceLoader", "try to load SVGPreload", new Object[0]);
            Class<?> cls = Class.forName(str);
            long jNanoTime = System.nanoTime();
            g(application, resources, cls);
            gv4.d.b("MicroMsg.SVGResourceLoader", "load SVGPreload spent %s", Long.valueOf((System.nanoTime() - jNanoTime) / 1000));
            return true;
        } catch (ClassNotFoundException unused) {
            gv4.d.a("MicroMsg.SVGResourceLoader", "ClassNotFoundException %s. Go fallback logic.", str);
            return false;
        } catch (IllegalAccessException e16) {
            gv4.d.a("MicroMsg.SVGResourceLoader", "IllegalAccessException %s", str);
            gv4.d.c("MicroMsg.SVGResourceLoader", e16, "", new Object[0]);
            return false;
        } catch (InstantiationException e17) {
            gv4.d.c("MicroMsg.SVGResourceLoader", e17, "", new Object[0]);
            gv4.d.a("MicroMsg.SVGResourceLoader", "InstantiationException %s", str);
            return false;
        }
    }

    public static void j(Context context) {
        if (f233883d == null) {
            try {
                f233882c = new LongSparseArray();
                j jVar = new j();
                f233883d = jVar;
                jVar.f233879d = f233882c;
                j jVar2 = new j();
                f233884e = jVar2;
                jVar2.f233879d = f233882c;
                gv4.a aVar = new gv4.a(context.getResources(), "mResourcesImpl", null);
                aVar.b();
                c(context, aVar.f256420d != null ? aVar.a() : context.getResources());
                gv4.d.b("MicroMsg.SVGResourceLoader", "SVG this resources %s", context.getResources());
            } catch (IllegalAccessException e16) {
                gv4.d.c("MicroMsg.SVGResourceLoader", e16, "Call reflectPreloadCache failed. Reason : IllegalAccessException.", new Object[0]);
            } catch (IllegalArgumentException e17) {
                gv4.d.c("MicroMsg.SVGResourceLoader", e17, "Call reflectPreloadCache failed. Reason : IllegalArgumentException.", new Object[0]);
            } catch (NoSuchFieldException e18) {
                gv4.d.c("MicroMsg.SVGResourceLoader", e18, "Call reflectPreloadCache failed. Reason : NoSuchFieldException.", new Object[0]);
            }
        }
    }
}
