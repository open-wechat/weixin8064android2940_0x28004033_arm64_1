package q6;

import android.webkit.MimeTypeMap;
import bm5.v;
import coil.size.Size;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes12.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f333442a;

    public h(boolean z16) {
        this.f333442a = z16;
    }

    @Override // q6.g
    public boolean a(Object obj) {
        File data = (File) obj;
        o.g(data, "data");
        return true;
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) {
        File file = (File) obj;
        bm5.m mVarB = v.b(v.e(file));
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        o.f(name, "getName(...)");
        return new n(mVarB, singleton.getMimeTypeFromExtension(n0.k0(name, '.', "")), o6.d.DISK);
    }

    @Override // q6.g
    public String c(Object obj) {
        File data = (File) obj;
        o.g(data, "data");
        if (!this.f333442a) {
            String path = data.getPath();
            o.f(path, "data.path");
            return path;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) data.getPath());
        sb6.append(':');
        sb6.append(data.lastModified());
        return sb6.toString();
    }
}
