package com.tencent.mm.plugin.scanner.model;

import com.google.android.gms.common.Scopes;
import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes9.dex */
public final class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final y2 f149794a = new y2();

    public void a(String str) throws XmlPullParserException, IOException {
        String text;
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        int eventType = xmlPullParserNewPullParser.getEventType();
        String str2 = "";
        while (true) {
            y2 y2Var = this.f149794a;
            if (eventType == 1) {
                y2.f149764v = y2Var;
                return;
            }
            if (eventType == 1) {
                y2.f149764v = y2Var;
            } else if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if (name.equals(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
                    y2Var.f149765a = new w2(xmlPullParserNewPullParser.getAttributeValue(null, "firstName"), xmlPullParserNewPullParser.getAttributeValue(null, "middleName"), xmlPullParserNewPullParser.getAttributeValue(null, "lastName"));
                } else if (name.equals("address")) {
                    y2Var.f149770f = b(xmlPullParserNewPullParser);
                } else if (name.equals("deliveryAddress")) {
                    y2Var.f149771g = b(xmlPullParserNewPullParser);
                } else if (name.equals("homeAddress")) {
                    y2Var.f149772h = b(xmlPullParserNewPullParser);
                } else if (name.equals("workAddress")) {
                    y2Var.f149773i = b(xmlPullParserNewPullParser);
                } else if (name.equals("photo")) {
                    c(xmlPullParserNewPullParser);
                    y2Var.getClass();
                } else if (name.equals("logo")) {
                    y2Var.f149768d = c(xmlPullParserNewPullParser);
                } else if (name.equals("sound")) {
                    c(xmlPullParserNewPullParser);
                    y2Var.getClass();
                }
                str2 = name;
            } else if (eventType == 4 && (text = xmlPullParserNewPullParser.getText()) != null && text.trim().length() > 0) {
                String strTrim = text.trim();
                if (str2.equals("nickName")) {
                    y2Var.f149766b = strTrim;
                } else if (str2.equals("photoUrl")) {
                    y2Var.f149767c = strTrim;
                } else if (str2.equals("birthday")) {
                    y2Var.f149769e = strTrim;
                } else if (str2.equals("mobilePhoneNumber")) {
                    if (y2Var.f149774j == null) {
                        y2Var.f149774j = new ArrayList();
                    }
                    if (strTrim != null && !((ArrayList) y2Var.f149774j).contains(strTrim)) {
                        ((ArrayList) y2Var.f149774j).add(strTrim);
                    }
                } else if (str2.equals("homePhoneNumber")) {
                    if (y2Var.f149775k == null) {
                        y2Var.f149775k = new ArrayList();
                    }
                    if (strTrim != null && !((ArrayList) y2Var.f149775k).contains(strTrim)) {
                        ((ArrayList) y2Var.f149775k).add(strTrim);
                    }
                } else if (str2.equals("workPhoneNumber")) {
                    if (y2Var.f149776l == null) {
                        y2Var.f149776l = new ArrayList();
                    }
                    if (strTrim != null && !((ArrayList) y2Var.f149776l).contains(strTrim)) {
                        ((ArrayList) y2Var.f149776l).add(strTrim);
                    }
                } else if (str2.equals("telAVPhoneNumber")) {
                    if (y2Var.f149777m == null) {
                        y2Var.f149777m = new ArrayList();
                    }
                    if (strTrim != null && !((ArrayList) y2Var.f149777m).contains(strTrim)) {
                        ((ArrayList) y2Var.f149777m).add(strTrim);
                    }
                } else if (str2.equals("phoneNumber")) {
                    if (y2Var.f149778n == null) {
                        y2Var.f149778n = new ArrayList();
                    }
                    if (strTrim != null && !((ArrayList) y2Var.f149778n).contains(strTrim)) {
                        ((ArrayList) y2Var.f149778n).add(strTrim);
                    }
                } else if (str2.equals(Scopes.EMAIL)) {
                    y2Var.f149779o = strTrim;
                } else if (str2.equals(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                    y2Var.f149780p = strTrim;
                } else if (str2.equals("role")) {
                    y2Var.f149781q = strTrim;
                } else if (str2.equals("agent")) {
                    y2Var.f149782r = strTrim;
                } else if (str2.equals("note")) {
                    y2Var.f149783s = strTrim;
                } else if (str2.equals("url")) {
                    y2Var.f149784t = strTrim;
                } else if (str2.equals("organization")) {
                    y2Var.f149785u = strTrim;
                }
            }
            eventType = xmlPullParserNewPullParser.next();
        }
    }

    public final v2 b(XmlPullParser xmlPullParser) {
        return new v2(xmlPullParser.getAttributeValue(null, "postOfficeBox"), xmlPullParser.getAttributeValue(null, "extendedAddress"), xmlPullParser.getAttributeValue(null, "street"), xmlPullParser.getAttributeValue(null, TencentExtraKeys.LOCATION_KEY_LOCALITY), xmlPullParser.getAttributeValue(null, "region"), xmlPullParser.getAttributeValue(null, "postalCode"), xmlPullParser.getAttributeValue(null, "country"));
    }

    public final x2 c(XmlPullParser xmlPullParser) {
        return new x2(xmlPullParser.getAttributeValue(null, "type"), xmlPullParser.getAttributeValue(null, "buffer"));
    }
}
