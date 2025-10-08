package t54;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.cb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qg;
import ja0.i0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import p64.z0;
import ph5.n0;

/* loaded from: classes10.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static int f361621d;

    /* renamed from: a, reason: collision with root package name */
    public final Context f361625a;

    /* renamed from: b, reason: collision with root package name */
    public int f361626b;

    /* renamed from: c, reason: collision with root package name */
    public static final d0 f361620c = new d0(null);

    /* renamed from: e, reason: collision with root package name */
    public static final LinkedList f361622e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public static final LinkedList f361623f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public static String f361624g = "";

    public e0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f361625a = context;
    }

    public final ArrayList a(LinkedList historyData) {
        String strR;
        int i16;
        kotlin.jvm.internal.o.g(historyData, "historyData");
        int iC = c();
        m2.j("MicroMsg.TopicSelfItemHelper", "dealTextStatusHistoryData >> " + this.f361626b + ", " + iC + ", 7, " + historyData.size(), null);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        int i17 = calendar.get(6);
        Iterator it = historyData.iterator();
        while (it.hasNext()) {
            b64.f fVar = (b64.f) it.next();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(fVar.field_CreateTime * 1000);
            int i18 = calendar2.get(6);
            int actualMaximum = i17 - i18;
            if (actualMaximum < 0) {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(fVar.field_CreateTime * 1000);
                actualMaximum = (calendar3.getActualMaximum(6) - i18) + i17;
            }
            if (map.containsKey(Integer.valueOf(actualMaximum))) {
                Object obj = map.get(Integer.valueOf(actualMaximum));
                kotlin.jvm.internal.o.d(obj);
                ((ArrayList) obj).add(fVar);
            } else {
                if (map.size() >= iC || actualMaximum + 1 > 7) {
                    m2.j("MicroMsg.TopicSelfItemHelper", "match Size " + iC + ", " + map.size() + ", " + actualMaximum, null);
                    break;
                }
                Integer numValueOf = Integer.valueOf(actualMaximum);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(fVar);
                map.put(numValueOf, arrayList2);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = (ArrayList) entry.getValue();
            Iterator it5 = arrayList5.iterator();
            while (true) {
                boolean z16 = true;
                if (it5.hasNext()) {
                    b64.f fVar2 = (b64.f) it5.next();
                    arrayList4.add(fVar2.field_IconID);
                    String str = fVar2.field_backgroundId;
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        m2.j("MicroMsg.TopicSelfItemHelper", "background is empty >> " + fVar2.field_StatusID, null);
                        String strD = z0.f325517a.d();
                        arrayList3.add(strD);
                        fVar2.field_backgroundId = strD;
                    } else {
                        arrayList3.add(fVar2.field_backgroundId);
                    }
                } else {
                    b64.f fVar3 = (b64.f) n0.V(arrayList5);
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    long j16 = ((b64.f) n0.V(arrayList5)).field_CreateTime * 1000;
                    Context context = this.f361625a;
                    if (iIntValue == 0) {
                        strR = is4.a.r(context, R.string.lpf);
                        kotlin.jvm.internal.o.d(strR);
                    } else if (iIntValue != 1) {
                        Calendar calendar4 = Calendar.getInstance();
                        calendar4.setTimeInMillis(j16);
                        switch (calendar4.get(7)) {
                            case 1:
                                i16 = R.string.lpd;
                                break;
                            case 2:
                                i16 = R.string.lpb;
                                break;
                            case 3:
                                i16 = R.string.lpg;
                                break;
                            case 4:
                                i16 = R.string.lph;
                                break;
                            case 5:
                                i16 = R.string.lpe;
                                break;
                            case 6:
                                i16 = R.string.lpa;
                                break;
                            default:
                                i16 = R.string.lpc;
                                break;
                        }
                        strR = is4.a.r(context, i16);
                        kotlin.jvm.internal.o.f(strR, "getString(...)");
                    } else {
                        strR = is4.a.r(context, R.string.lpi);
                        kotlin.jvm.internal.o.d(strR);
                    }
                    String str2 = strR;
                    int iIntValue2 = ((Number) entry.getKey()).intValue();
                    int i19 = i0.x(fVar3, false, 1, null).f219275s;
                    String field_StatusID = fVar3.field_StatusID;
                    kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
                    arrayList.add(new i64.a(str2, iIntValue2, arrayList4, arrayList3, i19, field_StatusID, fVar3.field_CreateTime));
                }
            }
        }
        return arrayList;
    }

    public final void b(b64.f fVar, ArrayList arrayList) {
        int iC = c();
        int size = arrayList.size() - 1;
        Context context = this.f361625a;
        if (size >= iC && size != 1) {
            eo.l.b(arrayList);
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            i64.e eVar = ((cb) zVar.a((AppCompatActivity) context).a(cb.class)).f163856i;
            if (eVar != null) {
                eVar.f267392f = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(fVar.field_IconID);
        String str = fVar.field_backgroundId;
        if (str == null || str.length() == 0) {
            arrayList2.add(z0.f325517a.d());
        } else {
            arrayList2.add(fVar.field_backgroundId);
        }
        String strR = is4.a.r(context, R.string.lpf);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        arrayList.add(1, new i64.a(strR, 0, arrayList3, arrayList2, i0.x(fVar, false, 1, null).f219275s, "0", fVar.field_CreateTime));
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i64.e eVar2 = ((cb) zVar2.a((AppCompatActivity) context).a(cb.class)).f163856i;
        if (eVar2 == null) {
            return;
        }
        eVar2.f267391e = true;
    }

    public final int c() {
        if (this.f361626b == 0) {
            Context context = this.f361625a;
            int iB = is4.a.b(context, 68);
            int iB2 = is4.a.b(context, 64);
            int iB3 = qg.a(context).f196354a - is4.a.b(context, 72);
            int i16 = iB3 / iB;
            int i17 = iB3 / iB2;
            if (i16 == i17) {
                this.f361626b = i16;
                f361621d = is4.a.b(context, 20);
            } else {
                int iB4 = is4.a.b(context, 48);
                this.f361626b = i17;
                f361621d = (int) ((iB3 / (i17 * 1.0f)) - iB4);
            }
            m2.j("MicroMsg.TopicSelfItemHelper", "getScreenSize >> " + this.f361626b + ' ' + f361621d, null);
        }
        int i18 = this.f361626b;
        if (i18 > 7) {
            return 7;
        }
        return i18;
    }
}
