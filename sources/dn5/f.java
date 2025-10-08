package dn5;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes11.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Set f215108a;

    /* renamed from: b, reason: collision with root package name */
    public final b f215109b;

    /* renamed from: c, reason: collision with root package name */
    public final a f215110c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215111d;

    public f() {
        j jVar = new j();
        h hVar = new h();
        this.f215108a = new HashSet();
        this.f215109b = jVar;
        this.f215110c = hVar;
    }

    public File a(Context context, String str, String str2) {
        String strB = ((j) this.f215109b).b(str);
        if (str2 == null || str2.length() == 0) {
            return new File(context.getDir(ShareConstants.SO_PATH, 0), strB);
        }
        return new File(context.getDir(ShareConstants.SO_PATH, 0), strB + "." + str2);
    }

    public void b(Context context, String str, String str2, c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        d("Beginning load of %s...", str);
        if (cVar == null) {
            c(context, str, str2);
            return;
        }
        try {
            new Thread(new d(this, context, str, str2, cVar)).start();
        } catch (Error | Exception e16) {
            cVar.a(e16);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0114, code lost:
    
        r10.b(r14);
        r10.b(r7);
        r6.setReadable(true, false);
        r6.setExecutable(true, false);
        r6.setWritable(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
    
        r15.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dn5.f.c(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public void d(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }
}
