package mh1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public final class d implements kh1.i {

    /* renamed from: a */
    public final Uri f304943a;

    public d(Uri baseUri) {
        kotlin.jvm.internal.o.g(baseUri, "baseUri");
        this.f304943a = baseUri;
    }

    @Override // kh1.i
    public String a(String str) {
        return "SAF";
    }

    @Override // kh1.i
    public boolean b(String baseDirPath, String fileName) {
        kotlin.jvm.internal.o.g(baseDirPath, "baseDirPath");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        r rVarB = i.f304950a.b(this.f304943a, baseDirPath, false);
        return (rVarB != null ? rVarB.d(fileName, false) : null) != null;
    }

    @Override // kh1.i
    public InputStream c(String baseDirPath, String fileName) {
        kotlin.jvm.internal.o.g(baseDirPath, "baseDirPath");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        i iVar = i.f304950a;
        Uri uri = this.f304943a;
        r rVarB = iVar.b(uri, baseDirPath, false);
        r rVarD = rVarB != null ? rVarB.d(fileName, false) : null;
        StringBuilder sb6 = new StringBuilder("openInputStream uri(");
        sb6.append(uri);
        sb6.append(") path(");
        sb6.append(baseDirPath);
        sb6.append('/');
        sb6.append(fileName);
        sb6.append("), targetFileIsNull=");
        sb6.append(rVarD == null);
        m2.j("MicroMsg.SAFUDiskDevice", sb6.toString(), null);
        if (rVarD == null || rVarD.f304972b) {
            return null;
        }
        Uri uri2 = rVarD.f304971a;
        kotlin.jvm.internal.o.g(uri2, "uri");
        return iVar.c(uri2);
    }

    @Override // kh1.i
    public OutputStream d(String baseDirPath, String fileName) {
        kotlin.jvm.internal.o.g(baseDirPath, "baseDirPath");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        i iVar = i.f304950a;
        Uri uri = this.f304943a;
        r rVarB = iVar.b(uri, baseDirPath, true);
        r rVarD = rVarB != null ? rVarB.d(fileName, true) : null;
        StringBuilder sb6 = new StringBuilder("openOutputStream uri(");
        sb6.append(uri);
        sb6.append(") path(");
        sb6.append(baseDirPath);
        sb6.append('/');
        sb6.append(fileName);
        sb6.append("), targetFileIsNull=");
        sb6.append(rVarD == null);
        m2.j("MicroMsg.SAFUDiskDevice", sb6.toString(), null);
        if (rVarD == null || rVarD.f304972b) {
            return null;
        }
        Uri uri2 = rVarD.f304971a;
        kotlin.jvm.internal.o.g(uri2, "uri");
        return iVar.d(uri2);
    }
}
