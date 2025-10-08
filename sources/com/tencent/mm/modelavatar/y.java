package com.tencent.mm.modelavatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;

/* loaded from: classes9.dex */
public class y implements rt.f0 {

    /* renamed from: c */
    public static final Map f66466c;

    /* renamed from: d */
    public static a f66467d;

    /* renamed from: e */
    public static final v55.d1 f66468e;

    /* renamed from: a */
    public final ht4.t0 f66469a;

    /* renamed from: b */
    public final List f66470b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f66466c = concurrentHashMap;
        concurrentHashMap.put("voipapp", Integer.valueOf(R.raw.default_voip));
        concurrentHashMap.put("qqmail", Integer.valueOf(R.raw.default_qqmail));
        concurrentHashMap.put("fmessage", Integer.valueOf(R.raw.default_fmessage));
        concurrentHashMap.put("floatbottle", Integer.valueOf(R.raw.default_bottle));
        concurrentHashMap.put("lbsapp", Integer.valueOf(R.raw.default_nearby));
        concurrentHashMap.put("shakeapp", Integer.valueOf(R.raw.default_shake));
        concurrentHashMap.put("medianote", Integer.valueOf(R.raw.default_medianote));
        concurrentHashMap.put("qqfriend", Integer.valueOf(R.raw.default_qqfriend));
        concurrentHashMap.put("masssendapp", Integer.valueOf(R.raw.default_masssend_regular));
        concurrentHashMap.put("feedsapp", Integer.valueOf(R.raw.default_feedsapp));
        concurrentHashMap.put("facebookapp", Integer.valueOf(R.raw.default_facebookapp));
        concurrentHashMap.put("newsapp", Integer.valueOf(R.raw.default_readerapp));
        concurrentHashMap.put("helper_entry", Integer.valueOf(R.raw.default_plugin_icon_contract));
        concurrentHashMap.put("voicevoipapp", Integer.valueOf(R.raw.default_voicevoip));
        concurrentHashMap.put("voiceinputapp", Integer.valueOf(R.raw.default_voiceinput));
        concurrentHashMap.put("findersayhisessionholder", Integer.valueOf(R.drawable.icon_filled_nearby_finder));
        concurrentHashMap.put("textstatussayhisessionholder", Integer.valueOf(R.drawable.icon_filled_nearby_text_status));
        concurrentHashMap.put("officialaccounts", Integer.valueOf(R.raw.default_brand_contact));
        concurrentHashMap.put("service_officialaccounts", Integer.valueOf(R.raw.default_servicebrand_contact));
        concurrentHashMap.put("linkedinplugin", Integer.valueOf(R.raw.default_linkedin));
        concurrentHashMap.put("notifymessage", Integer.valueOf(R.raw.default_notify_message_contact));
        concurrentHashMap.put("appbrandcustomerservicemsg", Integer.valueOf(R.drawable.bvo));
        concurrentHashMap.put("appbrand_notify_message", Integer.valueOf(R.raw.default_app_brand_notify_msg));
        concurrentHashMap.put("downloaderapp", Integer.valueOf(R.raw.default_downloaderapp));
        concurrentHashMap.put("finderaliassessionholder", Integer.valueOf(R.raw.icons_finder_msg_alias_holder));
        concurrentHashMap.put("opencustomerservicemsg", Integer.valueOf(R.raw.default_open_im_kefu_service));
        concurrentHashMap.put("conversationboxservice", Integer.valueOf(R.raw.default_chatroom_box));
        concurrentHashMap.put("message_fold", Integer.valueOf(R.raw.icons_outlined_stick_on));
        new IListener<MMTrimMemoryEvent>() { // from class: com.tencent.mm.modelavatar.AvatarStorage$MMTrimMemoryEventListener
            {
                com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.e("MicroMsg.AvatarStorage", "received MMTrimMemoryEvent: AvatarStorage", null);
                if (y.f66467d != null && pg.a.g(iw1.d0.clicfg_matrix_trim_memory_avatar_cache, false)) {
                    m2.e("MicroMsg.AvatarStorage", "received MMTrimMemoryEvent: clear [cacheMap][%s]", Integer.valueOf(((on0.f) y.f66467d.f66316a).size()));
                    ((on0.f) y.f66467d.f66316a).c(30);
                }
                return false;
            }
        }.alive();
        f66467d = new a(100);
        f66468e = new u();
    }

    public y() {
        s sVar = new s(this);
        this.f66469a = sVar;
        this.f66470b = new ArrayList();
        t tVar = new t(this);
        if (f66467d == null) {
            f66467d = new a(100);
        }
        sVar.a(tVar, null);
    }

    public static void b(Context context, ImageView imageView, int i16) {
        try {
            imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(ao.b.decodeResource(context.getResources(), i16, null), true, 1.0f));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.AvatarStorage", "exception:%s", c4.c(e16));
        }
    }

    public static boolean c(Bitmap bitmap) {
        return (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    public static StringBuilder d(StringBuilder sb6, String str, boolean z16) throws NoSuchAlgorithmException {
        String strG = rj.k.g(str.getBytes());
        sb6.append(strG.substring(0, 2));
        sb6.append('/');
        sb6.append(strG.substring(2, 4));
        sb6.append('/');
        sb6.append("user_");
        if (z16) {
            sb6.append("hd_");
        }
        sb6.append(strG);
        sb6.append(".png");
        return sb6;
    }

    public static Bitmap e(String str, String str2, boolean z16) {
        int width;
        int height;
        Bitmap bitmapH = w6.k(str) ? z16 ? com.tencent.mm.sdk.platformtools.x.H(str, 940, 940) : com.tencent.mm.sdk.platformtools.x.F(str, null) : null;
        if (bitmapH == null) {
            bitmapH = x.a(str, str2);
        }
        if (c(bitmapH) && (width = bitmapH.getWidth()) != (height = bitmapH.getHeight())) {
            if (width > height) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(height));
                arrayList.add(0);
                arrayList.add(Integer.valueOf((width - height) / 2));
                arrayList.add(bitmapH);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/modelavatar/AvatarStorage", "getAvatarFromFile", "(Ljava/lang/String;Ljava/lang/String;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapH = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj, bitmapH, "com/tencent/mm/modelavatar/AvatarStorage", "getAvatarFromFile", "(Ljava/lang/String;Ljava/lang/String;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(width));
                arrayList2.add(Integer.valueOf(width));
                arrayList2.add(Integer.valueOf((height - width) / 2));
                arrayList2.add(0);
                arrayList2.add(bitmapH);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/modelavatar/AvatarStorage", "getAvatarFromFile", "(Ljava/lang/String;Ljava/lang/String;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapH = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                ie0.a.e(obj2, bitmapH, "com/tencent/mm/modelavatar/AvatarStorage", "getAvatarFromFile", "(Ljava/lang/String;Ljava/lang/String;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            }
        }
        if (c(bitmapH)) {
            return bitmapH;
        }
        return null;
    }

    public void a(rt.e0 e0Var) {
        synchronized (this.f66470b) {
            ((ArrayList) this.f66470b).add(new WeakReference(e0Var));
        }
    }

    public String f(String str, boolean z16, boolean z17) {
        if (x8.K0(str)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append(j1.u().h());
        sb6.append("avatar/");
        d(sb6, str, z16);
        String string = sb6.toString();
        if (w6.v(w6.s(string))) {
            return string;
        }
        return null;
    }

    public String g(String str, boolean z16) throws NoSuchAlgorithmException {
        StringBuilder sb6 = new StringBuilder(64);
        sb6.append("wcf://avatar/");
        d(sb6, str, z16);
        String string = sb6.toString();
        w6.v(w6.s(string));
        return string;
    }

    public Bitmap h(Context context) {
        context.getResources();
        Bitmap bitmapI = i("I_AM_NO_SDCARD_USER_NAME");
        if (c(bitmapI) || bitmapI == null) {
            return bitmapI;
        }
        m2.j("MicroMsg.AvatarStorage", "not cached, recycled=%b, reload=%s", Boolean.valueOf(bitmapI.isRecycled()), "I_AM_NO_SDCARD_USER_NAME");
        Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapI, true, 1.0f);
        p("I_AM_NO_SDCARD_USER_NAME", bitmapO0);
        return bitmapO0;
    }

    public Bitmap i(String str) {
        if (x8.K0(str)) {
            return null;
        }
        rj.j jVar = f66467d.f66316a;
        Bitmap bitmap = jVar != null ? (Bitmap) ((on0.f) jVar).i(str) : (Bitmap) ul.n.a(ul.n.b("avatar_cache"), str, null);
        if (bitmap == null) {
            if (!str.startsWith("key")) {
                String strCa = ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).Ca(str, 0.1f);
                rj.j jVar2 = f66467d.f66316a;
                bitmap = jVar2 != null ? (Bitmap) ((on0.f) jVar2).i(strCa) : (Bitmap) ul.n.a(ul.n.b("avatar_cache"), strCa, null);
            }
            if (bitmap == null) {
                return null;
            }
        }
        if (!bitmap.isRecycled()) {
            return bitmap;
        }
        rj.j jVar3 = f66467d.f66316a;
        if (jVar3 != null) {
            ((on0.f) jVar3).remove(str);
        } else {
            ul.n.d(ul.n.b("avatar_cache"), str);
        }
        return null;
    }

    public Bitmap j(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return com.tencent.mm.sdk.platformtools.x.e0(g(str, true), 1080, 1080, 0.0f);
    }

    public final WeakReference k(rt.e0 e0Var) {
        rt.e0 e0Var2;
        synchronized (this.f66470b) {
            for (int i16 = 0; i16 < ((ArrayList) this.f66470b).size(); i16++) {
                WeakReference weakReference = (WeakReference) ((ArrayList) this.f66470b).get(i16);
                if (weakReference != null && (e0Var2 = (rt.e0) weakReference.get()) != null && e0Var2.equals(e0Var)) {
                    return weakReference;
                }
            }
            return null;
        }
    }

    public boolean l(String str, boolean z16) throws NoSuchAlgorithmException {
        String strG = g(str, z16);
        return w6.k(strG) || (!z16 && w6.k(strG.concat(".bm")));
    }

    public boolean m(String str, boolean z16) {
        String strG = g(str, z16);
        m2.j("MicroMsg.AvatarStorage", "Removed avatar: %s, hd: %b, path: %s", str, Boolean.valueOf(z16), strG);
        boolean zH = w6.h(strG);
        if (z16) {
            return zH;
        }
        x.b(strG);
        return zH | true;
    }

    public void n(rt.e0 e0Var) {
        synchronized (this.f66470b) {
            WeakReference weakReferenceK = k(e0Var);
            if (weakReferenceK != null) {
                ((ArrayList) this.f66470b).remove(weakReferenceK);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap o(java.lang.String r21, byte[] r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelavatar.y.o(java.lang.String, byte[]):android.graphics.Bitmap");
    }

    public void p(String str, Bitmap bitmap) {
        rj.j jVar = f66467d.f66316a;
        if (jVar != null) {
            ((on0.f) jVar).j(str, bitmap);
        } else {
            ul.n.c("avatar_cache", str, bitmap);
        }
        zq4.f fVar = (zq4.f) f66468e.b();
        if (fVar != null) {
            ((x03.m0) fVar).aa(str);
        }
        ht4.t0 t0Var = this.f66469a;
        t0Var.d(str);
        t0Var.c();
    }

    public boolean q(String str, Bitmap bitmap) {
        return r(str, bitmap, 156, 156, 1);
    }

    public boolean r(String str, Bitmap bitmap, int i16, int i17, int i18) throws NoSuchAlgorithmException {
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2 = bitmap;
        if (!c(bitmap)) {
            return false;
        }
        if (bitmap.getWidth() == i17 && bitmap.getHeight() == i16) {
            bitmapCreateScaledBitmap = bitmap2;
        } else {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width != height) {
                    if (width > height) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(height));
                        arrayList.add(Integer.valueOf(height));
                        arrayList.add(0);
                        arrayList.add(Integer.valueOf((width - height) / 2));
                        arrayList.add(bitmap2);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/modelavatar/AvatarStorage", "updateAvatar", "(Ljava/lang/String;Landroid/graphics/Bitmap;III)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                        bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/modelavatar/AvatarStorage", "updateAvatar", "(Ljava/lang/String;Landroid/graphics/Bitmap;III)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(Integer.valueOf(width));
                        arrayList2.add(Integer.valueOf(width));
                        arrayList2.add(Integer.valueOf((height - width) / 2));
                        arrayList2.add(0);
                        arrayList2.add(bitmap2);
                        Object obj2 = new Object();
                        Collections.reverse(arrayList2);
                        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/modelavatar/AvatarStorage", "updateAvatar", "(Ljava/lang/String;Landroid/graphics/Bitmap;III)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                        bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/modelavatar/AvatarStorage", "updateAvatar", "(Ljava/lang/String;Landroid/graphics/Bitmap;III)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    }
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, i17, i16, true);
                } else {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, i17, i16, true);
                }
            } catch (OutOfMemoryError unused) {
                m2.e("MicroMsg.AvatarStorage", "kevin updateAvatar fail  %s ", str);
                if (c(bitmap)) {
                    m2.j("MicroMsg.AvatarStorage", "recycle bitmap:%s", bitmap.toString());
                    bitmap.recycle();
                }
                return false;
            }
        }
        if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap2) {
            m2.j("MicroMsg.AvatarStorage", "recycle bitmap:%s", bitmap.toString());
            bitmap.recycle();
            bitmap2 = bitmapCreateScaledBitmap;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.k0(g(str, false), new v(this, bitmap2));
            p(str, bitmap2);
            return true;
        } catch (IOException e16) {
            m2.n("MicroMsg.AvatarStorage", e16, "Failed to save avatar: %s", str);
            return false;
        }
    }

    public boolean s(String str, byte[] bArr) throws Throwable {
        Bitmap bitmapO = o(str, bArr);
        if (!c(bitmapO)) {
            return false;
        }
        p(str, bitmapO);
        return true;
    }
}
