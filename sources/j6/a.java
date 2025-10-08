package j6;

import am5.h;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import di5.l;
import di5.p;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import pl5.d0;
import pl5.f0;
import pl5.f1;
import pl5.g1;
import pl5.o0;
import pl5.p0;
import pl5.q0;
import pl5.r0;
import pl5.u0;
import pl5.v0;
import pl5.w0;
import ql5.e;
import sj.c;
import sj.d;
import uq1.j;

/* loaded from: classes11.dex */
public final class a extends g1 implements d {

    /* renamed from: i */
    public static volatile a f277410i;

    /* renamed from: a */
    public String f277411a;

    /* renamed from: b */
    public boolean f277412b;

    /* renamed from: c */
    public int f277413c;

    /* renamed from: d */
    public f1 f277414d = null;

    /* renamed from: e */
    public final q0 f277415e;

    /* renamed from: f */
    public final Handler f277416f;

    /* renamed from: g */
    public final Runnable f277417g;

    /* renamed from: h */
    public final Runnable f277418h;

    public a() {
        p0 p0Var = new p0();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        byte[] bArr = e.f338036a;
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(30L);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("interval too large.");
        }
        if (millis == 0) {
            throw new IllegalArgumentException("interval too small.");
        }
        p0Var.B = (int) millis;
        this.f277415e = new q0(p0Var);
        this.f277417g = new Runnable() { // from class: j6.a$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Activity activity;
                c cVar;
                a aVar = this.f277419d;
                aVar.getClass();
                dh5.a aVar2 = a.b.c().f18b;
                aVar2.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = aVar2.f211596d.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference != null && weakReference.get() != null) {
                        arrayList.add(weakReference.get());
                    }
                }
                int size = arrayList.size();
                Runnable runnable = aVar.f277417g;
                Handler handler = aVar.f277416f;
                if (size <= 0) {
                    handler.removeCallbacks(runnable);
                    handler.postDelayed(runnable, 500L);
                    return;
                }
                int size2 = arrayList.size() - 1;
                while (true) {
                    if (size2 >= 0) {
                        activity = (Activity) arrayList.get(size2);
                        if (activity != null && b.d(activity) != null) {
                            break;
                        } else {
                            size2--;
                        }
                    } else {
                        activity = null;
                        break;
                    }
                }
                Long l16 = (Long) a.b.c().f19c.get(Integer.valueOf(activity.hashCode()));
                long jLongValue = l16 != null ? l16.longValue() : System.currentTimeMillis();
                int i16 = b.f277439a;
                yg5.a aVarE = b.e(activity.getWindow().getDecorView().getRootView(), 0);
                if (aVarE != null && (cVar = a.b.c().f22f) != null) {
                    uq1.c cVar2 = (uq1.c) cVar;
                    cVar2.b();
                    Iterator it5 = ((ArrayList) cVar2.b()).iterator();
                    while (it5.hasNext()) {
                        View view = (View) it5.next();
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        yg5.a aVar3 = new yg5.a();
                        int i17 = rect.left;
                        aVar3.f436643a = i17;
                        int i18 = rect.top;
                        aVar3.f436644b = i18;
                        aVar3.f436645c = rect.right - i17;
                        aVar3.f436646d = rect.bottom - i18;
                        cVar2.a(view, aVar3.f436647e);
                        aVarE.f436648f.add(aVar3);
                    }
                }
                if (aVarE == null || !aVar.f277412b) {
                    handler.removeCallbacks(runnable);
                    handler.postDelayed(runnable, 500L);
                    return;
                }
                String simpleName = activity.getClass().getSimpleName();
                String strB = a.b.c().b();
                String str = b.a() + ";" + b.g();
                String strEncodeToString = Base64.encodeToString(new JSONObject(aVarE.a()).toString().getBytes(StandardCharsets.UTF_8), 2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("action", 6);
                    jSONObject.put("uin", strB);
                    jSONObject.put("startTime", jLongValue);
                    jSONObject.put("pageName", simpleName);
                    jSONObject.put("screenInfo", str);
                    jSONObject.put("data", strEncodeToString);
                } catch (JSONException unused) {
                }
                if (aVar.f277413c != 1) {
                    ((h) aVar.f277414d).f(jSONObject.toString());
                    return;
                }
                sj.e eVar = a.b.c().f23g;
                if (eVar != null) {
                    ((j) eVar).b(jSONObject.toString());
                }
            }
        };
        this.f277418h = new Runnable() { // from class: j6.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                final Activity activity;
                final View viewD;
                Bitmap bitmapC;
                int i16;
                final a aVar = this.f277420d;
                aVar.getClass();
                dh5.a aVar2 = a.b.c().f18b;
                aVar2.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = aVar2.f211596d.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference != null && weakReference.get() != null) {
                        arrayList.add(weakReference.get());
                    }
                }
                if (arrayList.size() <= 0) {
                    aVar.c();
                    return;
                }
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        activity = null;
                        viewD = null;
                        break;
                    } else {
                        activity = (Activity) arrayList.get(size);
                        if (activity != null && (viewD = b.d(activity)) != null) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
                if (viewD != null && activity != null) {
                    Long l16 = (Long) a.b.c().f19c.get(Integer.valueOf(activity.hashCode()));
                    final long jLongValue = l16 != null ? l16.longValue() : System.currentTimeMillis();
                    LruCache lruCache = b.f277443e;
                    Boolean boolValueOf = (Boolean) lruCache.get(Integer.valueOf(activity.hashCode()));
                    if (boolValueOf == null && a.b.c().f22f != null) {
                        boolValueOf = Boolean.valueOf(activity instanceof MMFlutterViewActivity);
                        lruCache.put(Integer.valueOf(activity.hashCode()), boolValueOf);
                    }
                    boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
                    Handler handler = aVar.f277416f;
                    if (!zBooleanValue) {
                        final p pVar = new p() { // from class: j6.a$$g
                            @Override // di5.p
                            public final Object invoke(Object obj, Object obj2) {
                                a aVar3 = aVar;
                                if (aVar3.b(activity, jLongValue, (Bitmap) obj)) {
                                    return null;
                                }
                                aVar3.c();
                                return null;
                            }
                        };
                        o.g(handler, "handler");
                        final int[] iArr = new int[2];
                        viewD.getLocationOnScreen(iArr);
                        if (Build.VERSION.SDK_INT < 26) {
                            try {
                                viewD.setDrawingCacheEnabled(true);
                                viewD.setDrawingCacheQuality(1048576);
                                viewD.buildDrawingCache();
                                Bitmap drawingCache = viewD.getDrawingCache();
                                o.f(drawingCache, "getDrawingCache(...)");
                                if (drawingCache.isRecycled()) {
                                    bitmapC = b.c(viewD);
                                    i16 = 5;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(drawingCache);
                                    Object obj = new Object();
                                    Collections.reverse(arrayList2);
                                    ie0.a.d(obj, arrayList2.toArray(), "c/b", "a", "(Landroid/app/Activity;Landroid/view/View;Landroid/os/Handler;Lkotlin/jvm/functions/Function2;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
                                    bitmapC = Bitmap.createBitmap((Bitmap) arrayList2.get(0));
                                    ie0.a.e(obj, bitmapC, "c/b", "a", "(Landroid/app/Activity;Landroid/view/View;Landroid/os/Handler;Lkotlin/jvm/functions/Function2;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
                                    i16 = 4;
                                }
                                viewD.destroyDrawingCache();
                                viewD.setDrawingCacheEnabled(false);
                                pVar.invoke(b.b(bitmapC, iArr[0], iArr[1]), Integer.valueOf(i16));
                                return;
                            } catch (Exception e16) {
                                ch5.b.a("enricwu", "[captureView] throw Exception : " + e16.getMessage());
                                pVar.invoke(null, 6);
                                return;
                            }
                        }
                        try {
                            int width = viewD.getWidth();
                            int height = viewD.getHeight();
                            Bitmap.Config config = Bitmap.Config.RGB_565;
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList3.add(Boolean.FALSE);
                            arrayList3.add(config);
                            arrayList3.add(Integer.valueOf(height));
                            arrayList3.add(Integer.valueOf(width));
                            Object obj2 = new Object();
                            Collections.reverse(arrayList3);
                            ie0.a.d(obj2, arrayList3.toArray(), "c/b", "a", "(Landroid/app/Activity;Landroid/view/View;Landroid/os/Handler;Lkotlin/jvm/functions/Function2;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), (Bitmap.Config) arrayList3.get(2), ((Boolean) arrayList3.get(3)).booleanValue());
                            ie0.a.e(obj2, bitmapCreateBitmap, "c/b", "a", "(Landroid/app/Activity;Landroid/view/View;Landroid/os/Handler;Lkotlin/jvm/functions/Function2;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                            o.f(bitmapCreateBitmap, "createBitmap(...)");
                            Window window = activity.getWindow();
                            o.f(window, "getWindow(...)");
                            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: j6.b$$c
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i17) {
                                    Bitmap bitmapB;
                                    int i18;
                                    int[] iArr2 = iArr;
                                    if (i17 == 0) {
                                        bitmapB = b.b(bitmapCreateBitmap, iArr2[0], iArr2[1]);
                                        i18 = 1;
                                    } else {
                                        bitmapB = b.b(b.c(viewD), iArr2[0], iArr2[1]);
                                        i18 = 2;
                                    }
                                    pVar.invoke(bitmapB, i18);
                                }
                            };
                            int[] iArr2 = new int[2];
                            viewD.getLocationInWindow(iArr2);
                            int i17 = iArr2[0];
                            PixelCopy.request(window, new Rect(i17, iArr2[1], viewD.getWidth() + i17, viewD.getHeight() + iArr2[1]), bitmapCreateBitmap, onPixelCopyFinishedListener, handler);
                            return;
                        } catch (Exception e17) {
                            ch5.b.a("enricwu", "[captureView] view : " + activity.getClass().getSimpleName() + ", throw Exception : " + e17.getMessage());
                            pVar.invoke(b.b(b.c(viewD), iArr[0], iArr[1]), 3);
                            return;
                        }
                    }
                    try {
                        b.f(activity, handler, new l() { // from class: j6.a$$f
                            @Override // di5.l
                            public final Object invoke(Object obj3) {
                                a aVar3 = aVar;
                                if (aVar3.b(activity, jLongValue, (Bitmap) obj3)) {
                                    return null;
                                }
                                aVar3.c();
                                return null;
                            }
                        });
                        return;
                    } catch (Exception e18) {
                        ch5.b.a("enricwu.SentinelService", String.format("[captureFlutterActivity] throw Exception : %s", e18.getMessage()));
                    }
                }
                aVar.c();
            }
        };
        HandlerThread handlerThread = new HandlerThread("amoeba#sentinel#handler");
        handlerThread.start();
        this.f277416f = new Handler(handlerThread.getLooper());
    }

    public static a f() {
        if (f277410i == null) {
            synchronized (a.class) {
                if (f277410i == null) {
                    f277410i = new a();
                }
            }
        }
        return f277410i;
    }

    public final void a(final Object obj, final String str, final long j16, final int i16, final int i17) {
        if (i17 <= 0 || obj == null) {
            return;
        }
        this.f277416f.postDelayed(new Runnable() { // from class: j6.a$$c
            /* JADX WARN: Removed duplicated region for block: B:27:0x00f3  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0105  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 273
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: j6.a$$c.run():void");
            }
        }, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(android.app.Activity r7, long r8, android.graphics.Bitmap r10) throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = 0
            if (r10 == 0) goto Lbe
            int r1 = r10.getByteCount()
            if (r1 <= 0) goto Lbe
            if (r7 != 0) goto Ld
            goto Lbe
        Ld:
            boolean r1 = r6.f277412b
            if (r1 == 0) goto Lbe
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getSimpleName()
            a.b r0 = a.b.c()
            java.lang.String r0 = r0.b()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = j6.b.a()
            r1.append(r2)
            java.lang.String r2 = ";"
            r1.append(r2)
            int r2 = j6.b.g()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
            java.lang.String r3 = "format"
            kotlin.jvm.internal.o.g(r2, r3)
            r3 = 0
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L66
            r4.<init>()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L66
            r5 = 10
            boolean r10 = r10.compress(r2, r5, r4)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L67
            if (r10 == 0) goto L57
            byte[] r10 = r4.toByteArray()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L67
            goto L58
        L57:
            r10 = r3
        L58:
            r4.close()     // Catch: java.io.IOException -> L6d
            goto L6d
        L5c:
            r7 = move-exception
            r3 = r4
            goto L60
        L5f:
            r7 = move-exception
        L60:
            if (r3 == 0) goto L65
            r3.close()     // Catch: java.io.IOException -> L65
        L65:
            throw r7
        L66:
            r4 = r3
        L67:
            if (r4 == 0) goto L6c
            r4.close()     // Catch: java.io.IOException -> L6c
        L6c:
            r10 = r3
        L6d:
            r2 = 2
            if (r10 == 0) goto L78
            int r4 = r10.length
            if (r4 != 0) goto L74
            goto L78
        L74:
            java.lang.String r3 = android.util.Base64.encodeToString(r10, r2)     // Catch: java.lang.Throwable -> L78
        L78:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r4 = "action"
            r10.put(r4, r2)     // Catch: org.json.JSONException -> L9b
            java.lang.String r2 = "uin"
            r10.put(r2, r0)     // Catch: org.json.JSONException -> L9b
            java.lang.String r0 = "startTime"
            r10.put(r0, r8)     // Catch: org.json.JSONException -> L9b
            java.lang.String r8 = "pageName"
            r10.put(r8, r7)     // Catch: org.json.JSONException -> L9b
            java.lang.String r7 = "screenInfo"
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L9b
            java.lang.String r7 = "data"
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L9b
        L9b:
            int r7 = r6.f277413c
            r8 = 1
            if (r7 != r8) goto Lb2
            a.b r7 = a.b.c()
            sj.e r7 = r7.f23g
            if (r7 == 0) goto Lbd
            java.lang.String r9 = r10.toString()
            uq1.j r7 = (uq1.j) r7
            r7.b(r9)
            goto Lbd
        Lb2:
            pl5.f1 r7 = r6.f277414d
            java.lang.String r9 = r10.toString()
            am5.h r7 = (am5.h) r7
            r7.f(r9)
        Lbd:
            return r8
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j6.a.b(android.app.Activity, long, android.graphics.Bitmap):boolean");
    }

    public final void c() {
        Handler handler = this.f277416f;
        Runnable runnable = this.f277418h;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 100L);
    }

    public final void d() throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(this.f277411a)) {
            return;
        }
        if (this.f277411a.contains("prod")) {
            this.f277413c = 1;
            sj.e eVar = a.b.c().f23g;
            if (eVar != null) {
                ((j) eVar).f374801a = this;
            }
            g();
            return;
        }
        this.f277413c = 0;
        String str = new String(Base64.decode("d3NzOi8vZGF0YWRldi53ZWl4aW4ud29hLmNvbTo4NDQzL2FwaS93cy9zZW50aW5lbA==", 0));
        v0 v0Var = new v0();
        v0Var.e(str);
        w0 w0VarA = v0Var.a();
        q0 q0Var = this.f277415e;
        q0Var.getClass();
        h hVar = new h(w0VarA, this, new Random(), q0Var.H);
        p0 p0Var = new p0(q0Var);
        p0Var.f328541g = new d0(f0.f328467a);
        ArrayList arrayList = new ArrayList(h.f4542u);
        r0 r0Var = r0.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(r0Var) && !arrayList.contains(r0.HTTP_1_1)) {
            throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
        }
        if (arrayList.contains(r0Var) && arrayList.size() > 1) {
            throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
        }
        if (arrayList.contains(r0.HTTP_1_0)) {
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
        }
        if (arrayList.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        arrayList.remove(r0.SPDY_3);
        p0Var.f328537c = Collections.unmodifiableList(arrayList);
        q0 q0Var2 = new q0(p0Var);
        w0 w0Var = hVar.f4543a;
        w0Var.getClass();
        v0 v0Var2 = new v0(w0Var);
        v0Var2.f328641c.e("Upgrade", "websocket");
        v0Var2.f328641c.e("Connection", "Upgrade");
        v0Var2.f328641c.e("Sec-WebSocket-Key", hVar.f4547e);
        v0Var2.f328641c.e("Sec-WebSocket-Version", "13");
        w0 w0VarA2 = v0Var2.a();
        ((o0) ql5.a.f338032a).getClass();
        u0 u0Var = new u0(q0Var2, w0VarA2, true);
        u0Var.f328629g = ((d0) q0Var2.f328568m).f328449a;
        hVar.f4548f = u0Var;
        u0Var.f328628f.f17064c = 0L;
        u0Var.b(new am5.b(hVar, w0VarA2));
        this.f277414d = hVar;
    }

    public final void e(String str) throws JSONException {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Object obj = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        try {
            obj = jSONObject.get("data");
        } catch (JSONException unused2) {
        }
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        String str2 = (String) obj;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f277416f.post(new a$$i(this, str2));
    }

    public final void g() throws JSONException {
        if (TextUtils.isEmpty(this.f277411a)) {
            return;
        }
        String strB = a.b.c().b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = b.a() + ";" + b.g();
        String str2 = this.f277411a + ":" + a.b.c().b();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", 1);
            jSONObject.put("uin", strB);
            jSONObject.put("startTime", jCurrentTimeMillis);
            jSONObject.put("pageName", "");
            jSONObject.put("screenInfo", str);
            jSONObject.put("data", str2);
        } catch (JSONException unused) {
        }
        if (this.f277413c == 1) {
            sj.e eVar = a.b.c().f23g;
            if (eVar != null) {
                ((j) eVar).b(jSONObject.toString());
            }
        } else {
            ((h) this.f277414d).f(jSONObject.toString());
        }
        this.f277412b = true;
    }
}
