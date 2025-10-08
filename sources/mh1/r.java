package mh1;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import v55.i1;
import wk5.n0;

/* loaded from: classes11.dex */
public final class r {

    /* renamed from: d */
    public static final n f304969d = new n(null);

    /* renamed from: e */
    public static final u2 f304970e;

    /* renamed from: a */
    public final Uri f304971a;

    /* renamed from: b */
    public final boolean f304972b;

    /* renamed from: c */
    public final long f304973c;

    static {
        new SparseArray();
        f304970e = new u2(1024);
    }

    public r(Uri uri, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(uri, "uri");
        this.f304971a = uri;
        this.f304972b = z16;
        this.f304973c = j16;
    }

    public final Uri a(String str) {
        String str2;
        boolean zE0 = n0.e0(str, '/', false, 2, null);
        Uri uri = this.f304971a;
        if (zE0) {
            str2 = DocumentsContract.getDocumentId(uri) + str;
        } else {
            str2 = DocumentsContract.getDocumentId(uri) + '/' + str;
        }
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, str2);
        kotlin.jvm.internal.o.f(uriBuildDocumentUriUsingTree, "buildDocumentUriUsingTree(...)");
        return uriBuildDocumentUriUsingTree;
    }

    public final boolean b(String relativePath, boolean z16) {
        kotlin.jvm.internal.o.g(relativePath, "relativePath");
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        Uri uriA = a(relativePath);
        u2 u2Var = f304970e;
        if (z16) {
            u2Var.c(-1);
        } else {
            u2Var.remove(uriA.getPath());
        }
        return DocumentsContract.deleteDocument(contentResolver, uriA);
    }

    public final r c(String relativePath) {
        kotlin.jvm.internal.o.g(relativePath, "relativePath");
        return (r) i1.a("findDocument", new q(this, relativePath));
    }

    public final r d(String fileName, boolean z16) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        if (!z16) {
            return c(fileName);
        }
        r rVarC = c(fileName);
        if (rVarC != null) {
            return rVarC;
        }
        Uri uri = (Uri) i1.a("WxDocumentFile.createFile", new p(this, "", fileName));
        return uri == null ? c(fileName) : new r(uri, false, 0L);
    }

    public final String e() {
        String path = this.f304971a.getPath();
        if (path == null) {
            path = "";
        }
        String strSubstring = path.substring(n0.L(path, '/', 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final o f() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA = n.a(f304969d, this.f304971a, "_size", "last_modified");
        if (cursorA == null) {
            return new o(0L, 0L);
        }
        try {
            cursorA.moveToFirst();
            if (cursorA.getColumnCount() < 2) {
                o oVar = new o(0L, 0L);
                ai5.b.a(cursorA, null);
                return oVar;
            }
            Long lValueOf = cursorA.isNull(0) ? null : Long.valueOf(cursorA.getLong(0));
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            Long lValueOf2 = cursorA.isNull(1) ? null : Long.valueOf(cursorA.getLong(1));
            o oVar2 = new o(jLongValue, lValueOf2 != null ? lValueOf2.longValue() : 0L);
            ai5.b.a(cursorA, null);
            return oVar2;
        } finally {
        }
    }

    public final List g() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Uri uri = this.f304971a;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        m2.j("WxDocumentFile", "listFiles for childrenUri %s", uriBuildChildDocumentsUriUsingTree);
        ArrayList arrayList = new ArrayList();
        n nVar = f304969d;
        kotlin.jvm.internal.o.d(uriBuildChildDocumentsUriUsingTree);
        Cursor cursorA = n.a(nVar, uriBuildChildDocumentsUriUsingTree, "document_id", "mime_type", "_size");
        if (cursorA != null) {
            while (true) {
                try {
                    Long lValueOf = null;
                    if (!cursorA.moveToNext()) {
                        break;
                    }
                    String string = cursorA.getString(0);
                    String string2 = cursorA.isNull(1) ? null : cursorA.getString(1);
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, string);
                    boolean zB = kotlin.jvm.internal.o.b("vnd.android.document/directory", string2);
                    if (!cursorA.isNull(2)) {
                        lValueOf = Long.valueOf(cursorA.getLong(2));
                    }
                    long jLongValue = lValueOf != null ? lValueOf.longValue() : zB ? 4096L : 0L;
                    kotlin.jvm.internal.o.d(uriBuildDocumentUriUsingTree);
                    arrayList.add(new r(uriBuildDocumentUriUsingTree, zB, jLongValue));
                } finally {
                }
            }
            ai5.b.a(cursorA, null);
        }
        m2.j("WxDocumentFile", "listFiles count %s", Integer.valueOf(arrayList.size()));
        return arrayList;
    }

    public final r h(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (name.length() == 0) {
            return this;
        }
        r rVarC = c(name);
        if (rVarC == null) {
            Uri uri = (Uri) i1.a("WxDocumentFile.createFile", new p(this, "vnd.android.document/directory", name));
            return uri == null ? c(name) : new r(uri, true, 4096L);
        }
        if (rVarC.f304972b) {
            return rVarC;
        }
        return null;
    }

    public String toString() {
        return "WxDocumentFile(uri=" + this.f304971a + ", isDirectory=" + this.f304972b + ')';
    }
}
