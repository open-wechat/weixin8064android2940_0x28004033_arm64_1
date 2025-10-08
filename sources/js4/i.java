package js4;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Picture;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s9;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import qp4.l1;
import qp4.m1;
import r75.i1;
import r75.p0;
import r75.q0;
import r75.z;

/* loaded from: classes11.dex */
public class i extends Resources {

    /* renamed from: f */
    public static Method f284040f;

    /* renamed from: g */
    public static Method f284041g;

    /* renamed from: a */
    public final r f284042a;

    /* renamed from: b */
    public final o f284043b;

    /* renamed from: c */
    public final Resources f284044c;

    /* renamed from: d */
    public final boolean f284045d;

    /* renamed from: e */
    public final e f284046e;

    public i(Resources resources, r rVar, o oVar) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f284042a = rVar;
        if (resources instanceof i) {
            this.f284044c = ((i) resources).f284044c;
        } else {
            this.f284044c = resources;
        }
        this.f284043b = oVar;
        c();
        b();
    }

    public static Resources d(Resources resources, Context context, r rVar, boolean z16) {
        Resources resources2;
        o oVar = new o();
        if (resources instanceof i) {
            resources = ((i) resources).f284044c;
        }
        if (z16) {
            return new i(resources, rVar, oVar);
        }
        if (oj.I()) {
            resources2 = resources;
        } else {
            Configuration configuration = new Configuration();
            configuration.uiMode |= oj.C() ? 32 : 16;
            resources2 = context.createConfigurationContext(configuration).getResources();
            resources2.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
        }
        return new i(resources2, rVar, oVar, new e(resources.getDisplayMetrics()));
    }

    public static Resources e(Resources resources, Context context, boolean z16) {
        List list = r.f284058a;
        return d(resources, context, r.g(context, k2.n(context.getSharedPreferences(a3.e(), 0), context)), z16);
    }

    public static Drawable g(Resources resources, int i16) throws XmlPullParserException, Resources.NotFoundException, NoSuchMethodException, IOException, SecurityException {
        Drawable drawableCreateFromResourceStream;
        TypedValue typedValue = new TypedValue();
        resources.getValue(i16, typedValue, true);
        int i17 = typedValue.type;
        ColorDrawable colorDrawable = i17 >= 28 && i17 <= 31 ? new ColorDrawable(typedValue.data) : null;
        if (f284040f == null) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = Resources.class.getDeclaredMethod("loadXmlResourceParser", String.class, cls, cls, String.class);
                f284040f = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e16) {
                m2.n("MicroMsg.MMResources", e16, "", new Object[0]);
                m2.n("MicroMsg.MMResources", e16, "", new Object[0]);
                return null;
            }
        }
        if (f284041g == null) {
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod2 = AssetManager.class.getDeclaredMethod("openNonAsset", cls2, String.class, cls2);
                f284041g = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException e17) {
                m2.n("MicroMsg.MMResources", e17, "", new Object[0]);
                m2.n("MicroMsg.MMResources", e17, "", new Object[0]);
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
                XmlResourceParser xmlResourceParser = (XmlResourceParser) f284040f.invoke(resources, string, Integer.valueOf(i16), Integer.valueOf(typedValue.assetCookie), "drawable");
                drawableCreateFromResourceStream = Drawable.createFromXml(resources, xmlResourceParser);
                xmlResourceParser.close();
            } catch (Exception e18) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("File " + string + " from drawable resource ID #0x" + Integer.toHexString(i16));
                notFoundException.initCause(e18);
                throw notFoundException;
            }
        } else {
            try {
                InputStream inputStream = (InputStream) f284041g.invoke(resources.getAssets(), Integer.valueOf(typedValue.assetCookie), string, 2);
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

    public static Drawable h(Resources resources, int i16) throws Resources.NotFoundException {
        if (resources == null) {
            fv4.h hVar = fv4.k.f233880a;
            return null;
        }
        ThreadLocal threadLocal = fv4.k.f233893n;
        threadLocal.set(Boolean.TRUE);
        Drawable drawable = resources.getDrawable(i16);
        threadLocal.set(Boolean.FALSE);
        return drawable;
    }

    public final Drawable a(Drawable drawable, int i16) {
        if (drawable != null) {
            return drawable;
        }
        m2.o("MicroMsg.MMResources", "Notice!!! drawable == null!!!", new Object[0]);
        try {
            if (this.f284043b.f284054a.g(this, i16)) {
                m2.e("MicroMsg.MMResources", "resources name = %s, this resource %s", getResourceName(i16), this);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMResources", e16, "critical error", new Object[0]);
        }
        return new fv4.d(new Picture(), 0);
    }

    public final void b() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        AssetManager assets = getAssets();
        xn.b bVar = new xn.b(assets, "mThemeCookies", null);
        try {
            bVar.b();
            if (bVar.f425451d != null) {
                h hVar = new h();
                bVar.b();
                Field field = bVar.f425451d;
                if (field == null) {
                    throw new NoSuchFieldException();
                }
                field.set(assets, hVar);
            }
        } catch (IllegalAccessException e16) {
            m2.n("MicroMsg.MMResources", e16, "", new Object[0]);
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.MMResources", e17, "", new Object[0]);
        } catch (NoSuchFieldException e18) {
            m2.n("MicroMsg.MMResources", e18, "", new Object[0]);
        }
    }

    public final void c() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            Class<?> cls = Class.forName("android.content.res.MiuiResources");
            m2.j("MicroMsg.MMResources", "sMiuiThemeEnabled false", null);
            Field declaredField = cls.getDeclaredField("sMiuiThemeEnabled");
            if (declaredField == null) {
                m2.e("MicroMsg.MMResources", "some thing wrong. %s %s", cls, declaredField);
            } else {
                declaredField.setAccessible(true);
                declaredField.set(null, Boolean.FALSE);
            }
        } catch (ClassNotFoundException unused) {
            m2.j("MicroMsg.MMResources", "sMiuiThemeEnabled ClassNotFoundException", null);
        } catch (IllegalAccessException unused2) {
            m2.j("MicroMsg.MMResources", "sMiuiThemeEnabled IllegalAccessException", null);
        } catch (IllegalArgumentException unused3) {
            m2.j("MicroMsg.MMResources", "sMiuiThemeEnabled IllegalArgumentException", null);
        } catch (NoSuchFieldException unused4) {
            m2.j("MicroMsg.MMResources", "sMiuiThemeEnabled NoSuchFieldException", null);
        }
    }

    public final boolean f() {
        r rVar = this.f284042a;
        if (rVar == null) {
            return false;
        }
        rVar.getClass();
        return true;
    }

    @Override // android.content.res.Resources
    public int getColor(int i16) {
        ok.f196328b = fp.b.a();
        boolean zQ = a3.q();
        Resources resources = this.f284044c;
        return (zQ && fp.b.a()) ? resources.getColor(i16) == resources.getColor(R.color.FG_0) ? resources.getColor(R.color.FG_0_CARE) : i16 == R.color.FG_0_5 ? resources.getColor(R.color.FG_0_5_CARE) : resources.getColor(i16) == resources.getColor(R.color.FG_1) ? resources.getColor(R.color.FG_1_CARE) : resources.getColor(i16) == resources.getColor(R.color.FG_2) ? resources.getColor(R.color.FG_2_CARE) : i16 == R.color.UN_BW_0_Alpha_0_9 ? resources.getColor(R.color.ag) : (resources.getColor(i16) == resources.getColor(R.color.m) || resources.getColor(i16) == resources.getColor(R.color.Brand_90)) ? resources.getColor(R.color.Brand_100_CARE) : resources.getColor(i16) == resources.getColor(R.color.ac) ? resources.getColor(R.color.Red_100_CARE) : resources.getColor(i16) == resources.getColor(R.color.Brand_BG_100) ? resources.getColor(R.color.Brand_BG_100_CARE) : resources.getColor(i16) == resources.getColor(R.color.Yellow_BG_100) ? resources.getColor(R.color.Yellow_BG_100_CARE) : resources.getColor(i16) == resources.getColor(R.color.a7) ? resources.getColor(R.color.Orange_100_CARE) : resources.getColor(i16) == resources.getColor(R.color.ao) ? resources.getColor(R.color.Yellow_100_CARE) : resources.getColor(i16) : resources.getColor(i16);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i16) {
        if (!a3.q() || !fp.b.a()) {
            return super.getColorStateList(i16);
        }
        int defaultColor = super.getColorStateList(i16).getDefaultColor();
        Resources resources = this.f284044c;
        return defaultColor == resources.getColor(R.color.FG_0) ? super.getColorStateList(R.color.FG_0_CARE) : i16 == R.color.FG_0_5 ? super.getColorStateList(R.color.FG_0_5_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.FG_1) ? super.getColorStateList(R.color.FG_1_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.FG_2) ? super.getColorStateList(R.color.FG_2_CARE) : i16 == R.color.UN_BW_0_Alpha_0_9 ? super.getColorStateList(R.color.ag) : (super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.m) || super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.Brand_90)) ? super.getColorStateList(R.color.Brand_100_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.ac) ? super.getColorStateList(R.color.Red_100_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.Brand_BG_100) ? super.getColorStateList(R.color.Brand_BG_100_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.Yellow_BG_100) ? super.getColorStateList(R.color.Yellow_BG_100_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.a7) ? super.getColorStateList(R.color.Orange_100_CARE) : super.getColorStateList(i16).getDefaultColor() == resources.getColor(R.color.ao) ? super.getColorStateList(R.color.Yellow_100_CARE) : super.getColorStateList(i16);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        e eVar = this.f284046e;
        return eVar != null ? eVar.e() : this.f284044c.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17) {
        if (i16 != 0) {
            Drawable drawableE = this.f284043b.f284054a.g(this, i16) ? fv4.a.e(this, i16, 0.0f) : null;
            if (drawableE != null) {
                return drawableE;
            }
        }
        return a(super.getDrawableForDensity(i16, i17), i16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i16) {
        ad.f185547f = i16;
        return super.getLayout(i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17) {
        String strE;
        boolean z16 = this.f284045d;
        Resources resources = this.f284044c;
        if (!z16) {
            return (!f() || (strE = this.f284042a.e(i16, i17)) == null) ? s9.e(resources.getQuantityString(i16, i17)) : s9.e(strE.toString());
        }
        try {
            return s9.e(resources.getResourceEntryName(i16));
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i16, int i17) {
        String strE;
        boolean z16 = this.f284045d;
        Resources resources = this.f284044c;
        if (!z16) {
            return (!f() || (strE = this.f284042a.e(i16, i17)) == null) ? s9.e(resources.getQuantityString(i16, i17)) : s9.e(strE.toString());
        }
        try {
            return s9.e(resources.getResourceEntryName(i16));
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i16) throws Resources.NotFoundException {
        String strF;
        boolean z16 = this.f284045d;
        Resources resources = this.f284044c;
        if (z16) {
            try {
                return s9.e(resources.getResourceEntryName(i16));
            } catch (Exception unused) {
                return "";
            }
        }
        if (f() && (strF = this.f284042a.f(i16)) != null) {
            return s9.e(strF.toString().toString());
        }
        try {
            String string = resources.getString(i16);
            List list = r.f284058a;
            return string != null ? s9.e(string.toString()) : s9.e(resources.getString(i16));
        } catch (Exception unused2) {
            return "";
        }
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i16) {
        q qVar;
        SparseArray sparseArray;
        int iIndexOfKey;
        String[] stringArray = null;
        if (f()) {
            r rVar = this.f284042a;
            rVar.getClass();
            if (r.f284065h == null) {
                rVar.h(eo.q.a(), r.f284060c);
            }
            if (r.f284065h != null && (iIndexOfKey = (sparseArray = (qVar = r.f284065h).f284056a).indexOfKey(i16)) >= 0) {
                int length = iIndexOfKey < sparseArray.size() + (-1) ? ((p) sparseArray.valueAt(iIndexOfKey + 1)).f284055a[0] : qVar.f284057b.length;
                p pVar = (p) sparseArray.valueAt(iIndexOfKey);
                int length2 = pVar.f284055a.length;
                if (length2 > 0) {
                    stringArray = new String[length2];
                    for (int i17 = 0; i17 < length2; i17++) {
                        int i18 = length2 - 1;
                        int[] iArr = pVar.f284055a;
                        if (i17 < i18) {
                            byte[] bArr = qVar.f284057b;
                            int i19 = iArr[i17];
                            stringArray[i17] = new String(bArr, i19, iArr[i17 + 1] - i19);
                        } else {
                            byte[] bArr2 = qVar.f284057b;
                            int i26 = iArr[i17];
                            stringArray[i17] = new String(bArr2, i26, length - i26);
                        }
                    }
                }
            }
        }
        if (stringArray == null && ((stringArray = super.getStringArray(i16)) == null || stringArray.length == 0)) {
            return stringArray;
        }
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            arrayList.add(s9.e(str));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16) throws Resources.NotFoundException {
        String strF;
        boolean z16 = this.f284045d;
        Resources resources = this.f284044c;
        if (z16) {
            try {
                return s9.e(resources.getResourceEntryName(i16));
            } catch (Exception unused) {
                return "";
            }
        }
        if (f() && (strF = this.f284042a.f(i16)) != null) {
            return s9.e(strF.toString());
        }
        String string = resources.getString(i16);
        List list = r.f284058a;
        return string != null ? s9.e(string.toString()) : s9.e(resources.getString(i16));
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i16) {
        String[] stringArray = getStringArray(i16);
        return stringArray != null ? stringArray : super.getTextArray(i16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i16) {
        return super.getXml(i16);
    }

    public void i(Configuration configuration) {
        m2.j("MicroMsg.MMResources", "dancy test locale %s, orientation %s, uimode:%s, systemfont:%s, getConfiguration.uimode:%s", configuration.locale, Integer.valueOf(configuration.orientation), Integer.valueOf(configuration.uiMode), Float.valueOf(configuration.fontScale), Integer.valueOf(getConfiguration().uiMode));
        boolean zI = oj.I();
        Resources resources = this.f284044c;
        if ((zI && a3.q()) || !oj.I()) {
            j.a(configuration, resources);
            if (resources != null) {
                resources.getConfiguration().updateFrom(configuration);
            }
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        e eVar = this.f284046e;
        eVar.getClass();
        if (e.h()) {
            DisplayMetrics displayMetrics2 = e.f284024c;
            displayMetrics.density = displayMetrics2.density;
            displayMetrics.densityDpi = displayMetrics2.densityDpi;
            displayMetrics.scaledDensity = displayMetrics2.scaledDensity;
            displayMetrics2.setTo(displayMetrics);
        }
        Configuration configuration2 = new Configuration(getConfiguration());
        configuration2.fontScale += 0.1f;
        super.updateConfiguration(configuration2, getDisplayMetrics());
        qt4.f.f340155a = null;
        p0 p0Var = q0.f343063a;
        if (p0Var.b().c() != null) {
            i1.f343045b.c(-1);
        }
        z zVarB = p0Var.b().b();
        if (zVarB != null) {
            zVarB.c();
        }
        super.updateConfiguration(eVar.b(configuration), getDisplayMetrics());
        k2.i(a3.f181960a);
        Iterator it = ((ArrayList) m1.f338814a).iterator();
        while (it.hasNext()) {
            ((l1) it.next()).reset();
        }
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i16) {
        return this.f284044c.obtainTypedArray(i16);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16, TypedValue typedValue) {
        return super.openRawResource(i16, typedValue);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        Resources resources = this.f284044c;
        e eVar = this.f284046e;
        if (eVar != null) {
            configuration = eVar.b(configuration);
            displayMetrics = eVar.e();
        }
        super.updateConfiguration(configuration, displayMetrics);
        try {
            if ((oj.I() && a3.q()) || !oj.I()) {
                j.a(configuration, resources);
                if (resources != null) {
                    resources.getConfiguration().updateFrom(configuration);
                    resources.updateConfiguration(configuration, displayMetrics);
                }
            }
            if (eVar != null && e.h()) {
                eVar.l(configuration, displayMetrics);
            }
            Iterator it = ((ArrayList) m1.f338814a).iterator();
            while (it.hasNext()) {
                ((l1) it.next()).reset();
            }
        } catch (UnsatisfiedLinkError e16) {
            m2.n("MicroMsg.MMResources", e16, "Rarely exception.", new Object[0]);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17, Resources.Theme theme) {
        if (i16 != 0) {
            Drawable drawableE = this.f284043b.f284054a.g(this, i16) ? fv4.a.e(this, i16, 0.0f) : null;
            if (drawableE != null) {
                return drawableE;
            }
        }
        return a(super.getDrawableForDensity(i16, i17, theme), i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17, Object... objArr) {
        if (this.f284045d) {
            try {
                return s9.e(this.f284044c.getResourceEntryName(i16));
            } catch (Exception unused) {
                return "";
            }
        }
        if (f()) {
            r rVar = this.f284042a;
            rVar.getClass();
            if (r.f284064g == null) {
                rVar.h(eo.q.a(), r.f284060c);
            }
            String strA = r.f284064g == null ? null : r.f284064g.a(i16, i17, objArr);
            if (strA != null) {
                return strA.toString();
            }
        }
        return s9.e(this.f284044c.getQuantityString(i16, i17, objArr));
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16, CharSequence charSequence) throws Resources.NotFoundException {
        String strF;
        boolean z16 = this.f284045d;
        Resources resources = this.f284044c;
        if (z16) {
            try {
                return s9.e(resources.getResourceEntryName(i16));
            } catch (Exception unused) {
                return "";
            }
        }
        if (f() && (strF = this.f284042a.f(i16)) != null) {
            return s9.e(strF.toString());
        }
        String string = resources.getString(i16);
        List list = r.f284058a;
        if (string != null) {
            return s9.e(string.toString());
        }
        return s9.e(resources.getString(i16));
    }

    public i(Resources resources, r rVar, o oVar, e eVar) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        super(resources.getAssets(), eVar.e(), eVar.b(resources.getConfiguration()));
        this.f284046e = eVar;
        this.f284042a = rVar;
        if (resources instanceof i) {
            this.f284044c = ((i) resources).f284044c;
        } else {
            this.f284044c = resources;
        }
        this.f284043b = oVar;
        c();
        b();
        try {
            this.f284045d = a3.d().getBoolean("ShowStringName", false);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMResources", e16.getMessage(), null);
        }
        m2.j("MicroMsg.MMResources", "originalResources:%s mmresource:%s", resources, this);
    }
}
