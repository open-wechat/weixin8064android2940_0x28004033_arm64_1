package ke;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.systemchannels.TextInputChannel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class z0 implements d {

    /* renamed from: c, reason: collision with root package name */
    public static Integer f288737c;

    /* renamed from: d, reason: collision with root package name */
    public static TextInputChannel.WxKeyboardType f288738d;

    /* renamed from: e, reason: collision with root package name */
    public static le.d f288739e;

    /* renamed from: f, reason: collision with root package name */
    public static InputConnection f288740f;

    /* renamed from: g, reason: collision with root package name */
    public static WeakReference f288741g;

    /* renamed from: a, reason: collision with root package name */
    public static final z0 f288735a = new z0();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f288736b = h.f288616g;

    /* renamed from: h, reason: collision with root package name */
    public static TextInputChannel.WxKeyboardType f288742h = TextInputChannel.WxKeyboardType.TEXT;

    /* renamed from: i, reason: collision with root package name */
    public static final EditorInfo f288743i = new EditorInfo();

    /* renamed from: j, reason: collision with root package name */
    public static final ArrayList f288744j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public static final List f288745k = new ArrayList();

    @Override // ke.d
    public void a(InputConnection inputConnection) {
        le.e eVar;
        f288740f = inputConnection;
        le.d dVar = f288739e;
        if (dVar != null) {
            le.m mVar = (le.m) dVar;
            m2.j("WebViewExtendInputClient", "onCreateInputConnection", null);
            if (!mVar.f297907f || inputConnection == null) {
                return;
            }
            if ((com.tencent.mm.plugin.appbrand.widget.input.q1.e(mVar.f297913l) || kotlin.jvm.internal.o.b(mVar.f297913l, "safe-password")) && (eVar = mVar.f297904c) != null) {
                eVar.i(inputConnection);
            }
        }
    }

    @Override // ke.d
    public void hideKeyboard() {
        le.d dVar = f288739e;
        if (dVar != null) {
            ((le.m) dVar).c(null, null);
        }
        WeakReference weakReference = f288741g;
        if (weakReference != null) {
            weakReference.clear();
        }
        f288741g = null;
        InputConnection inputConnection = f288740f;
        if (inputConnection != null) {
            inputConnection.closeConnection();
        }
        f288740f = null;
        f288737c = null;
        f288738d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ab  */
    @Override // ke.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void showKeyboard(android.view.View r26, io.flutter.embedding.engine.systemchannels.TextInputChannel.WxInputConfiguration r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.z0.showKeyboard(android.view.View, io.flutter.embedding.engine.systemchannels.TextInputChannel$WxInputConfiguration):void");
    }
}
