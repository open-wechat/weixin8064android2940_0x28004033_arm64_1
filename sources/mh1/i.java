package mh1;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ph5.n0;
import wk5.i0;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f304950a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final ContentResolver f304951b = a3.f181960a.getContentResolver();

    public static long a(i iVar, InputStream input, OutputStream out, kh1.d dVar, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            dVar = null;
        }
        if ((i17 & 8) != 0) {
            i16 = 8192;
        }
        iVar.getClass();
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(out, "out");
        return kh1.a.f289460a.a(input, out, dVar, i16);
    }

    public final r b(Uri treeUri, String str, boolean z16) {
        String path = str;
        kotlin.jvm.internal.o.g(treeUri, "treeUri");
        kotlin.jvm.internal.o.g(path, "path");
        String treeDocumentId = DocumentsContract.getTreeDocumentId(treeUri);
        kotlin.jvm.internal.o.d(treeDocumentId);
        String str2 = (String) n0.g0(wk5.n0.a0(treeDocumentId, new char[]{':'}, false, 0, 6, null));
        if (i0.w(path, str2, false)) {
            path = path.substring(str2.length());
            kotlin.jvm.internal.o.f(path, "substring(...)");
        } else if (i0.w(path, "/".concat(str2), false)) {
            path = path.substring(str2.length() + 1);
            kotlin.jvm.internal.o.f(path, "substring(...)");
        }
        String str3 = path;
        n nVar = r.f304969d;
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(treeUri, DocumentsContract.getTreeDocumentId(treeUri));
        kotlin.jvm.internal.o.d(uriBuildDocumentUriUsingTree);
        r rVarB = nVar.b(uriBuildDocumentUriUsingTree);
        if ((str3.length() == 0) || kotlin.jvm.internal.o.b(str3, "/")) {
            return rVarB;
        }
        if (!z16) {
            if (rVarB != null) {
                return rVarB.c(str3);
            }
            return null;
        }
        List listA0 = wk5.n0.a0(str3, new char[]{'/'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            rVarB = rVarB != null ? rVarB.h((String) it.next()) : null;
        }
        return rVarB;
    }

    public final InputStream c(Uri uri) throws InterruptedException, FileNotFoundException {
        int i16 = 0;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = null;
        while (true) {
            int i17 = i16 + 1;
            if (i16 >= 3 || (assetFileDescriptorOpenAssetFileDescriptor = f304951b.openAssetFileDescriptor(uri, "rw", null)) != null) {
                break;
            }
            m2.s("SAFUtils", "Fail to get file descriptor, tryCount=" + i17 + ", uri=" + uri, null);
            TimeUnit.MILLISECONDS.sleep(200L);
            i16 = i17;
        }
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            return null;
        }
        try {
            return assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
        } catch (IOException unused) {
            throw new FileNotFoundException("Unable to create stream");
        }
    }

    public final OutputStream d(Uri uri) throws InterruptedException, FileNotFoundException {
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            if (i16 >= 3) {
                m2.e("SAFUtils", "All attempts are failed. uri=" + uri, null);
                return null;
            }
            OutputStream outputStreamOpenOutputStream = f304951b.openOutputStream(uri, "wt");
            if (outputStreamOpenOutputStream != null) {
                return outputStreamOpenOutputStream;
            }
            m2.s("SAFUtils", "Fail to open output stream, tryCount=" + i17 + ", uri=" + uri, null);
            TimeUnit.MILLISECONDS.sleep(200L);
            i16 = i17;
        }
    }
}
