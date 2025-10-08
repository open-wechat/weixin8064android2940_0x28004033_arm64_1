package mh1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import v55.i1;

/* loaded from: classes11.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f304935d;

    /* renamed from: e */
    public final /* synthetic */ String f304936e;

    /* renamed from: f */
    public final /* synthetic */ c f304937f;

    /* renamed from: g */
    public final /* synthetic */ kh1.d f304938g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2, c cVar, kh1.d dVar) {
        super(0);
        this.f304935d = str;
        this.f304936e = str2;
        this.f304937f = cVar;
        this.f304938g = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f304935d;
        File file = new File(str);
        long length = file.length();
        StringBuilder sb6 = new StringBuilder("copyLocal2UDisk, localPath=");
        sb6.append(str);
        sb6.append(", remotePath=");
        String str2 = this.f304936e;
        sb6.append(str2);
        sb6.append(", exist=");
        sb6.append(file.exists());
        sb6.append(", len=");
        sb6.append(length);
        m2.j("MicroMsg.SAFUDiskChannel", sb6.toString(), null);
        k kVar = this.f304937f.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(str2, true);
        if (rVarA == null) {
            return kh1.f.f289467g;
        }
        Uri uriFromFile = Uri.fromFile(file);
        kotlin.jvm.internal.o.d(uriFromFile);
        if (rVarA.f304972b) {
            return kh1.f.f289468h;
        }
        i iVar = i.f304950a;
        Uri destUri = rVarA.f304971a;
        kotlin.jvm.internal.o.g(destUri, "destUri");
        return (kh1.f) i1.a("copyFile", new h(uriFromFile, destUri, this.f304938g));
    }
}
