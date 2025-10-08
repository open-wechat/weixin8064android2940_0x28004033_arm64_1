package f03;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class h0 {

    /* renamed from: b, reason: collision with root package name */
    public static q f224826b;

    /* renamed from: c, reason: collision with root package name */
    public static InputConnection f224827c;

    /* renamed from: d, reason: collision with root package name */
    public static WeakReference f224828d;

    /* renamed from: e, reason: collision with root package name */
    public static String f224829e;

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f224825a = new h0();

    /* renamed from: f, reason: collision with root package name */
    public static final EditorInfo f224830f = new EditorInfo();

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayList f224831g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public static final List f224832h = new ArrayList();

    public void a(i40.w handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        if (f224826b == null) {
            q qVar = new q();
            qVar.f224878a = new g0();
            f224826b = qVar;
        }
        ((ArrayList) f224832h).add(handler);
    }

    public void b() {
        q qVar = f224826b;
        if (qVar != null) {
            qVar.c(null, null);
        }
        WeakReference weakReference = f224828d;
        if (weakReference != null) {
            weakReference.clear();
        }
        f224828d = null;
        InputConnection inputConnection = f224827c;
        if (inputConnection != null) {
            inputConnection.closeConnection();
        }
        f224827c = null;
    }

    public void c(boolean z16) {
        c cVar;
        q qVar = f224826b;
        if (qVar == null || (cVar = qVar.f224879b) == null || !(cVar instanceof z)) {
            return;
        }
        p0 p0Var = ((z) cVar).f224927g;
        p0Var.f224874h = z16;
        p0Var.f224877n.f135251r.setEnabled(z16);
    }

    public void d(i40.w handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        ((ArrayList) f224832h).remove(handler);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(android.view.View r12, io.flutter.embedding.engine.systemchannels.TextInputChannel.WxInputConfiguration r13) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f03.h0.e(android.view.View, io.flutter.embedding.engine.systemchannels.TextInputChannel$WxInputConfiguration):boolean");
    }
}
