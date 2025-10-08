package c.t.m.sapp.c;

import com.google.android.gms.gcm.Task;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes11.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public String f18917a = "WriterAndReader";

    /* renamed from: b, reason: collision with root package name */
    public File f18918b;

    public r(String str) {
        this.f18918b = null;
        this.f18918b = new File(str);
    }

    public boolean a(byte[] bArr, boolean z16) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            if (!this.f18918b.exists()) {
                File file = new File(this.f18918b.getParent());
                if (!file.exists()) {
                    file.mkdirs();
                    this.f18918b.createNewFile();
                }
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.f18918b, z16);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            } catch (Exception unused2) {
                fileOutputStream = fileOutputStream2;
                try {
                    fileOutputStream.close();
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = fileOutputStream2;
                try {
                    fileOutputStream.close();
                } catch (Exception unused4) {
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public String a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = null;
        try {
            try {
                if (this.f18918b.exists()) {
                    FileInputStream fileInputStream2 = new FileInputStream(this.f18918b.getAbsolutePath());
                    try {
                        byte[] bArr = new byte[Task.EXTRAS_LIMIT_BYTES];
                        while (true) {
                            int i16 = fileInputStream2.read(bArr);
                            if (i16 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i16);
                        }
                        byteArrayOutputStream.close();
                        String str2 = new String(byteArrayOutputStream.toByteArray());
                        fileInputStream2.close();
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                        return str2;
                    } catch (Exception unused3) {
                        fileInputStream = fileInputStream2;
                        try {
                            fileInputStream.close();
                        } catch (Exception unused4) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused5) {
                        }
                        try {
                            fileInputStream.close();
                        } catch (Exception unused6) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused7) {
                        }
                        return str;
                    } catch (Throwable th6) {
                        th = th6;
                        fileInputStream = fileInputStream2;
                        try {
                            fileInputStream.close();
                        } catch (Exception unused8) {
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Exception unused9) {
                            throw th;
                        }
                    }
                }
                try {
                    try {
                        throw null;
                    } catch (Exception unused10) {
                        byteArrayOutputStream.close();
                        return str;
                    }
                } catch (Exception unused11) {
                    return str;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception unused12) {
        }
    }
}
