package wy4;

import com.tencent.mm.autogen.mmdata.rpt.MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ph5.c0;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f418211a = new q();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f418212b;

    static {
        new ArrayList();
        f418212b = new HashMap();
    }

    public final void a(int i16, int i17, float f16) {
        m2.j("MicroMsg.VideoScaleReporter", "addAction >> " + i16 + ", " + i17 + ", " + f16, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i17);
        sb6.append(';');
        sb6.append(f16);
        String string = sb6.toString();
        HashMap map = f418212b;
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(i16));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(string);
        map.put(Integer.valueOf(i16), arrayList);
    }

    public final void b(int i16) {
        m2.j("MicroMsg.VideoScaleReporter", "report >> " + i16, null);
        HashMap map = f418212b;
        if (map.isEmpty()) {
            m2.j("MicroMsg.VideoScaleReporter", "report >> no action", null);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct = new MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct();
            mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56034e = ((Number) entry.getKey()).intValue();
            mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56033d = i16;
            ArrayList arrayList = (ArrayList) entry.getValue();
            StringBuilder sb6 = new StringBuilder();
            int i17 = 0;
            for (Object obj : arrayList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                sb6.append((String) obj);
                if (i17 < arrayList.size() - 1) {
                    sb6.append("#");
                }
                i17 = i18;
            }
            mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56035f = mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.b("ActionAndScales", sb6.toString(), true);
            mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.k();
        }
        map.clear();
    }
}
