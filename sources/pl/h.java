package pl;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* loaded from: classes8.dex */
public abstract class h {
    public static Serializable a(String str) throws IOException {
        if (x8.K0(str)) {
            return null;
        }
        System.currentTimeMillis();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(URLDecoder.decode(str, rv.f32703b).getBytes(KindaConfigCacheStg.SAVE_CHARSET));
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Serializable serializable = (Serializable) objectInputStream.readObject();
        objectInputStream.close();
        byteArrayInputStream.close();
        System.currentTimeMillis();
        return serializable;
    }

    public static String b(Serializable serializable) throws IOException {
        if (serializable == null) {
            return "";
        }
        System.currentTimeMillis();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(serializable);
        String strEncode = URLEncoder.encode(byteArrayOutputStream.toString(KindaConfigCacheStg.SAVE_CHARSET), rv.f32703b);
        objectOutputStream.close();
        byteArrayOutputStream.close();
        System.currentTimeMillis();
        return strEncode;
    }
}
