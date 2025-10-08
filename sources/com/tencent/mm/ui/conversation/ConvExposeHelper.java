package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.widget.ListView;
import com.tencent.mm.ui.LauncherUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/conversation/ConvExposeHelper;", "Lq05/b;", "Landroidx/lifecycle/v;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ConvExposeHelper extends q05.b implements androidx.lifecycle.v {

    /* renamed from: d */
    public static final ConvExposeHelper f194352d;

    /* renamed from: e */
    public static WeakReference f194353e;

    /* renamed from: f */
    public static WeakReference f194354f;

    /* renamed from: g */
    public static int f194355g;

    /* renamed from: h */
    public static int f194356h;

    /* renamed from: i */
    public static int f194357i;

    /* renamed from: m */
    public static int f194358m;

    /* renamed from: n */
    public static int f194359n;

    /* renamed from: o */
    public static int f194360o;

    /* renamed from: p */
    public static int f194361p;

    /* renamed from: q */
    public static final AtomicBoolean f194362q;

    /* renamed from: r */
    public static final AtomicBoolean f194363r;

    /* renamed from: s */
    public static boolean f194364s;

    /* renamed from: t */
    public static boolean f194365t;

    /* renamed from: u */
    public static boolean f194366u;

    static {
        ConvExposeHelper convExposeHelper = new ConvExposeHelper();
        f194352d = convExposeHelper;
        f194353e = new WeakReference(null);
        f194354f = new WeakReference(null);
        f194355g = -1;
        f194356h = -1;
        f194357i = -1;
        f194358m = -1;
        f194359n = -1;
        f194360o = -1;
        f194361p = -1;
        f194362q = new AtomicBoolean(true);
        f194363r = new AtomicBoolean(true);
        f194365t = true;
        f194366u = true;
        iw1.l0 l0Var = (iw1.l0) rg0.j1.s(iw1.l0.class);
        if (l0Var != null) {
            ((ex1.f) l0Var).b(convExposeHelper);
        }
    }

    private ConvExposeHelper() {
    }

    @Override // iw1.j0
    public void J(Activity activity, Object obj) {
        if (activity == null || obj == null) {
            return;
        }
        com.tencent.mm.storage.j0 j0Var = com.tencent.mm.storage.j0.f183492a;
        com.tencent.mm.storage.j0.f183502k = com.tencent.mm.storage.j0.f183501j;
        com.tencent.mm.storage.j0.f183501j = obj.getClass().getSimpleName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "onHellFragmentResume lastDisappearedUIName=" + com.tencent.mm.storage.j0.f183502k + " lastStartUIName=" + com.tencent.mm.storage.j0.f183501j, null);
    }

    @Override // iw1.j0
    public void M(Activity activity) {
    }

    @Override // iw1.j0
    public void S(Activity activity, boolean z16) {
    }

    @Override // iw1.j0
    public void T(Activity activity) {
        if (activity == null || kotlin.jvm.internal.o.b("LauncherUI", activity.getClass().getSimpleName())) {
            return;
        }
        com.tencent.mm.storage.j0 j0Var = com.tencent.mm.storage.j0.f183492a;
        com.tencent.mm.storage.j0.f183502k = com.tencent.mm.storage.j0.f183501j;
        com.tencent.mm.storage.j0.f183501j = activity.getClass().getSimpleName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "onHellActivityResume lastDisappearedUIName=" + com.tencent.mm.storage.j0.f183502k + " lastStartUIName=" + com.tencent.mm.storage.j0.f183501j, null);
    }

    public final void a(ListView listView, r3 r3Var) {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.o lifecycle2;
        Context context = listView != null ? listView.getContext() : null;
        ListView listView2 = (ListView) f194353e.get();
        Context context2 = listView2 != null ? listView2.getContext() : null;
        if (!kotlin.jvm.internal.o.b(context, context2)) {
            if (f194364s) {
                LauncherUI launcherUI = context2 instanceof LauncherUI ? (LauncherUI) context2 : null;
                if (launcherUI != null && (lifecycle2 = launcherUI.getLifecycle()) != null) {
                    lifecycle2.c(this);
                }
                f194364s = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "unregister previous lifecycle observer", null);
            }
            LauncherUI launcherUI2 = context instanceof LauncherUI ? (LauncherUI) context : null;
            if (launcherUI2 != null && (lifecycle = launcherUI2.getLifecycle()) != null) {
                lifecycle.a(this);
                f194364s = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "register new lifecycle observer", null);
            }
        }
        if (listView != null) {
            f194353e = new WeakReference(listView);
        }
        if (r3Var != null) {
            f194354f = new WeakReference(r3Var);
        }
        f194357i = listView != null ? listView.getFirstVisiblePosition() : -1;
        f194358m = listView != null ? listView.getLastVisiblePosition() : -1;
        f194359n = listView != null ? listView.getHeaderViewsCount() : -1;
    }

    public final List b() {
        int i16;
        int i17;
        kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
        r3 r3Var = (r3) f194354f.get();
        int i18 = f194357i;
        if (i18 == -1 || (i16 = f194358m) == -1 || (i17 = f194359n) == -1 || r3Var == null) {
            return ph5.p0.f327427d;
        }
        int i19 = i18 > i17 ? (i18 - i17) + 1 : 0;
        int i26 = i16 >= i17 ? (i16 - i17) - 1 : 0;
        ArrayList arrayList = new ArrayList();
        if (i19 <= i26) {
            while (true) {
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) r3Var.getItem(i19);
                if (p3Var != null) {
                    arrayList.add(new yt.e(p3Var, i19));
                }
                if (i19 == i26) {
                    break;
                }
                i19++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x00d0 A[Catch: Exception -> 0x012f, TryCatch #1 {Exception -> 0x012f, blocks: (B:200:0x0088, B:211:0x00b1, B:215:0x00bb, B:222:0x00ca, B:227:0x00f7, B:229:0x0107, B:231:0x0115, B:232:0x0121, B:224:0x00d0, B:225:0x00d6, B:217:0x00c0, B:218:0x00c3, B:203:0x0091, B:205:0x009b, B:206:0x00a3), top: B:308:0x0088 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.widget.ListView r20, com.tencent.mm.ui.conversation.r3 r21, boolean r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.ConvExposeHelper.c(android.widget.ListView, com.tencent.mm.ui.conversation.r3, boolean, boolean, boolean):void");
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "onStateChanged() event = " + event, null);
        if (event == androidx.lifecycle.m.ON_START) {
            f194365t = true;
        } else if (event == androidx.lifecycle.m.ON_PAUSE) {
            f194365t = false;
        }
    }
}
