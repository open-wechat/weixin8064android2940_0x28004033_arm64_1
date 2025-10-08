package ky2;

import com.tencent.mm.app.b5;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* loaded from: classes10.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final File f294553a = new File(vj0.b.e(), "patch_ver_history.bin");

    /* renamed from: b, reason: collision with root package name */
    public static boolean f294554b = false;

    /* renamed from: c, reason: collision with root package name */
    public static int f294555c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f294556d = 0;

    public static void a() throws Throwable {
        DataInputStream dataInputStream;
        Throwable th6;
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(f294553a)));
        } catch (FileNotFoundException unused) {
        } catch (Throwable th7) {
            dataInputStream = null;
            th6 = th7;
        }
        try {
            f294555c = dataInputStream.readInt();
            f294556d = dataInputStream.readInt();
        } catch (FileNotFoundException unused2) {
            dataInputStream2 = dataInputStream;
            try {
                f294555c = Integer.decode(vj0.a.f383343c).intValue();
                int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
                f294556d = i16;
                b(f294555c, i16);
                x8.v1(dataInputStream2);
                return;
            } catch (Throwable th8) {
                dataInputStream = dataInputStream2;
                th = th8;
                x8.v1(dataInputStream);
                throw th;
            }
        } catch (Throwable th9) {
            th6 = th9;
            try {
                b5.d("MicroMsg.TinkerRollbackStatistic", th6, "[-] Fail to load base and patch clientversion.", new Object[0]);
                f294555c = Integer.decode(vj0.a.f383343c).intValue();
                f294556d = com.tencent.mm.sdk.platformtools.z.f182623h;
                x8.v1(dataInputStream);
            } catch (Throwable th10) {
                th = th10;
                x8.v1(dataInputStream);
                throw th;
            }
        }
        x8.v1(dataInputStream);
    }

    public static void b(int i16, int i17) {
        DataOutputStream dataOutputStream;
        File file = f294553a;
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        DataOutputStream dataOutputStream2 = null;
        try {
            dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            dataOutputStream.writeInt(i16);
            dataOutputStream.writeInt(i17);
            dataOutputStream.flush();
            x8.v1(dataOutputStream);
        } catch (Throwable th7) {
            th = th7;
            dataOutputStream2 = dataOutputStream;
            try {
                b5.d("MicroMsg.TinkerRollbackStatistic", th, "[-] Fail to store base clientversion[%s] and patch clientversion[%s]", Integer.valueOf(i16), Integer.valueOf(i17));
            } finally {
                x8.v1(dataOutputStream2);
            }
        }
    }
}
