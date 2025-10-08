package dh;

import android.content.Context;
import android.content.res.XmlResourceParser;
import com.eclipsesource.mmv8.Platform;
import com.tencent.shadow.core.common.HostConstants;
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
public class n1 {

    /* renamed from: b */
    public static n1 f211410b;

    /* renamed from: c */
    public static final HashMap f211411c = new HashMap();

    /* renamed from: d */
    public static final HashMap f211412d = new HashMap();

    /* renamed from: e */
    public static final Object f211413e = new Object();

    /* renamed from: f */
    public static String f211414f = Platform.UNKNOWN;

    /* renamed from: a */
    public l1[] f211415a;

    public n1(Context context) {
        synchronized (f211413e) {
            if (f211411c.size() == 0 && f211412d.size() == 0) {
                try {
                    m(context);
                } catch (IOException e16) {
                    vi.j.f("PowerProfile", "Failed to read power values: " + e16, new Object[0]);
                }
                k();
            } else {
                k();
            }
        }
    }

    public static n1 j(Context context) {
        n1 n1Var;
        synchronized (f211413e) {
            try {
                if (f211410b == null) {
                    n1 n1Var2 = new n1(context);
                    n1Var2.q();
                    f211410b = n1Var2;
                }
                n1Var = f211410b;
            } catch (Throwable th6) {
                throw new IOException("Compat err: " + th6.getMessage(), th6);
            }
        }
        return n1Var;
    }

    public double a(String str) {
        HashMap map = f211411c;
        if (map.containsKey(str)) {
            return ((Double) map.get(str)).doubleValue();
        }
        HashMap map2 = f211412d;
        if (map2.containsKey(str)) {
            return ((Double[]) map2.get(str))[0].doubleValue();
        }
        return 0.0d;
    }

    public double b(String str, int i16) {
        HashMap map = f211411c;
        if (map.containsKey(str)) {
            return ((Double) map.get(str)).doubleValue();
        }
        HashMap map2 = f211412d;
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

    public double c(int i16) {
        if (i16 < 0) {
            return 0.0d;
        }
        l1[] l1VarArr = this.f211415a;
        if (i16 < l1VarArr.length) {
            return a(l1VarArr[i16].f211400b);
        }
        return 0.0d;
    }

    public double d(int i16, int i17) {
        if (i16 < 0) {
            return 0.0d;
        }
        l1[] l1VarArr = this.f211415a;
        if (i16 < l1VarArr.length) {
            return b(l1VarArr[i16].f211401c, i17);
        }
        return 0.0d;
    }

    public double e(String str) {
        int iH = h(str);
        if (iH <= 0) {
            return a(str);
        }
        double dB = 0.0d;
        for (int i16 = 0; i16 < iH; i16++) {
            dB += b(str, i16);
        }
        return dB / iH;
    }

    public int f(int i16) {
        if (i16 < 0) {
            return -1;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            l1[] l1VarArr = this.f211415a;
            if (i17 >= l1VarArr.length) {
                return -2;
            }
            int i19 = l1VarArr[i17].f211402d;
            if (i19 + i18 >= i16 + 1) {
                return i17;
            }
            i18 += i19;
            i17++;
        }
    }

    public int g() {
        int i16 = 0;
        int i17 = 0;
        while (true) {
            l1[] l1VarArr = this.f211415a;
            if (i16 >= l1VarArr.length) {
                return i17;
            }
            i17 += l1VarArr[i16].f211402d;
            i16++;
        }
    }

    public int h(String str) {
        if (f211411c.containsKey(str)) {
            return 1;
        }
        HashMap map = f211412d;
        if (map.containsKey(str)) {
            return ((Double[]) map.get(str)).length;
        }
        return 0;
    }

    public int i(int i16) {
        if (i16 < 0) {
            return 0;
        }
        l1[] l1VarArr = this.f211415a;
        if (i16 >= l1VarArr.length) {
            return 0;
        }
        HashMap map = f211412d;
        if (map.containsKey(l1VarArr[i16].f211399a)) {
            return ((Double[]) map.get(this.f211415a[i16].f211399a)).length;
        }
        return 1;
    }

    public void k() {
        HashMap map = f211412d;
        if (!map.containsKey("cpu.clusters.cores")) {
            this.f211415a = new l1[1];
            HashMap map2 = f211411c;
            this.f211415a[0] = new l1("cpu.core_speeds.cluster0", "cpu.cluster_power.cluster0", "cpu.core_power.cluster0", map2.containsKey("cpu.clusters.cores") ? (int) Math.round(((Double) map2.get("cpu.clusters.cores")).doubleValue()) : 1, null);
            return;
        }
        Double[] dArr = (Double[]) map.get("cpu.clusters.cores");
        this.f211415a = new l1[dArr.length];
        for (int i16 = 0; i16 < dArr.length; i16++) {
            int iRound = (int) Math.round(dArr[i16].doubleValue());
            this.f211415a[i16] = new l1("cpu.core_speeds.cluster" + i16, "cpu.cluster_power.cluster" + i16, "cpu.core_power.cluster" + i16, iRound, null);
        }
    }

    public boolean l() {
        try {
            q();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final void m(Context context) throws Throwable {
        HashMap map = f211412d;
        HashMap map2 = f211411c;
        Exception exc = null;
        try {
            o(context, "power_profile");
            k();
            q();
            f211414f = HostConstants.FRAMEWORK_APPID;
            e = null;
        } catch (Exception e16) {
            e = e16;
            vi.j.f("PowerProfile", "read from framework failed: " + e, new Object[0]);
            map2.clear();
            map.clear();
        }
        if (e != null) {
            try {
                n(context, (File) new k1(this).call());
                k();
                q();
                f211414f = "custom";
                e = null;
            } catch (Exception e17) {
                e = e17;
                vi.j.f("PowerProfile", "read from custom failed: " + e, new Object[0]);
                map2.clear();
                map.clear();
            }
        }
        if (e != null) {
            try {
                o(context, "power_profile_test");
                k();
                q();
                f211414f = "test";
            } catch (Exception e18) {
                exc = e18;
                vi.j.f("PowerProfile", "read from test failed: " + exc, new Object[0]);
                map2.clear();
                map.clear();
            }
        } else {
            exc = e;
        }
        if (exc != null) {
            throw new IOException("readPowerValuesCompat failed", exc);
        }
    }

    public void n(Context context, File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, null);
                    p(context, xmlPullParserNewPullParser);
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

    public void o(Context context, String str) {
        XmlResourceParser xml = null;
        try {
            try {
                xml = context.getResources().getXml(context.getResources().getIdentifier(str, "xml", Platform.ANDROID));
                p(context, xml);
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

    public final void p(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        HashMap map;
        HashMap map2;
        int integer;
        ArrayList arrayList = new ArrayList();
        try {
            m1.a(xmlPullParser, TPReportKeys.Common.COMMON_DEVICE_NAME);
            boolean z16 = false;
            String attributeValue = null;
            while (true) {
                int next = xmlPullParser.next();
                if (next == 2 || next == 1) {
                    String name = xmlPullParser.getName();
                    double dDoubleValue = 0.0d;
                    map = f211411c;
                    map2 = f211412d;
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

    public n1 q() throws IOException {
        if (this.f211415a.length <= 0) {
            throw new IOException("Invalid cpu clusters: " + this.f211415a.length);
        }
        for (int i16 = 0; i16 < this.f211415a.length; i16++) {
            if (i(i16) <= 0) {
                throw new IOException("Invalid cpu cluster speed-steps: cluster = " + i16 + ", steps = " + i(i16));
            }
        }
        int iO = m.o();
        int iG = g();
        if (iO == iG) {
            return this;
        }
        throw new IOException("Unmatched cpu core num, sys = " + iO + ", profile = " + iG);
    }
}
