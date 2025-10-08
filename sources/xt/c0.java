package xt;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import tq4.rf;

@cv4.b
/* loaded from: classes8.dex */
public final class c0 extends ug0.o implements p70.i {

    /* renamed from: m, reason: collision with root package name */
    public static final Map f427520m;

    static {
        HashMap map = new HashMap();
        final to4.h hVar = to4.h.f366440a;
        map.put("weixin://dl/openWxa", new to4.i(hVar) { // from class: xt.a0
            /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
            @Override // to4.i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean a(p70.e r10, android.content.Context r11, android.net.Uri r12, p70.g r13, p70.h r14) {
                /*
                    Method dump skipped, instructions count: 423
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: xt.a0.a(p70.e, android.content.Context, android.net.Uri, p70.g, p70.h):boolean");
            }
        });
        final to4.c cVar = to4.c.f366433a;
        map.put("weixin://dl/openLiteApp", new to4.i(cVar) { // from class: xt.b0
            /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
            @Override // to4.i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean a(p70.e r7, android.content.Context r8, android.net.Uri r9, p70.g r10, p70.h r11) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 274
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: xt.b0.a(p70.e, android.content.Context, android.net.Uri, p70.g, p70.h):boolean");
            }
        });
        f427520m = map;
    }

    public boolean Ca(String str) {
        Uri uri = str != null ? Uri.parse(str) : null;
        if (uri == null) {
            m2.e("MicroMsg.DeepLinkService", "canHandleDeepLink: false, uri parse failed, uriStr: " + str, null);
            return false;
        }
        String strFa = Fa(uri);
        if (strFa == null) {
            m2.e("MicroMsg.DeepLinkService", "canHandleDeepLink: false, uriPrefix decode failed, uriStr: " + str + ", uri: " + uri, null);
            return false;
        }
        to4.i iVar = (to4.i) ((HashMap) f427520m).get(strFa);
        if (iVar == null) {
            m2.e("MicroMsg.DeepLinkService", "canHandleDeepLink: false, handler not found, uriStr: " + str + ", uri: " + uri + ", uriPrefix: " + strFa, null);
            return false;
        }
        m2.j("MicroMsg.DeepLinkService", "canHandleDeepLink: true, uriStr: " + str + ", uri: " + uri + ", uriPrefix: " + strFa + ", handler: " + iVar, null);
        return true;
    }

    public final String Fa(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getScheme() + "://" + uri.getHost() + uri.getPath();
    }

    public boolean Ia(Context context, String str, Bundle bundle) {
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null) {
            return false;
        }
        return bundle == null ? qo4.x.m(context, str) : qo4.x.n(context, str, null, 0, bundle, rf.a(), new byte[0], null);
    }
}
