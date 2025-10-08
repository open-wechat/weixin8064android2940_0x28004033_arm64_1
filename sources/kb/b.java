package kb;

import android.text.TextUtils;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.comm.APIPConfig;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.CharConversionException;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.NotActiveException;
import java.io.NotSerializableException;
import java.io.OptionalDataException;
import java.io.StreamCorruptedException;
import java.io.SyncFailedException;
import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
import java.io.WriteAbortedException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileLockInterruptionException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.UnmappableCharacterException;
import java.util.InvalidPropertiesFormatException;
import java.util.zip.ZipException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes14.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static long f288015a;

    public static int a(IOException iOException) {
        if (iOException instanceof CharConversionException) {
            return -20;
        }
        if (iOException instanceof MalformedInputException) {
            return -21;
        }
        if (iOException instanceof UnmappableCharacterException) {
            return -22;
        }
        if (iOException instanceof ClosedChannelException) {
            return -24;
        }
        if (iOException instanceof EOFException) {
            return -26;
        }
        if (iOException instanceof FileLockInterruptionException) {
            return -27;
        }
        if (iOException instanceof FileNotFoundException) {
            return -28;
        }
        if (iOException instanceof HttpRetryException) {
            return -29;
        }
        if (iOException instanceof ConnectTimeoutException) {
            return -7;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -8;
        }
        if (iOException instanceof InvalidPropertiesFormatException) {
            return -30;
        }
        if (iOException instanceof MalformedURLException) {
            return -3;
        }
        if (iOException instanceof InvalidClassException) {
            return -33;
        }
        if (iOException instanceof InvalidObjectException) {
            return -34;
        }
        if (iOException instanceof NotActiveException) {
            return -35;
        }
        if (iOException instanceof NotSerializableException) {
            return -36;
        }
        if (iOException instanceof OptionalDataException) {
            return -37;
        }
        if (iOException instanceof StreamCorruptedException) {
            return -38;
        }
        if (iOException instanceof WriteAbortedException) {
            return -39;
        }
        if (iOException instanceof ProtocolException) {
            return -40;
        }
        if (iOException instanceof SSLHandshakeException) {
            return -41;
        }
        if (iOException instanceof SSLKeyException) {
            return -42;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -43;
        }
        if (iOException instanceof SSLProtocolException) {
            return -44;
        }
        if (iOException instanceof BindException) {
            return -45;
        }
        if (iOException instanceof ConnectException) {
            return -46;
        }
        if (iOException instanceof NoRouteToHostException) {
            return -47;
        }
        if (iOException instanceof PortUnreachableException) {
            return -48;
        }
        if (iOException instanceof SyncFailedException) {
            return -49;
        }
        if (iOException instanceof UTFDataFormatException) {
            return -50;
        }
        if (iOException instanceof UnknownHostException) {
            return -51;
        }
        if (iOException instanceof UnknownServiceException) {
            return -52;
        }
        if (iOException instanceof UnsupportedEncodingException) {
            return -53;
        }
        return iOException instanceof ZipException ? -54 : -2;
    }

    public static String b() {
        String str = APMidasPayAPI.env;
        return APMidasPayHelper.isPayCenterSDK ? APIPConfig.getDomain(str) : str.equals(APMidasPayAPI.ENV_DEV) ? "dev.api.unipay.qq.com" : str.equals("test") ? "sandbox.api.unipay.qq.com" : "api.unipay.qq.com";
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String[] strArrSplit = str.split("[?]");
        if (strArrSplit.length > 1 && (str3 = strArrSplit[1]) != null) {
            for (String str6 : str3.split("[&]")) {
                String[] strArrSplit2 = str6.split("[=]");
                if (strArrSplit2.length <= 1 || (str4 = strArrSplit2[0]) == null) {
                    str4 = null;
                }
                if (strArrSplit2.length <= 1 || (str5 = strArrSplit2[1]) == null) {
                    str5 = null;
                }
                if (str4 != null && str4.compareToIgnoreCase(str2) == 0) {
                    return str5;
                }
            }
        }
        return null;
    }

    public static boolean d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f288015a < 3000) {
            return true;
        }
        f288015a = jCurrentTimeMillis;
        return false;
    }

    public static String e(String str, int i16) throws UnsupportedEncodingException {
        String strDecode = "";
        if (TextUtils.isEmpty(str)) {
            APLog.w("", "\u89e3\u7801\u5185\u5bb9\u4e3a\u7a7a");
        } else {
            if (i16 <= 0) {
                return str;
            }
            int i17 = 0;
            while (i17 < i16) {
                try {
                    strDecode = URLDecoder.decode(str, ProtocolPackage.ServerEncoding);
                } catch (Exception e16) {
                    APLog.i("urlEncode", e16.toString());
                }
                i17++;
                str = strDecode;
            }
        }
        return strDecode;
    }

    public static String f(String str, int i16) throws UnsupportedEncodingException {
        String strEncode = "";
        if (TextUtils.isEmpty(str)) {
            APLog.i("urlEncode", "\u7f16\u7801\u5185\u5bb9\u4e3a\u7a7a");
        } else {
            if (i16 <= 0) {
                return str;
            }
            int i17 = 0;
            while (i17 < i16) {
                try {
                    strEncode = URLEncoder.encode(str, ProtocolPackage.ServerEncoding);
                } catch (Exception e16) {
                    APLog.i("urlEncode", e16.toString());
                }
                i17++;
                str = strEncode;
            }
        }
        return strEncode;
    }
}
