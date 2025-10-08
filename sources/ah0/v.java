package ah0;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import ph5.h0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public abstract class v {

    /* renamed from: a */
    public static final Pattern f3296a = Pattern.compile("%([0-9]+\\$|<?)([^a-zA-z%]*)([[a-zA-Z%]&&[^tT]]|[tT][a-zA-Z])");

    /* renamed from: b */
    public static final InvocationHandler f3297b = e.f3260a;

    public static final void A(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (view.getParent() instanceof ViewGroup) {
            ViewParent parent = view.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static final void B(Runnable task) {
        kotlin.jvm.internal.o.g(task, "task");
        x3.l(task);
    }

    public static final byte[] C(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null) {
            return null;
        }
        try {
            return fVar.toByteArray();
        } catch (Exception e16) {
            m2.o("safeToByteArray", "", e16);
            return null;
        }
    }

    public static final Object D(Boolean bool, Object obj) {
        if (bool == null) {
            return null;
        }
        if (!bool.booleanValue()) {
            obj = null;
        }
        return obj;
    }

    public static final boolean E(List list) {
        boolean zIsEmpty;
        kotlin.jvm.internal.o.g(list, "<this>");
        synchronized (list) {
            zIsEmpty = list.isEmpty();
        }
        return zIsEmpty;
    }

    public static final boolean F(List list, di5.l predicate) {
        boolean zA;
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        synchronized (list) {
            zA = h0.A(list, predicate);
        }
        return zA;
    }

    public static final void G(Map map, di5.l predicate) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        synchronized (map) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) predicate.invoke(((Map.Entry) it.next()).getValue())).booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    public static final boolean H(Collection collection, di5.l f16) {
        boolean zB0;
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(f16, "f");
        synchronized (collection) {
            zB0 = b0(collection, f16);
        }
        return zB0;
    }

    public static final e65.d I(e65.d dVar, di5.l func) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        e65.d dVarU = dVar.f(c0.f3259d).u(new q(func));
        kotlin.jvm.internal.o.f(dVarU, "next(...)");
        return dVarU;
    }

    public static final void J(String str, di5.a block) {
        StackTraceElement[] stackTrace;
        kotlin.jvm.internal.o.g(block, "block");
        if (str == null || str.length() == 0) {
            try {
                stackTrace = new Throwable().getStackTrace();
            } catch (Throwable unused) {
            }
            if (stackTrace == null || stackTrace.length < 4) {
                str = "";
            } else {
                String className = stackTrace[3].getClassName();
                kotlin.jvm.internal.o.f(className, "getClassName(...)");
                String strSubstring = className.substring(15);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                str = (strSubstring + ':' + stackTrace[3].getMethodName()) + '[' + stackTrace[3].getLineNumber() + ']';
            }
        }
        K(str, true, block);
    }

    public static final void K(String taskName, boolean z16, di5.a block) {
        kotlin.jvm.internal.o.g(taskName, "taskName");
        kotlin.jvm.internal.o.g(block, "block");
        ((t0) t0.f344539d).g(new r(taskName, block, z16));
    }

    public static /* synthetic */ void L(String str, boolean z16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        K(str, z16, aVar);
    }

    public static final de5.c M(String tag, boolean z16, di5.a block) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(block, "block");
        u0 u0Var = t0.f344539d;
        s sVar = new s(tag, block, z16);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarK = t0Var.k(sVar, 0L, tag);
        kotlin.jvm.internal.o.f(cVarK, "execute(...)");
        return cVarK;
    }

    public static final void N(String tag, di5.a block) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(block, "block");
        M(tag, true, block);
    }

    public static final void O(String tag, boolean z16, di5.a block, long j16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(block, "block");
        ((t0) t0.f344539d).k(new t(tag, block, z16), j16, tag);
    }

    public static /* synthetic */ void P(String str, boolean z16, di5.a aVar, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            j16 = 0;
        }
        O(str, z16, aVar, j16);
    }

    public static final Bitmap Q(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "toBitmap8888", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/kt/CommonKt", "toBitmap8888", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        bitmapCreateBitmap.setPixels(iArr, 0, bitmapCreateBitmap.getWidth(), 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        return bitmapCreateBitmap;
    }

    public static final int R(int i16) {
        return is4.a.b(a3.f181960a, i16);
    }

    public static final e65.d S(e65.d dVar, di5.l func) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        e65.d dVarS = dVar.s(new u(func));
        kotlin.jvm.internal.o.f(dVarS, "$ui(...)");
        return dVarS;
    }

    public static final void T(long j16, di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        x3.i(new p(block), j16);
    }

    public static final void U(long j16, Runnable task) {
        kotlin.jvm.internal.o.g(task, "task");
        x3.i(task, j16);
    }

    public static final void V(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            block.invoke();
        } else {
            x3.h(new p(block));
        }
    }

    public static final void W(Runnable task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            task.run();
        } else {
            x3.h(task);
        }
    }

    public static final Object X(byte[] bytes, Parcelable.Creator creator) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        kotlin.jvm.internal.o.g(creator, "creator");
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bytes, 0, bytes.length);
        parcelObtain.setDataPosition(0);
        Object objCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return objCreateFromParcel;
    }

    public static final long Y(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        try {
            return d.a(str);
        } catch (Throwable th6) {
            m2.n("Common.Kt", th6, "", new Object[0]);
            return 0L;
        }
    }

    public static final Object Z(HashSet hashSet, di5.l func) {
        kotlin.jvm.internal.o.g(hashSet, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) func.invoke(next)).booleanValue()) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    public static final void a(View view, di5.a call) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(call, "call");
        g gVar = new g(call, view);
        view.addOnLayoutChangeListener(gVar);
        View.OnAttachStateChangeListener hVar = new h(gVar, view);
        Object tag = view.getTag(R.id.hg);
        View.OnAttachStateChangeListener onAttachStateChangeListener = tag instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag : null;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        view.addOnAttachStateChangeListener(hVar);
        view.setTag(R.id.hg, hVar);
    }

    public static final boolean a0(ArrayList arrayList, di5.l func) {
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Boolean) func.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        boolean z16 = !arrayList2.isEmpty();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        return z16;
    }

    public static final void b(View view, di5.a call) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(call, "call");
        view.addOnLayoutChangeListener(new j(view, call));
    }

    public static final boolean b0(Collection collection, di5.l f16) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(f16, "f");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (((Boolean) f16.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            collection.remove(it.next());
        }
        return true;
    }

    public static final void c(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "textView");
        textView.setShadowLayer(is4.a.b(textView.getContext(), 3), 0.0f, is4.a.b(textView.getContext(), 1), Integer.MIN_VALUE);
    }

    public static final boolean c0(LinkedList linkedList, di5.l func) {
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        LinkedList linkedList2 = new LinkedList();
        for (Object obj : linkedList) {
            if (((Boolean) func.invoke(obj)).booleanValue()) {
                linkedList2.add(obj);
            }
        }
        boolean z16 = !linkedList2.isEmpty();
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            linkedList.remove(it.next());
        }
        return z16;
    }

    public static final void d(Intent intent, Intent intent2, String key, boolean z16) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, intent2 != null ? Boolean.valueOf(intent2.getBooleanExtra(key, z16)) : null);
    }

    public static final String d0(String str, int i16, int i17) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (i16 < 0 || i17 > str.length() || i16 > i17) {
            return str;
        }
        String strSubstring = str.substring(i16, i17);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static void e(Intent intent, Bundle bundle, String key, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, bundle != null ? Boolean.valueOf(bundle.getBoolean(key, z16)) : null);
    }

    public static void f(Intent intent, Intent intent2, String key, float f16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            f16 = 0.0f;
        }
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, intent2 != null ? Float.valueOf(intent2.getFloatExtra(key, f16)) : null);
    }

    public static final void g(Intent intent, Intent intent2, String key, int i16) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, intent2 != null ? Integer.valueOf(intent2.getIntExtra(key, i16)) : null);
    }

    public static void h(Intent intent, Bundle bundle, String key, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, bundle != null ? Integer.valueOf(bundle.getInt(key, i16)) : null);
    }

    public static void i(Intent intent, Bundle bundle, String key, long j16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            j16 = 0;
        }
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, bundle != null ? Long.valueOf(bundle.getLong(key, j16)) : null);
    }

    public static final void j(Intent intent, Bundle bundle, String key) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, bundle != null ? bundle.getStringArrayList(key) : null);
    }

    public static final void k(Intent intent, Intent intent2, String key) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, intent2 != null ? intent2.getStringExtra(key) : null);
    }

    public static final void l(Intent intent, Bundle bundle, String key) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        intent.putExtra(key, bundle != null ? bundle.getString(key) : null);
    }

    public static final HandlerThread m(String name, boolean z16, di5.a block) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(block, "block");
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(name, 5);
        handlerThreadA.start();
        new q3(handlerThreadA.getLooper()).post(new k(block, z16, handlerThreadA));
        return handlerThreadA;
    }

    public static final Bitmap n(Drawable drawable) {
        kotlin.jvm.internal.o.g(drawable, "drawable");
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap.Config config = drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(intrinsicHeight));
        arrayList.add(Integer.valueOf(intrinsicWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/kt/CommonKt", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final Bitmap o(Drawable drawable, int i16, int i17, Bitmap.Config config) {
        kotlin.jvm.internal.o.g(drawable, "drawable");
        kotlin.jvm.internal.o.g(config, "config");
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/kt/CommonKt", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, i16, i17);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final LongSparseArray p(LongSparseArray longSparseArray, di5.p func) {
        kotlin.jvm.internal.o.g(longSparseArray, "<this>");
        kotlin.jvm.internal.o.g(func, "func");
        LongSparseArray longSparseArray2 = new LongSparseArray();
        int size = longSparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            long jKeyAt = longSparseArray.keyAt(i16);
            Object objValueAt = longSparseArray.valueAt(i16);
            if (((Boolean) func.invoke(Long.valueOf(jKeyAt), objValueAt)).booleanValue()) {
                longSparseArray2.put(jKeyAt, objValueAt);
            }
        }
        return longSparseArray2;
    }

    public static final Rect q(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }

    public static final int[] r(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }

    public static final int[] s(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static final String t(long j16) {
        String str;
        if (j16 == 0) {
            str = "0";
        } else if (j16 > 0) {
            str = Long.toString(j16, 10);
        } else {
            char[] cArr = new char[64];
            long j17 = (j16 >>> 1) / 5;
            long j18 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
            while (j17 > 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j17 % j18), 10);
                j17 /= j18;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        kotlin.jvm.internal.o.f(str, "toUnsignedString(...)");
        return str;
    }

    public static final byte[] u(Parcelable parcelable) {
        kotlin.jvm.internal.o.g(parcelable, "parcelable");
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        kotlin.jvm.internal.o.d(bArrMarshall);
        return bArrMarshall;
    }

    public static final void v(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            J(null, block);
        } else {
            block.invoke();
        }
    }

    public static final void w(g0 g0Var, k0 observer) {
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        kotlin.jvm.internal.o.g(observer, "observer");
        V(new m(g0Var, observer));
    }

    public static final void x(g0 g0Var, androidx.lifecycle.y owner, k0 observer) {
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        V(new o(g0Var, owner, observer));
    }

    public static final boolean y(int i16, int i17) {
        return (i16 & i17) > 0;
    }

    public static final boolean z(long j16, long j17) {
        return (j16 & j17) > 0;
    }
}
