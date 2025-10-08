package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes12.dex */
public class y {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f7530e = {Context.class, AttributeSet.class};

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f7531f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f7532a;

    /* renamed from: c, reason: collision with root package name */
    public c0 f7534c;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f7533b = new Object[2];

    /* renamed from: d, reason: collision with root package name */
    public String[] f7535d = {Preference.class.getPackage().getName() + ".", SwitchPreference.class.getPackage().getName() + "."};

    public y(Context context, c0 c0Var) {
        this.f7532a = context;
        this.f7534c = c0Var;
    }

    public final Preference a(String str, String[] strArr, AttributeSet attributeSet) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> clsLoadClass;
        HashMap map = f7531f;
        Constructor<?> constructor = (Constructor) map.get(str);
        if (constructor == null) {
            try {
                try {
                    ClassLoader classLoader = this.f7532a.getClassLoader();
                    if (strArr == null || strArr.length == 0) {
                        clsLoadClass = classLoader.loadClass(str);
                    } else {
                        clsLoadClass = null;
                        ClassNotFoundException e16 = null;
                        for (String str2 : strArr) {
                            try {
                                clsLoadClass = classLoader.loadClass(str2 + str);
                                break;
                            } catch (ClassNotFoundException e17) {
                                e16 = e17;
                            }
                        }
                        if (clsLoadClass == null) {
                            if (e16 != null) {
                                throw e16;
                            }
                            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                        }
                    }
                    constructor = clsLoadClass.getConstructor(f7530e);
                    constructor.setAccessible(true);
                    map.put(str, constructor);
                } catch (Exception e18) {
                    InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                    inflateException.initCause(e18);
                    throw inflateException;
                }
            } catch (ClassNotFoundException e19) {
                throw e19;
            }
        }
        Object[] objArr = this.f7533b;
        objArr[1] = attributeSet;
        return (Preference) constructor.newInstance(objArr);
    }

    public final Preference b(String str, AttributeSet attributeSet) {
        try {
            return -1 == str.indexOf(46) ? a(str, this.f7535d, attributeSet) : a(str, null, attributeSet);
        } catch (InflateException e16) {
            throw e16;
        } catch (ClassNotFoundException e17) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class (not found)" + str);
            inflateException.initCause(e17);
            throw inflateException;
        } catch (Exception e18) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e18);
            throw inflateException2;
        }
    }

    public Preference c(XmlPullParser xmlPullParser, PreferenceGroup preferenceGroup) {
        int next;
        synchronized (this.f7533b) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
            this.f7533b[0] = this.f7532a;
            do {
                try {
                    try {
                        try {
                            next = xmlPullParser.next();
                            if (next == 2) {
                                break;
                            }
                        } catch (IOException e16) {
                            InflateException inflateException = new InflateException(xmlPullParser.getPositionDescription() + ": " + e16.getMessage());
                            inflateException.initCause(e16);
                            throw inflateException;
                        }
                    } catch (InflateException e17) {
                        throw e17;
                    }
                } catch (XmlPullParserException e18) {
                    InflateException inflateException2 = new InflateException(e18.getMessage());
                    inflateException2.initCause(e18);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
            }
            PreferenceGroup preferenceGroup2 = (PreferenceGroup) b(xmlPullParser.getName(), attributeSetAsAttributeSet);
            if (preferenceGroup == null) {
                preferenceGroup2.q(this.f7534c);
                preferenceGroup = preferenceGroup2;
            }
            d(xmlPullParser, preferenceGroup, attributeSetAsAttributeSet);
        }
        return preferenceGroup;
    }

    public final void d(XmlPullParser xmlPullParser, Preference preference, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        long jLongValue;
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("intent".equals(name)) {
                    try {
                        preference.f7435s = Intent.parseIntent(this.f7532a.getResources(), xmlPullParser, attributeSet);
                    } catch (IOException e16) {
                        XmlPullParserException xmlPullParserException = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException.initCause(e16);
                        throw xmlPullParserException;
                    }
                } else if ("extra".equals(name)) {
                    Resources resources = this.f7532a.getResources();
                    if (preference.f7437u == null) {
                        preference.f7437u = new Bundle();
                    }
                    resources.parseBundleExtra("extra", attributeSet, preference.f7437u);
                    try {
                        int depth2 = xmlPullParser.getDepth();
                        while (true) {
                            int next2 = xmlPullParser.next();
                            if (next2 == 1 || (next2 == 3 && xmlPullParser.getDepth() <= depth2)) {
                                break;
                            }
                        }
                    } catch (IOException e17) {
                        XmlPullParserException xmlPullParserException2 = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException2.initCause(e17);
                        throw xmlPullParserException2;
                    }
                } else {
                    Preference preferenceB = b(name, attributeSet);
                    PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
                    if (!((ArrayList) preferenceGroup.R).contains(preferenceB)) {
                        if (preferenceB.f7434r != null) {
                            PreferenceGroup preferenceGroup2 = preferenceGroup;
                            while (true) {
                                PreferenceGroup preferenceGroup3 = preferenceGroup2.N;
                                if (preferenceGroup3 == null) {
                                    break;
                                } else {
                                    preferenceGroup2 = preferenceGroup3;
                                }
                            }
                            preferenceGroup2.J(preferenceB.f7434r);
                        }
                        int i16 = preferenceB.f7429m;
                        if (i16 == Integer.MAX_VALUE) {
                            if (preferenceGroup.S) {
                                int i17 = preferenceGroup.T;
                                preferenceGroup.T = i17 + 1;
                                if (i17 != i16) {
                                    preferenceB.f7429m = i17;
                                    n nVar = preferenceB.L;
                                    if (nVar != null) {
                                        x xVar = (x) nVar;
                                        Runnable runnable = xVar.f7529n;
                                        Handler handler = xVar.f7527i;
                                        handler.removeCallbacks(runnable);
                                        handler.post(runnable);
                                    }
                                }
                            }
                            if (preferenceB instanceof PreferenceGroup) {
                                ((PreferenceGroup) preferenceB).S = preferenceGroup.S;
                            }
                        }
                        int iBinarySearch = Collections.binarySearch(preferenceGroup.R, preferenceB);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (iBinarySearch * (-1)) - 1;
                        }
                        boolean zH = preferenceGroup.H();
                        if (preferenceB.B == zH) {
                            preferenceB.B = !zH;
                            preferenceB.o(preferenceB.H());
                            preferenceB.n();
                        }
                        synchronized (preferenceGroup) {
                            ((ArrayList) preferenceGroup.R).add(iBinarySearch, preferenceB);
                        }
                        c0 c0Var = preferenceGroup.f7424e;
                        String str = preferenceB.f7434r;
                        if (str == null || !preferenceGroup.W.containsKey(str)) {
                            synchronized (c0Var) {
                                jLongValue = c0Var.f7471b;
                                c0Var.f7471b = 1 + jLongValue;
                            }
                        } else {
                            jLongValue = ((Long) preferenceGroup.W.getOrDefault(str, null)).longValue();
                            preferenceGroup.W.remove(str);
                        }
                        preferenceB.f7425f = jLongValue;
                        preferenceB.f7426g = true;
                        try {
                            preferenceB.q(c0Var);
                            preferenceB.f7426g = false;
                            preferenceB.N = preferenceGroup;
                            if (preferenceGroup.U) {
                                preferenceB.p();
                            }
                            n nVar2 = preferenceGroup.L;
                            if (nVar2 != null) {
                                x xVar2 = (x) nVar2;
                                Runnable runnable2 = xVar2.f7529n;
                                Handler handler2 = xVar2.f7527i;
                                handler2.removeCallbacks(runnable2);
                                handler2.post(runnable2);
                            }
                        } catch (Throwable th6) {
                            preferenceB.f7426g = false;
                            throw th6;
                        }
                    }
                    d(xmlPullParser, preferenceB, attributeSet);
                }
            }
        }
    }
}
