package lr4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyPreferenceBindViewEvent;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.event.IEvent;
import dl.wl;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        String str2;
        String str3;
        int i16;
        int i17;
        boolean z16;
        LinkedHashMap linkedHashMap;
        ra raVar;
        kr2 kr2Var;
        int i18;
        int i19;
        View viewFindViewById;
        NotifyPreferenceBindViewEvent event = (NotifyPreferenceBindViewEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        wl wlVar = event.f51897g;
        if (wlVar == null || (str = wlVar.f214472b) == null || kotlin.jvm.internal.o.b(str, "")) {
            return false;
        }
        mr4.q qVar = mr4.q.f306458a;
        View view = wlVar.f214471a;
        kotlin.jvm.internal.o.f(view, "view");
        String entryKey = wlVar.f214472b;
        kotlin.jvm.internal.o.f(entryKey, "entryKey");
        boolean z17 = wlVar.f214473c;
        ir4.e eVar = ir4.e.f272221a;
        if (!eVar.n()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        kr2 kr2VarE = eVar.e(entryKey);
        ra raVarB = eVar.b(entryKey);
        kr2 kr2VarD = eVar.d(entryKey);
        ra raVarC = eVar.c(entryKey);
        String strH = eVar.h(entryKey);
        if (strH != null) {
            str2 = strH;
        } else if (raVarB != null) {
            strH = raVarB.field_tipsId;
            str2 = strH;
        } else {
            str2 = null;
        }
        String strG = eVar.g(entryKey);
        if (strG == null) {
            str3 = raVarC != null ? raVarC.field_tipsId : null;
        } else {
            str3 = strG;
        }
        jr4.f[] fVarArr = jr4.f.f283254d;
        if (kotlin.jvm.internal.o.b(entryKey, "album_dyna_photo_ui_title")) {
            i16 = 4;
            i17 = 3;
        } else {
            i16 = 0;
            i17 = 0;
        }
        String strConcat = entryKey.concat("_left");
        String strConcat2 = entryKey.concat("_right");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map mapI = eVar.i(entryKey);
        if (mapI != null) {
            linkedHashMap2.putAll(mapI);
        }
        Map mapF = eVar.f(entryKey, raVarB, kr2VarE);
        if (mapF != null) {
            linkedHashMap2.putAll(mapF);
        }
        if (mr4.q.f306459b.contains(entryKey)) {
            int i26 = kotlin.jvm.internal.o.b(entryKey, "find_friends_by_finder") ? 3 : 1;
            i18 = 2;
            View viewFindViewById2 = view.findViewById(R.id.o66);
            if (viewFindViewById2 != null) {
                linkedHashMap = linkedHashMap2;
                if (qVar.a(jCurrentTimeMillis, viewFindViewById2, str2 == null ? strConcat2 : str2, entryKey)) {
                    raVar = raVarC;
                    z16 = z17;
                    kr2Var = kr2VarD;
                    qVar.b(jCurrentTimeMillis, viewFindViewById2, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, 2);
                    i19 = i26;
                } else {
                    z16 = z17;
                }
            } else {
                z16 = z17;
                linkedHashMap = linkedHashMap2;
            }
            raVar = raVarC;
            kr2Var = kr2VarD;
            i19 = i26;
        } else {
            z16 = z17;
            linkedHashMap = linkedHashMap2;
            raVar = raVarC;
            kr2Var = kr2VarD;
            i18 = i16;
            i19 = i17;
        }
        View viewFindViewById3 = view.findViewById(R.id.o58);
        if (viewFindViewById3 != null) {
            if (qVar.a(jCurrentTimeMillis, viewFindViewById3, str3 == null ? strConcat : str3, entryKey)) {
                qVar.b(jCurrentTimeMillis, viewFindViewById3, str3 == null ? strConcat : str3, entryKey, eVar.f(entryKey, raVar, kr2Var), i19);
            }
        }
        View viewFindViewById4 = view.findViewById(R.id.h_s);
        if (viewFindViewById4 != null) {
            if (qVar.a(jCurrentTimeMillis, viewFindViewById4, str2 == null ? strConcat2 : str2, entryKey)) {
                qVar.b(jCurrentTimeMillis, viewFindViewById4, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, i18);
            }
        }
        View viewFindViewById5 = view.findViewById(z16 ? R.id.o59 : R.id.o5_);
        if (viewFindViewById5 != null) {
            if (qVar.a(jCurrentTimeMillis, viewFindViewById5, str2 == null ? strConcat2 : str2, entryKey)) {
                qVar.b(jCurrentTimeMillis, viewFindViewById5, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, i18);
            }
        }
        View viewFindViewById6 = view.findViewById(R.id.o4r);
        if (viewFindViewById6 != null) {
            if (qVar.a(jCurrentTimeMillis, viewFindViewById6, str2 == null ? strConcat2 : str2, entryKey)) {
                qVar.b(jCurrentTimeMillis, viewFindViewById6, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, i18);
            }
        }
        if (!mr4.q.f306460c.contains(entryKey) && (viewFindViewById = view.findViewById(R.id.m4_)) != null) {
            if (qVar.a(jCurrentTimeMillis, viewFindViewById, str2 == null ? strConcat2 : str2, entryKey)) {
                qVar.b(jCurrentTimeMillis, viewFindViewById, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, i18);
            }
        }
        View viewFindViewById7 = view.findViewById(R.id.m47);
        if (viewFindViewById7 == null) {
            return false;
        }
        if (!qVar.a(jCurrentTimeMillis, viewFindViewById7, str2 == null ? strConcat2 : str2, entryKey)) {
            return false;
        }
        qVar.b(jCurrentTimeMillis, viewFindViewById7, str2 == null ? strConcat2 : str2, entryKey, linkedHashMap, i18);
        return false;
    }
}
