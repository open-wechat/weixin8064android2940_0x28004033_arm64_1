package nh;

import android.content.Context;
import android.content.res.XmlResourceParser;
import com.eclipsesource.mmv8.Platform;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes11.dex */
public final class p1 {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f311297b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f311298c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public n1[] f311299a;

    public double a(String str) {
        HashMap map = f311297b;
        if (map.containsKey(str)) {
            return ((Double) map.get(str)).doubleValue();
        }
        HashMap map2 = f311298c;
        if (map2.containsKey(str)) {
            return ((Double[]) map2.get(str))[0].doubleValue();
        }
        return 0.0d;
    }

    public double b(String str, int i16) {
        HashMap map = f311297b;
        if (map.containsKey(str)) {
            return ((Double) map.get(str)).doubleValue();
        }
        HashMap map2 = f311298c;
        if (map2.containsKey(str)) {
            Double[] dArr = (Double[]) map2.get(str);
            if (dArr.length > i16 && i16 >= 0) {
                return dArr[i16].doubleValue();
            }
            if (i16 >= 0 && dArr.length != 0) {
                return dArr[dArr.length - 1].doubleValue();
            }
        }
        return 0.0d;
    }

    public double c(String str) {
        int length;
        if (f311297b.containsKey(str)) {
            length = 1;
        } else {
            HashMap map = f311298c;
            length = map.containsKey(str) ? ((Double[]) map.get(str)).length : 0;
        }
        if (length <= 0) {
            return a(str);
        }
        double dB = 0.0d;
        for (int i16 = 0; i16 < length; i16++) {
            dB += b(str, i16);
        }
        return dB / length;
    }

    public void d() {
        HashMap map = f311298c;
        if (!map.containsKey("cpu.clusters.cores")) {
            this.f311299a = new n1[1];
            HashMap map2 = f311297b;
            this.f311299a[0] = new n1("cpu.core_speeds.cluster0", "cpu.cluster_power.cluster0", "cpu.core_power.cluster0", map2.containsKey("cpu.clusters.cores") ? (int) Math.round(((Double) map2.get("cpu.clusters.cores")).doubleValue()) : 1, null);
            return;
        }
        Double[] dArr = (Double[]) map.get("cpu.clusters.cores");
        this.f311299a = new n1[dArr.length];
        for (int i16 = 0; i16 < dArr.length; i16++) {
            int iRound = (int) Math.round(dArr[i16].doubleValue());
            this.f311299a[i16] = new n1("cpu.core_speeds.cluster" + i16, "cpu.cluster_power.cluster" + i16, "cpu.core_power.cluster" + i16, iRound, null);
        }
    }

    public void e(Context context, File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, null);
                    g(context, xmlPullParserNewPullParser);
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused) {
                    }
                } catch (Exception e16) {
                    e = e16;
                    throw new RuntimeException("Error reading file " + file + ": " + e.getMessage(), e);
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public void f(Context context, String str) {
        XmlResourceParser xml = null;
        try {
            try {
                xml = context.getResources().getXml(context.getResources().getIdentifier(str, "xml", Platform.ANDROID));
                g(context, xml);
                try {
                    xml.close();
                } catch (Exception unused) {
                }
            } catch (Exception e16) {
                throw new RuntimeException("Error reading res " + str + ": " + e16.getMessage(), e16);
            }
        } catch (Throwable th6) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }

    public final void g(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        HashMap map;
        HashMap map2;
        int integer;
        ArrayList arrayList = new ArrayList();
        try {
            o1.a(xmlPullParser, TPReportKeys.Common.COMMON_DEVICE_NAME);
            boolean z16 = false;
            String attributeValue = null;
            while (true) {
                int next = xmlPullParser.next();
                if (next == 2 || next == 1) {
                    String name = xmlPullParser.getName();
                    double dDoubleValue = 0.0d;
                    map = f311297b;
                    map2 = f311298c;
                    if (name == null) {
                        break;
                    }
                    if (z16 && !name.equals("value")) {
                        map2.put(attributeValue, (Double[]) arrayList.toArray(new Double[arrayList.size()]));
                        z16 = false;
                    }
                    if (name.equals("array")) {
                        arrayList.clear();
                        attributeValue = xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        z16 = true;
                    } else if (name.equals("item") || name.equals("value")) {
                        String attributeValue2 = !z16 ? xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) : null;
                        if (xmlPullParser.next() == 4) {
                            try {
                                dDoubleValue = Double.valueOf(xmlPullParser.getText()).doubleValue();
                            } catch (NumberFormatException unused) {
                            }
                            if (name.equals("item")) {
                                map.put(attributeValue2, Double.valueOf(dDoubleValue));
                            } else if (z16) {
                                arrayList.add(Double.valueOf(dDoubleValue));
                            }
                        }
                    }
                }
            }
            if (z16) {
                map2.put(attributeValue, (Double[]) arrayList.toArray(new Double[arrayList.size()]));
            }
            int[] iArr = {context.getResources().getIdentifier("config_bluetooth_idle_cur_ma", "integer", Platform.ANDROID), context.getResources().getIdentifier("config_bluetooth_rx_cur_ma", "integer", Platform.ANDROID), context.getResources().getIdentifier("config_bluetooth_tx_cur_ma", "integer", Platform.ANDROID), context.getResources().getIdentifier("config_bluetooth_operating_voltage_mv", "integer", Platform.ANDROID)};
            String[] strArr = {"bluetooth.controller.idle", "bluetooth.controller.rx", "bluetooth.controller.tx", "bluetooth.controller.voltage"};
            for (int i16 = 0; i16 < 4; i16++) {
                String str = strArr[i16];
                if ((!map.containsKey(str) || ((Double) map.get(str)).doubleValue() <= 0.0d) && (integer = context.getResources().getInteger(iArr[i16])) > 0) {
                    map.put(str, Double.valueOf(integer));
                }
            }
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        } catch (XmlPullParserException e17) {
            throw new RuntimeException(e17);
        }
    }
}
