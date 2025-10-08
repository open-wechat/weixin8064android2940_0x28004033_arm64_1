package fi;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a */
    public final Set f229410a = new HashSet();

    /* renamed from: b */
    public final Map f229411b = new HashMap();

    /* renamed from: c */
    public final Map f229412c = new HashMap();

    /* renamed from: d */
    public final Set f229413d = new HashSet();

    /* renamed from: e */
    public gi.b f229414e = null;

    /* renamed from: f */
    public gi.b f229415f = null;

    /* renamed from: g */
    public gi.b f229416g = null;

    /* renamed from: h */
    public gi.b f229417h = null;

    /* renamed from: i */
    public gi.b f229418i = null;

    /* renamed from: j */
    public gi.b f229419j = null;

    /* renamed from: k */
    public gi.b f229420k = null;

    /* renamed from: l */
    public int f229421l = 0;

    /* renamed from: m */
    public gi.b f229422m = null;

    /* renamed from: n */
    public gi.a[] f229423n = null;

    /* renamed from: o */
    public gi.a[] f229424o = null;

    public void a(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    i iVar = new i(new BufferedInputStream(fileInputStream));
                    iVar.a(new d(this));
                    fileInputStream.getChannel().position(0L);
                    iVar.a(new f(this));
                    fileInputStream.getChannel().position(0L);
                    iVar.a(new b(this, new l(bufferedOutputStream2)));
                    try {
                        bufferedOutputStream2.close();
                    } catch (Throwable unused) {
                    }
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable unused4) {
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            fileInputStream = null;
        }
    }
}
