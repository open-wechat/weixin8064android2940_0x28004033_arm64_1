package sn;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.events.MediaLeakEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.qj;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public abstract class f {

    /* renamed from: a */
    public static int f357570a;

    /* renamed from: b */
    public static int f357571b;

    /* renamed from: c */
    public static final HashMap f357572c = new HashMap();

    /* renamed from: d */
    public static int f357573d = 0;

    /* renamed from: e */
    public static int f357574e = 0;

    /* renamed from: f */
    public static final HashMap f357575f = new HashMap();

    /* renamed from: g */
    public static int f357576g = 0;

    /* renamed from: h */
    public static int f357577h = 0;

    /* renamed from: i */
    public static final HashMap f357578i = new HashMap();

    public static void a() {
        MediaLeakEvent mediaLeakEvent = new MediaLeakEvent();
        int i16 = f357570a - f357571b;
        qj qjVar = mediaLeakEvent.f51839g;
        if (i16 > 1) {
            qjVar.f213918a = true;
            qjVar.f213919b = f357572c.size();
        }
        if (f357576g - f357577h > 1) {
            qjVar.f213920c = true;
            qjVar.f213921d = f357578i.size();
        }
        if (f357573d - f357574e > 1) {
            qjVar.f213922e = true;
            qjVar.f213923f = f357575f.size();
        }
        if (qjVar.f213920c || qjVar.f213918a || qjVar.f213922e) {
            m2.e("MicroMsg.MMAudioManager", "check media leak audio[%b %d] mediaplayer[%b %d] audioRecordLeak [%b %d]", Boolean.valueOf(qjVar.f213918a), Integer.valueOf(qjVar.f213919b), Boolean.valueOf(qjVar.f213920c), Integer.valueOf(qjVar.f213921d), Boolean.valueOf(qjVar.f213922e), Integer.valueOf(qjVar.f213923f));
            mediaLeakEvent.e();
        }
    }

    public static String b() {
        StringBuffer stringBuffer = new StringBuffer("AudioTrack: \r\nleak: ");
        HashMap map = f357572c;
        stringBuffer.append(map.size());
        stringBuffer.append("init: ");
        stringBuffer.append(f357570a);
        stringBuffer.append("release: ");
        stringBuffer.append(f357571b);
        stringBuffer.append("\r\n--------leak map-----------\r\n");
        if (!map.isEmpty()) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                stringBuffer.append((String) it.next());
                stringBuffer.append(APLogFileUtil.SEPARATOR_LINE);
            }
        }
        stringBuffer.append("MediaPlayer: \r\nleak: ");
        HashMap map2 = f357578i;
        stringBuffer.append(map2.size());
        stringBuffer.append("init: ");
        stringBuffer.append(f357576g);
        stringBuffer.append("release: ");
        stringBuffer.append(f357577h);
        stringBuffer.append("\r\n--------leak map-----------\r\n");
        if (!map2.isEmpty()) {
            Iterator it5 = map2.values().iterator();
            while (it5.hasNext()) {
                stringBuffer.append((String) it5.next());
                stringBuffer.append(APLogFileUtil.SEPARATOR_LINE);
            }
        }
        stringBuffer.append("AudioRecord: \r\nleak: ");
        HashMap map3 = f357575f;
        stringBuffer.append(map3.size());
        stringBuffer.append("init: ");
        stringBuffer.append(f357573d);
        stringBuffer.append("release: ");
        stringBuffer.append(f357573d);
        stringBuffer.append("\r\n--------leak map-----------\r\n");
        if (!map3.isEmpty()) {
            Iterator it6 = map3.values().iterator();
            while (it6.hasNext()) {
                stringBuffer.append((String) it6.next());
                stringBuffer.append(APLogFileUtil.SEPARATOR_LINE);
            }
        }
        String string = stringBuffer.toString();
        m2.e("MicroMsg.MMAudioManager", "leak? %s", string);
        return string;
    }
}
