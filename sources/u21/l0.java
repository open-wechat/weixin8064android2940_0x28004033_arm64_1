package u21;

import android.text.TextUtils;
import android.util.Xml;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes8.dex */
public class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f369154a = Xml.newPullParser();

    public HashMap a(String str) throws XmlPullParserException, IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        XmlPullParser xmlPullParser = this.f369154a;
        HashMap map = new HashMap();
        try {
            xmlPullParser.setInput(byteArrayInputStream, ProtocolPackage.ServerEncoding);
            xmlPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                String name = xmlPullParser.getName();
                if (name == null) {
                    eventType = xmlPullParser.next();
                } else {
                    if (eventType == 2) {
                        w21.a aVar = new w21.a();
                        int attributeCount = xmlPullParser.getAttributeCount();
                        for (int i16 = 0; i16 < attributeCount; i16++) {
                            aVar.f388629b.b(xmlPullParser.getAttributeName(i16), xmlPullParser.getAttributeValue(i16));
                        }
                        int next = xmlPullParser.next();
                        if (next == 2) {
                            map.put(name, aVar);
                            eventType = next;
                        } else if (next == 4) {
                            aVar.f388628a = xmlPullParser.getText().trim();
                            map.put(name, aVar);
                        } else if (next == 3) {
                            map.put(name, aVar);
                        }
                    }
                    eventType = xmlPullParser.next();
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
        return map;
    }

    public t21.c b(InputStream inputStream) {
        t21.c cVar;
        synchronized (l0.class) {
            t21.c cVar2 = null;
            try {
                this.f369154a.setInput(inputStream, ProtocolPackage.ServerEncoding);
                int eventType = this.f369154a.getEventType();
                cVar = new t21.c();
                t21.l lVar = null;
                while (eventType != 1) {
                    if (eventType == 2) {
                        String name = this.f369154a.getName();
                        if ("major".equalsIgnoreCase(name)) {
                            String strNextText = this.f369154a.nextText();
                            if (!TextUtils.isEmpty(strNextText)) {
                                cVar.f360306d = Integer.parseInt(strNextText);
                            }
                        } else if ("minor".equalsIgnoreCase(name)) {
                            String strNextText2 = this.f369154a.nextText();
                            if (!TextUtils.isEmpty(strNextText2)) {
                                cVar.f360307e = Integer.parseInt(strNextText2);
                            }
                        } else if ("deviceType".equalsIgnoreCase(name)) {
                            cVar.f360308f = this.f369154a.nextText();
                        } else if ("friendlyName".equalsIgnoreCase(name)) {
                            cVar.f360309g = this.f369154a.nextText();
                        } else if ("UDN".equalsIgnoreCase(name)) {
                            cVar.f360311i = this.f369154a.nextText();
                        } else if ("manufacturer".equalsIgnoreCase(name)) {
                            cVar.f360310h = this.f369154a.nextText();
                        } else if ("service".equalsIgnoreCase(name)) {
                            lVar = new t21.l();
                        } else if ("serviceType".equalsIgnoreCase(name)) {
                            if (lVar != null) {
                                lVar.f360334a = this.f369154a.nextText();
                            }
                        } else if ("serviceId".equalsIgnoreCase(name)) {
                            if (lVar != null) {
                                lVar.f360335b = this.f369154a.nextText();
                            }
                        } else if ("controlURL".equalsIgnoreCase(name)) {
                            if (lVar != null) {
                                lVar.f360337d = this.f369154a.nextText();
                            }
                        } else if ("eventSubURL".equalsIgnoreCase(name)) {
                            if (lVar != null) {
                                lVar.f360338e = this.f369154a.nextText();
                            }
                        } else if ("SCPDURL".equalsIgnoreCase(name) && lVar != null) {
                            lVar.f360336c = this.f369154a.nextText();
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        try {
                            if ("service".equalsIgnoreCase(this.f369154a.getName()) && lVar != null) {
                                cVar.f360312j.add(lVar);
                                lVar = null;
                            }
                        } catch (IOException | XmlPullParserException unused) {
                            cVar2 = cVar;
                            cVar = cVar2;
                            return cVar;
                        }
                    }
                    eventType = this.f369154a.next();
                }
            } catch (IOException | XmlPullParserException unused2) {
            }
        }
        return cVar;
    }

    public w21.b c(String str) {
        w21.b bVar = null;
        if (str == null) {
            return null;
        }
        if (str.startsWith("NOTIFY") || str.startsWith("HTTP")) {
            bVar = new w21.b();
            String[] strArrSplit = str.split(APLogFileUtil.SEPARATOR_LINE);
            if (strArrSplit.length > 0) {
                String[] strArrSplit2 = strArrSplit[0].split(" ");
                if (strArrSplit2[0].startsWith("HTTP")) {
                    bVar.b("VERSION", strArrSplit2[0]);
                    bVar.b("RESPONSE_CODE", strArrSplit2[1]);
                    bVar.b("RESPONSE_DESCRIPTION", strArrSplit2[2]);
                } else {
                    bVar.b("METHOD", strArrSplit2[0]);
                    bVar.b("PATH", strArrSplit2[1]);
                    bVar.b("VERSION", strArrSplit2[2]);
                }
            }
            for (int i16 = 1; i16 < strArrSplit.length; i16++) {
                String str2 = strArrSplit[i16];
                int iIndexOf = str2.indexOf(":");
                bVar.b(str2.substring(0, iIndexOf).toUpperCase(), str2.substring(iIndexOf + 1, str2.length()).trim());
            }
        }
        return bVar;
    }
}
