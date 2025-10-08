package c.t.m.sapp.c;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public static int f18857a;

    /* renamed from: d, reason: collision with root package name */
    public Context f18860d;

    /* renamed from: f, reason: collision with root package name */
    public String f18862f;

    /* renamed from: b, reason: collision with root package name */
    public final int f18858b = 30000;

    /* renamed from: c, reason: collision with root package name */
    public final int f18859c = 20000;

    /* renamed from: e, reason: collision with root package name */
    public List<a> f18861e = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f18863g = false;

    public c(Context context) {
        this.f18862f = null;
        this.f18860d = context;
        this.f18862f = this.f18860d.getFilesDir().getAbsolutePath() + File.separator + "TencentLocation_sapp/UpCp";
        File file = new File(this.f18860d.getFilesDir().getAbsolutePath(), "TencentLocation_sapp/UpCp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public final synchronized void a() {
        boolean z16;
        List<a> list = this.f18861e;
        if (list != null && list.size() > 0) {
            f18857a = 1;
            q.i(this.f18860d);
            if (q.d() < 10485760) {
                f18857a = 2;
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<a> it = this.f18861e.iterator();
            boolean z17 = true;
            while (true) {
                z16 = false;
                if (!it.hasNext()) {
                    break;
                }
                a next = it.next();
                if (a(next)) {
                    arrayList.add(next);
                } else {
                    z17 = false;
                }
            }
            if (!z17) {
                f18857a = 2;
                a(arrayList);
                return;
            }
            if (arrayList.size() == this.f18861e.size()) {
                q.c(this.f18860d, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "");
                if (!q.a(this.f18860d, this.f18861e)) {
                    a(arrayList);
                    f18857a = 2;
                    return;
                }
                q.d(this.f18860d, "__SP_UPDATE_TencentLoc_COMP_SDK_VER__sapp_", g.f18882a);
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    a aVar = (a) it5.next();
                    if (!aVar.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                        aVar.f18849c += ShareConstants.DEX_SUFFIX;
                    }
                    File file = new File(this.f18862f, aVar.f18849c);
                    boolean zDelete = file.exists() ? file.delete() : true;
                    File file2 = new File(this.f18862f, aVar.f18849c);
                    boolean zRenameTo = new File(this.f18862f, "tmp__sapp" + aVar.f18849c).renameTo(file2);
                    boolean zA = a(aVar, file2);
                    if (zDelete && zRenameTo && zA) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    q.d(this.f18860d, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "");
                    q.a(this.f18862f);
                    f18857a = 2;
                    return;
                }
                f18857a = 1;
                e.a(this.f18860d).a("CPU", "down suc");
            } else {
                i.a("down load failed");
                e.a(this.f18860d).a("CPU", "down failed");
                a(arrayList);
                f18857a = 2;
            }
        }
    }

    public void b(List<a> list) {
        this.f18861e = list;
        if (f18857a != 1) {
            new Thread(this).start();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        d.a(this.f18860d).b("updatelock_sapp");
        a();
        e.a(this.f18860d).d();
        d.a(this.f18860d).c("updatelock_sapp");
    }

    public final void a(List<a> list) {
        for (a aVar : list) {
            File file = new File(this.f18862f, "tmp__sapp" + aVar.f18849c);
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        }
    }

    public final boolean a(a aVar) {
        byte[] bArrB;
        BufferedOutputStream bufferedOutputStream;
        Exception e16;
        try {
            String str = "https://maplbs-40171.sh.gfp.tencent-cloud.com/Index/" + aVar.f18851e;
            i.a("start down load:" + aVar.f18851e);
            BufferedOutputStream bufferedOutputStream2 = null;
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                if (i16 >= 3) {
                    break;
                }
                byte[] bArrA = o.a(str);
                if (bArrA != null && (bArrB = q.b(l.a(bArrA, "sE0zy%DVqLnXA$hmNZ8NBwcg7FDrvi!q"))) != null) {
                    File file = new File(this.f18862f, "tmp__sapp" + aVar.f18849c);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false), 1024);
                    } catch (Exception e17) {
                        bufferedOutputStream = bufferedOutputStream2;
                        e16 = e17;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        try {
                            bufferedOutputStream.write(bArrB);
                        } catch (Exception e18) {
                            e16 = e18;
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                            e.a(this.f18860d).a("CPU", "failed:" + e16.toString());
                            bufferedOutputStream.close();
                            bufferedOutputStream2 = bufferedOutputStream;
                            q.a(5000L);
                            i16 = i17;
                        }
                        if (a(aVar, file)) {
                            i.a("down load available:" + aVar.f18851e);
                            e.a(this.f18860d).a("CPU", "sud:" + aVar.f18851e);
                            try {
                                bufferedOutputStream.close();
                                return true;
                            } catch (Exception unused) {
                                return true;
                            }
                        }
                        i.a("down load unavailable:" + aVar.f18851e);
                        e.a(this.f18860d).a("CPU", "failed:" + aVar.f18851e);
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception unused2) {
                        }
                        bufferedOutputStream2 = bufferedOutputStream;
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedOutputStream2 = bufferedOutputStream;
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception unused3) {
                        }
                        throw th;
                    }
                }
                q.a(5000L);
                i16 = i17;
            }
        } catch (Throwable unused4) {
        }
        return false;
    }

    public final boolean a(a aVar, File file) throws NoSuchAlgorithmException, IOException {
        if (file != null && file.exists()) {
            int length = (int) file.length();
            String strA = q.a(file);
            if (aVar.f18850d == length && aVar.f18851e.equals(strA)) {
                return true;
            }
        }
        return false;
    }
}
