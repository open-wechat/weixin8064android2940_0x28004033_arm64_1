package com.tencent.thumbplayer.core.downloadproxy.utils;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* loaded from: classes11.dex */
public class TPDLProxyUtils {
    private static final String FILE_NAME = "TPDLProxyUtils";

    public static String byteArrayToString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(bArr, rv.f32703b);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "byteArrayToString failed, error:" + th6.toString());
            return "";
        }
    }

    public static String losePackageCheck(int i16) {
        String strSubstring;
        String strSubstring2 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ping -c " + i16 + " www.qq.com").getInputStream()));
            strSubstring = "";
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains(" packet loss")) {
                        strSubstring2 = line.substring(10 + line.indexOf("received, "), line.indexOf("%") + 1);
                    }
                    if (line.contains("avg")) {
                        int iIndexOf = line.indexOf("/", 20);
                        strSubstring = line.substring(iIndexOf + 1, line.indexOf(".", iIndexOf));
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            strSubstring = "";
        }
        return strSubstring2 + ";" + strSubstring;
    }

    public static int objectToInt(Object obj, int i16) {
        if (obj == null) {
            return i16;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "object to int failed, error:" + th6.toString());
            return i16;
        }
    }

    public static long objectToLong(Object obj, long j16) {
        if (obj == null) {
            return j16;
        }
        try {
            return ((Long) obj).longValue();
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "object to long failed, error:" + th6.toString());
            return j16;
        }
    }

    public static String serialize(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
        }
        try {
            objectOutputStream.writeObject(obj);
            String string = byteArrayOutputStream.toString(KindaConfigCacheStg.SAVE_CHARSET);
            try {
                objectOutputStream.close();
            } catch (Throwable th8) {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "obj serialize to string  objectOutputStream close, error:" + th8.toString());
            }
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th9) {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "obj serialize to string byteArrayOutputStream close, error:" + th9.toString());
            }
            return string;
        } catch (Throwable th10) {
            th = th10;
            objectOutputStream2 = objectOutputStream;
            try {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize obj, error:" + th.toString());
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (Throwable th11) {
                        TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "obj serialize to string  objectOutputStream close, error:" + th11.toString());
                    }
                }
                try {
                    byteArrayOutputStream.close();
                    return "";
                } catch (Throwable th12) {
                    TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "obj serialize to string byteArrayOutputStream close, error:" + th12.toString());
                    return "";
                }
            } finally {
            }
        }
    }

    public static Object serializeToObject(String str) {
        ObjectInputStream objectInputStream;
        ByteArrayInputStream byteArrayInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } catch (Throwable th6) {
                th = th6;
                objectInputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            objectInputStream = null;
            byteArrayInputStream = null;
        }
        try {
            Object object = objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (Throwable th8) {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize to obj objectInputStream close, error:" + th8.toString());
            }
            try {
                byteArrayInputStream.close();
            } catch (Throwable th9) {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize to obj byteArrayInputStream close, error:" + th9.toString());
            }
            return object;
        } catch (Throwable th10) {
            th = th10;
            try {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize to obj , error:" + th.toString());
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (Throwable th11) {
                        TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize to obj objectInputStream close, error:" + th11.toString());
                    }
                }
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th12) {
                        TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "serialize to obj byteArrayInputStream close, error:" + th12.toString());
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
