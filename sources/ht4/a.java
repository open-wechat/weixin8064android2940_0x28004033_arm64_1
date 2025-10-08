package ht4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Properties f264813a;

    /* renamed from: b, reason: collision with root package name */
    public final String f264814b;

    public a(String str) throws IOException {
        InputStream inputStreamF = null;
        this.f264813a = null;
        this.f264814b = null;
        Properties properties = new Properties();
        this.f264813a = properties;
        this.f264814b = str;
        try {
            inputStreamF = w6.F(str);
            properties.load(inputStreamF);
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException e16) {
                    m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str, e16.getLocalizedMessage());
                }
            }
        } catch (Throwable th6) {
            try {
                m2.e("MicroMsg.ReadConfig", "Read File: %s Failed. [%s]", str, th6.getLocalizedMessage());
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e17) {
                        m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str, e17.getLocalizedMessage());
                    }
                }
            } catch (Throwable th7) {
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e18) {
                        m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str, e18.getLocalizedMessage());
                    }
                }
                throw th7;
            }
        }
    }

    public static Long b(String str, String str2) {
        String strC = new a(str).c(str2);
        if (strC == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strC));
        } catch (Exception e16) {
            m2.e("MicroMsg.ReadConfig", "getLongValue ParseLong : %s Failed. [%s]", strC, e16.getLocalizedMessage());
            return null;
        }
    }

    public Integer a(String str) {
        String strC = c(str);
        if (strC == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strC));
        } catch (Exception e16) {
            m2.e("MicroMsg.ReadConfig", "getIntegerValue ParseInteger : %s Failed. [%s]", strC, e16.getLocalizedMessage());
            return null;
        }
    }

    public String c(String str) {
        Properties properties = this.f264813a;
        if (properties == null || !properties.containsKey(str)) {
            return null;
        }
        return properties.getProperty(str);
    }

    public boolean d(String str, String str2) {
        String str3 = this.f264814b;
        OutputStream outputStream = null;
        try {
            try {
                OutputStream outputStreamL = w6.L(str3, false);
                Properties properties = this.f264813a;
                properties.setProperty(str, str2);
                properties.store(outputStreamL, "");
                if (outputStreamL == null) {
                    return true;
                }
                try {
                    outputStreamL.close();
                    return true;
                } catch (IOException e16) {
                    m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str3, e16.getLocalizedMessage());
                    return true;
                }
            } catch (Throwable th6) {
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (IOException e17) {
                        m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str3, e17.getLocalizedMessage());
                    }
                }
                throw th6;
            }
        } catch (Exception e18) {
            m2.e("MicroMsg.ReadConfig", "Write File: %s Failed. [%s]", str3, e18.getLocalizedMessage());
            if (0 != 0) {
                try {
                    outputStream.close();
                } catch (IOException e19) {
                    m2.e("MicroMsg.ReadConfig", "Close File: %s Failed. [%s]", str3, e19.getLocalizedMessage());
                }
            }
            return false;
        }
    }
}
