package tw4;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import android.util.StringBuilderPrinter;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes13.dex */
public class h6 extends SurfaceTexture {

    /* renamed from: a */
    public SurfaceTexture f367671a;

    public h6(int i16) {
        super(i16);
        this.f367671a = null;
    }

    public static String a() {
        String str;
        StringBuilder sb6 = new StringBuilder(256);
        StringBuilderPrinter stringBuilderPrinter = new StringBuilderPrinter(sb6);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        stringBuilderPrinter.println("#accinfo.revision=" + com.tencent.mm.sdk.platformtools.z.f182620e);
        stringBuilderPrinter.println("#accinfo.build=" + com.tencent.mm.sdk.platformtools.z.f182618c + ":" + com.tencent.mm.sdk.platformtools.z.f182617b + ":" + com.tencent.mm.sdk.platformtools.a0.f181947b);
        StringBuilder sb7 = new StringBuilder("#accinfo.env=");
        sb7.append(vs4.c.f385905a ? "f" : "b");
        sb7.append(":");
        sb7.append(Thread.currentThread().getName());
        sb7.append(":");
        sb7.append(vs4.c.f385906b);
        stringBuilderPrinter.println(sb7.toString());
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            StatFs statFs2 = new StatFs(vj0.b.f0());
            str = String.format("%dMB %s:%d:%d:%d %s:%d:%d:%d", Integer.valueOf(((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryClass()), Environment.getDataDirectory().getAbsolutePath(), Integer.valueOf(statFs.getBlockSize()), Integer.valueOf(statFs.getBlockCount()), Integer.valueOf(statFs.getAvailableBlocks()), vj0.b.f0(), Integer.valueOf(statFs2.getBlockSize()), Integer.valueOf(statFs2.getBlockCount()), Integer.valueOf(statFs2.getAvailableBlocks()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSurfaceTextureWrap", "check data size failed :%s", e16.getMessage());
            str = "";
        }
        stringBuilderPrinter.println("#accinfo.data=" + str);
        Date date = new Date();
        stringBuilderPrinter.println("#accinfo.crashTime=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.getDefault()).format(date));
        stringBuilderPrinter.println("#crashContent=");
        return sb6.toString();
    }

    @Override // android.graphics.SurfaceTexture
    public void attachToGLContext(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, attachToGLContext", null);
        this.f367671a.attachToGLContext(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Boolean, java.lang.Object] */
    @Override // android.graphics.SurfaceTexture
    public void detachFromGLContext() {
        boolean z16;
        String str = " detect texture problem error code = 0, detach = false, and error = ";
        String str2 = "DetachFromGLContext";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, detachFromGLContext", null);
        try {
            this.f367671a.detachFromGLContext();
            z16 = false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e16, "%s", "detect texture problem, RuntimeException detachFromGLContext");
            z16 = true;
        }
        if (z16) {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    Method declaredMethod = SurfaceTexture.class.getDeclaredMethod("nativeDetachFromGLContext", new Class[0]);
                                    declaredMethod.setAccessible(true);
                                    int iIntValue = ((Integer) declaredMethod.invoke(this.f367671a, new Object[0])).intValue();
                                    String str3 = a() + " detect texture problem error code = " + iIntValue + ", detach = true, and error = " + z16;
                                    vs4.c.b(Base64.encodeToString(str3.getBytes(), 2), "DetachFromGLContext");
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str3, null);
                                    Integer numValueOf = Integer.valueOf(iIntValue);
                                    Boolean bool = Boolean.TRUE;
                                    ?? ValueOf = Boolean.valueOf(z16);
                                    ?? r06 = {numValueOf, bool, ValueOf};
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r06);
                                    str = r06;
                                    str2 = ValueOf;
                                } catch (IllegalAccessException e17) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e17, "%s", "detect texture problem, IllegalAccessException");
                                    String str4 = a() + " detect texture problem error code = 0, detach = false, and error = " + z16;
                                    vs4.c.b(Base64.encodeToString(str4.getBytes(), 2), "DetachFromGLContext");
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str4, null);
                                    Boolean bool2 = Boolean.FALSE;
                                    ?? ValueOf2 = Boolean.valueOf(z16);
                                    ?? r07 = {0, bool2, ValueOf2};
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r07);
                                    str = r07;
                                    str2 = ValueOf2;
                                }
                            } catch (IllegalArgumentException e18) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e18, "%s", "detect texture problem, IllegalArgumentException");
                                String str5 = a() + " detect texture problem error code = 0, detach = false, and error = " + z16;
                                vs4.c.b(Base64.encodeToString(str5.getBytes(), 2), "DetachFromGLContext");
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str5, null);
                                Boolean bool3 = Boolean.FALSE;
                                ?? ValueOf3 = Boolean.valueOf(z16);
                                ?? r08 = {0, bool3, ValueOf3};
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r08);
                                str = r08;
                                str2 = ValueOf3;
                            }
                        } catch (NoSuchMethodException e19) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e19, "%s", "detect texture problem, NoSuchMethodException");
                            String str6 = a() + " detect texture problem error code = 0, detach = false, and error = " + z16;
                            vs4.c.b(Base64.encodeToString(str6.getBytes(), 2), "DetachFromGLContext");
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str6, null);
                            Boolean bool4 = Boolean.FALSE;
                            ?? ValueOf4 = Boolean.valueOf(z16);
                            ?? r09 = {0, bool4, ValueOf4};
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r09);
                            str = r09;
                            str2 = ValueOf4;
                        }
                    } catch (InvocationTargetException e26) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e26, "%s", "detect texture problem, InvocationTargetException");
                        String str7 = a() + " detect texture problem error code = 0, detach = false, and error = " + z16;
                        vs4.c.b(Base64.encodeToString(str7.getBytes(), 2), "DetachFromGLContext");
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str7, null);
                        Boolean bool5 = Boolean.FALSE;
                        ?? ValueOf5 = Boolean.valueOf(z16);
                        ?? r010 = {0, bool5, ValueOf5};
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r010);
                        str = r010;
                        str2 = ValueOf5;
                    }
                } catch (Exception e27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSurfaceTextureWrap", e27, "%s", "detect texture problem, Exception");
                    String str8 = a() + " detect texture problem error code = 0, detach = false, and error = " + z16;
                    vs4.c.b(Base64.encodeToString(str8.getBytes(), 2), "DetachFromGLContext");
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str8, null);
                    Boolean bool6 = Boolean.FALSE;
                    ?? ValueOf6 = Boolean.valueOf(z16);
                    ?? r011 = {0, bool6, ValueOf6};
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", r011);
                    str = r011;
                    str2 = ValueOf6;
                }
            } catch (Throwable th6) {
                String str9 = a() + str + z16;
                vs4.c.b(Base64.encodeToString(str9.getBytes(), 2), str2);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSurfaceTextureWrap", str9, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, err %s hasDetach %s hasError %s", 0, Boolean.FALSE, Boolean.valueOf(z16));
                throw th6;
            }
        }
    }

    public boolean equals(Object obj) {
        return this.f367671a.equals(obj);
    }

    @Override // android.graphics.SurfaceTexture
    public long getTimestamp() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, getTimestamp", null);
        return this.f367671a.getTimestamp();
    }

    @Override // android.graphics.SurfaceTexture
    public void getTransformMatrix(float[] fArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, getTransformMatrix", null);
        this.f367671a.getTransformMatrix(fArr);
    }

    public int hashCode() {
        return this.f367671a.hashCode();
    }

    @Override // android.graphics.SurfaceTexture
    public void release() {
        super.release();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, release", null);
        this.f367671a.release();
    }

    @Override // android.graphics.SurfaceTexture
    public void releaseTexImage() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, releaseTexImage", null);
        this.f367671a.releaseTexImage();
    }

    @Override // android.graphics.SurfaceTexture
    public void setDefaultBufferSize(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, setDefaultBufferSize", null);
        this.f367671a.setDefaultBufferSize(i16, i17);
    }

    @Override // android.graphics.SurfaceTexture
    public void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, setOnFrameAvailableListener", null);
        this.f367671a.setOnFrameAvailableListener(onFrameAvailableListener);
    }

    public String toString() {
        return this.f367671a.toString();
    }

    @Override // android.graphics.SurfaceTexture
    public void updateTexImage() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSurfaceTextureWrap", "detect texture problem, updateTexImage", null);
        this.f367671a.updateTexImage();
    }
}
