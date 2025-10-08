package u3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import s3.l1;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: a */
    public static final Object f369215a = new Object();

    /* renamed from: b */
    public static final Object f369216b = new Object();

    public static int a(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new l1(context).a() ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static ColorStateList b(Context context, int i16) throws Resources.NotFoundException {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        w3.n nVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        w3.o oVar = new w3.o(resources, theme);
        synchronized (w3.q.f388728c) {
            SparseArray sparseArray = (SparseArray) w3.q.f388727b.get(oVar);
            colorStateListA = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (nVar = (w3.n) sparseArray.get(i16)) == null) {
                colorStateList = null;
            } else if (!nVar.f388718b.equals(resources.getConfiguration()) || (!(theme == null && nVar.f388719c == 0) && (theme == null || nVar.f388719c != theme.hashCode()))) {
                sparseArray.remove(i16);
                colorStateList = null;
            } else {
                colorStateList = nVar.f388717a;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = w3.q.f388726a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i16, typedValue, true);
        int i17 = typedValue.type;
        if (!(i17 >= 28 && i17 <= 31)) {
            try {
                colorStateListA = w3.c.a(resources, resources.getXml(i16), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return w3.m.b(resources, i16, theme);
        }
        synchronized (w3.q.f388728c) {
            WeakHashMap weakHashMap = w3.q.f388727b;
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(oVar);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(oVar, sparseArray2);
            }
            sparseArray2.append(i16, new w3.n(colorStateListA, oVar.f388720a.getConfiguration(), theme));
        }
        return colorStateListA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x005c, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(android.content.Context r8, int r9) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L22
            java.lang.String r0 = "locale"
            java.lang.Object r0 = r8.getSystemService(r0)
            if (r0 == 0) goto L1e
            android.os.LocaleList r0 = s3.z.a(r0)
            c4.n r1 = new c4.n
            c4.p r2 = new c4.p
            r2.<init>(r0)
            r1.<init>(r2)
            goto Lb2
        L1e:
            c4.n r1 = c4.n.f19476b
            goto Lb2
        L22:
            java.lang.Object r0 = s3.n.f351635a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.io.FileNotFoundException -> L80 java.lang.Throwable -> Ldd
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
        L3a:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            r6 = 1
            if (r5 == r6) goto L63
            r6 = 3
            if (r5 != r6) goto L4a
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            if (r7 <= r4) goto L63
        L4a:
            if (r5 == r6) goto L3a
            r6 = 4
            if (r5 != r6) goto L50
            goto L3a
        L50:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
            if (r5 == 0) goto L3a
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L66 java.lang.Throwable -> L6d
        L63:
            if (r2 == 0) goto L72
            goto L6f
        L66:
            r8 = move-exception
            if (r2 == 0) goto L6c
            r2.close()     // Catch: java.io.IOException -> L6c java.lang.Throwable -> Ldd
        L6c:
            throw r8     // Catch: java.lang.Throwable -> Ldd
        L6d:
            if (r2 == 0) goto L72
        L6f:
            r2.close()     // Catch: java.io.IOException -> L72 java.lang.Throwable -> Ldd
        L72:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> Ldd
            if (r2 != 0) goto L79
            goto L7e
        L79:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> Ldd
        L7e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ldd
            goto L81
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ldd
        L81:
            c4.n r0 = c4.n.f19476b
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8c
            c4.n r1 = c4.n.f19476b
            goto Lb2
        L8c:
            java.lang.String r0 = ","
            r2 = -1
            java.lang.String[] r0 = r1.split(r0, r2)
            int r1 = r0.length
            java.util.Locale[] r2 = new java.util.Locale[r1]
            r3 = 0
        L97:
            if (r3 >= r1) goto La4
            r4 = r0[r3]
            java.util.Locale r4 = c4.l.a(r4)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L97
        La4:
            android.os.LocaleList r0 = c4.m.a(r2)
            c4.n r1 = new c4.n
            c4.p r2 = new c4.p
            r2.<init>(r0)
            r1.<init>(r2)
        Lb2:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 32
            if (r0 > r2) goto Ld8
            c4.o r0 = r1.f19477a
            c4.p r0 = (c4.p) r0
            android.os.LocaleList r0 = r0.f19478a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld8
            android.content.res.Configuration r0 = new android.content.res.Configuration
            android.content.res.Resources r2 = r8.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            r0.<init>(r2)
            c4.i.b(r0, r1)
            android.content.Context r8 = u3.c.a(r8, r0)
        Ld8:
            java.lang.String r8 = r8.getString(r9)
            return r8
        Ldd:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ldd
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.j.c(android.content.Context, int):java.lang.String");
    }
}
