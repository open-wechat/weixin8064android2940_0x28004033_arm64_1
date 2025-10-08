package rz1;

import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Base64;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final w f351134d = new w();

    public w() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws CertificateEncodingException {
        byte[] encoded = ((Certificate) obj).getEncoded();
        if (encoded != null) {
            Base64.Encoder encoder = Base64.getEncoder();
            String strEncodeToString = encoder != null ? encoder.encodeToString(encoded) : null;
            if (strEncodeToString != null) {
                return strEncodeToString;
            }
        }
        return "error-cert";
    }
}
