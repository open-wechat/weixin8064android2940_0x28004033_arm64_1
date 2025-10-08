package mh1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kh1.v;
import tw4.u7;
import wk5.n0;

/* loaded from: classes7.dex */
public final class g implements kh1.j {

    /* renamed from: a */
    public static final g f304946a = new g();

    @Override // kh1.j
    public kh1.g a() {
        return new c();
    }

    @Override // kh1.j
    public boolean b(Context context, ih1.d deviceInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        if (deviceInfo.f270022b != ih1.g.f270036h) {
            return true;
        }
        if (deviceInfo.f270026f.length() == 0) {
            return false;
        }
        Uri uri = Uri.parse(deviceInfo.f270027g);
        List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
        kotlin.jvm.internal.o.f(persistedUriPermissions, "getPersistedUriPermissions(...)");
        for (UriPermission uriPermission : persistedUriPermissions) {
            m2.j("MicroMsg.SAFUDiskDevice", "checkPermission, it.uri=" + uriPermission.getUri() + ", treeUri=" + uri + ", canRead=" + uriPermission.isReadPermission() + ", canWrite=" + uriPermission.isWritePermission(), null);
            if (uriPermission.getUri().equals(uri) && uriPermission.isReadPermission() && uriPermission.isWritePermission()) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(Uri uri) {
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        List<UriPermission> persistedUriPermissions = contentResolver.getPersistedUriPermissions();
        kotlin.jvm.internal.o.f(persistedUriPermissions, "getPersistedUriPermissions(...)");
        for (UriPermission uriPermission : persistedUriPermissions) {
            if (uriPermission.getUri().equals(uri) && uriPermission.isReadPermission() && uriPermission.isWritePermission()) {
                return true;
            }
        }
        contentResolver.takePersistableUriPermission(uri, 3);
        List<UriPermission> persistedUriPermissions2 = contentResolver.getPersistedUriPermissions();
        kotlin.jvm.internal.o.f(persistedUriPermissions2, "getPersistedUriPermissions(...)");
        if (!persistedUriPermissions2.isEmpty()) {
            for (UriPermission uriPermission2 : persistedUriPermissions2) {
                if (uriPermission2.getUri().equals(uri) && uriPermission2.isReadPermission() && uriPermission2.isWritePermission()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Intent d(ih1.d device) {
        kotlin.jvm.internal.o.g(device, "device");
        if (device.f270022b != ih1.g.f270036h) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        if (Build.VERSION.SDK_INT >= 26) {
            if (vs4.c.a()) {
                u7.makeText(a3.f181960a, "UUID=" + device.f270026f + " Description=" + device.b(), 1).show();
            }
            Uri uriBuildDocumentUri = DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", device.f270026f + ':' + device.f270025e);
            StringBuilder sb6 = new StringBuilder("getIntentForSaf, initialUri = ");
            sb6.append(uriBuildDocumentUri);
            m2.j("MicroMsg.SAFUDiskDevice", sb6.toString(), null);
            intent.putExtra("android.provider.extra.INITIAL_URI", uriBuildDocumentUri);
        }
        return intent;
    }

    public final oh5.l e(Uri uri) {
        kotlin.jvm.internal.o.g(uri, "uri");
        if (!kotlin.jvm.internal.o.b("com.android.externalstorage.documents", uri.getHost())) {
            return null;
        }
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        kotlin.jvm.internal.o.d(treeDocumentId);
        int iL = n0.L(treeDocumentId, ':', 0, false, 6, null);
        if (iL < 0) {
            return null;
        }
        String strSubstring = treeDocumentId.substring(0, iL);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = treeDocumentId.substring(strSubstring.length() + 1);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        return n0.e0(strSubstring2, '/', false, 2, null) ? new oh5.l(strSubstring, strSubstring2) : new oh5.l(strSubstring, "/".concat(strSubstring2));
    }

    public final boolean f(Uri uri, ih1.d device) {
        kotlin.jvm.internal.o.g(uri, "uri");
        kotlin.jvm.internal.o.g(device, "device");
        m2.j("MicroMsg.SAFUDiskDevice", "Try save new device. device=" + device + ", uri=" + uri, null);
        if (!c(uri)) {
            m2.e("MicroMsg.SAFUDiskDevice", "Check permission not pass for uri(%s)", uri.toString());
            return false;
        }
        String string = uri.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        device.f270027g = string;
        return v.f289500a.h(device, new d(uri));
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yg1.o g(android.net.Uri r11, ih1.d r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mh1.g.g(android.net.Uri, ih1.d, java.lang.String):yg1.o");
    }
}
