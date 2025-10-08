package com.tencent.mm.plugin.webview.modeltools;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.tencent.mm.repairer.config.webview.RepairerConfigChooseFromWx;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import yb0.o2;

/* loaded from: classes6.dex */
public class r implements o2 {

    /* renamed from: a */
    public String f173283a = null;

    /* renamed from: b */
    public ValueCallback f173284b = null;

    /* renamed from: c */
    public int f173285c = 0;

    /* renamed from: d */
    public boolean f173286d = false;

    /* renamed from: e */
    public final boolean f173287e;

    /* renamed from: f */
    public Pair f173288f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.i1 f173289g;

    public r() {
        boolean z16 = false;
        if (rg0.j1.a() || !a3.q()) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigChooseFromWx()) == 1) {
                z16 = true;
            }
        }
        this.f173287e = z16;
        this.f173288f = null;
    }

    public final void a(Uri[] uriArr) {
        try {
            ValueCallback valueCallback = this.f173284b;
            if (valueCallback != null) {
                if (uriArr == null) {
                    valueCallback.onReceiveValue(null);
                } else {
                    valueCallback.onReceiveValue(uriArr);
                }
            }
        } catch (IllegalStateException e16) {
            m2.e("MicroMsg.WebViewUI.FileChooser", "callbackOnReceiveValue get exception %s", e16);
        }
    }

    public void b() {
        this.f173284b = null;
        this.f173283a = null;
        this.f173288f = null;
        this.f173285c = 0;
        this.f173286d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.app.Activity r18, com.tencent.mm.plugin.webview.permission.v r19, android.webkit.ValueCallback r20, java.lang.String[] r21, java.lang.String r22, android.content.Intent r23, int r24) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.r.c(android.app.Activity, com.tencent.mm.plugin.webview.permission.v, android.webkit.ValueCallback, java.lang.String[], java.lang.String, android.content.Intent, int):void");
    }

    public void d(Activity activity, Intent intent) {
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(201);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/webview/modeltools/FileChooserHelper", "doOpenFileChooserByIntent", "(Landroid/app/Activity;Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewUI.FileChooser", "openFileChooser e = %s", e16);
        }
    }

    public final boolean e(Intent intent) {
        return "android.media.action.IMAGE_CAPTURE".equals(intent.getAction()) || "android.media.action.VIDEO_CAPTURE".equals(intent.getAction());
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(android.app.Activity r7, int r8, int r9, android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.r.f(android.app.Activity, int, int, android.content.Intent):void");
    }

    public boolean g(Activity activity, int i16, String[] strArr, int[] iArr) {
        Pair pair = this.f173288f;
        if (pair == null) {
            b();
            return false;
        }
        if (119 != i16) {
            return true;
        }
        if (iArr[0] != 0) {
            this.f173288f = null;
            f(activity, 201, 0, null);
            return true;
        }
        Intent intent = (Intent) pair.first;
        int iIntValue = ((Integer) pair.second).intValue();
        this.f173288f = null;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/webview/modeltools/FileChooserHelper", "onRequestPermissionsResult", "(Landroid/app/Activity;I[Ljava/lang/String;[I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    public final void h(Activity activity, Intent intent) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.d(activity, "android.permission.CAMERA", true)) {
            d(activity, intent);
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        pp4.u.i(activity, "android.permission.CAMERA", 119);
        this.f173288f = Pair.create(intent, 201);
        m2.e("MicroMsg.WebViewUI.FileChooser", "openFileChooser takePhotoFromSystemCamera no camera Permission", null);
    }
}
