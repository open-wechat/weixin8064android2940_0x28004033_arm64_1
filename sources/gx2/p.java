package gx2;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireActiveStruct;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireClickReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireDropReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireFormatInputEnterReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireTipsShowReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import sn0.g0;

/* loaded from: classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f256812a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f256813b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f256814c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f256815d = new ConcurrentHashMap();

    public void a(long j16, hx2.a aVar, hx2.a aVar2, boolean z16, int i16) {
        if (j16 < 0 || aVar == null) {
            return;
        }
        this.f256812a.put(Long.valueOf(j16), new Pair(aVar.field_username, aVar.field_key));
        this.f256813b.put(Long.valueOf(j16), Boolean.valueOf(z16));
        this.f256815d.put(Long.valueOf(j16), new o(this, aVar, aVar2, i16));
    }

    public void b(hx2.a aVar, String str, String str2) {
        if (aVar == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireReportManager", "reportSolitaireActive() groupSolitatire == null", null);
            return;
        }
        i8 i8VarCh = g0.ch(str2, aVar.field_firstMsgId);
        if (i8VarCh == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireReportManager", "reportSolitaireActive() msg==null key:%s", aVar.field_key);
            return;
        }
        if (aVar.field_msgSvrId == 0) {
            aVar.field_msgSvrId = i8VarCh.P0();
            ((cx2.e) n0.c(cx2.e.class)).fa().e1(aVar, true);
        }
        c(aVar, true, str, aVar.field_msgSvrId);
    }

    public final void c(hx2.a aVar, boolean z16, String str, long j16) {
        if (j16 == 0) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireReportManager", "reportSolitaireActive() MsgSvrId==0 key:%s", aVar.field_key);
            return;
        }
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireReportManager", "reportSolitaireActive() MsgSvrId==%s key:%s", Long.valueOf(j16), aVar.field_key);
        SolitaireActiveStruct solitaireActiveStruct = new SolitaireActiveStruct();
        solitaireActiveStruct.f57908l = solitaireActiveStruct.b("Identifier", aVar.field_key, true);
        solitaireActiveStruct.f57900d = solitaireActiveStruct.b("ChatName", aVar.field_username, true);
        solitaireActiveStruct.f57901e = solitaireActiveStruct.b("LaunchUserName", aVar.field_creator, true);
        if (z16) {
            solitaireActiveStruct.f57902f = solitaireActiveStruct.b("MsgUserName", str, true);
        } else {
            solitaireActiveStruct.f57902f = solitaireActiveStruct.b("MsgUserName", aVar.field_creator, true);
        }
        solitaireActiveStruct.f57903g = j16;
        if (aVar.L == 1) {
            solitaireActiveStruct.f57904h = aVar.H.length();
        }
        solitaireActiveStruct.f57905i = aVar.f265583J.length();
        solitaireActiveStruct.f57906j = aVar.I.length();
        if (z16) {
            solitaireActiveStruct.f57907k = 1L;
        } else {
            solitaireActiveStruct.f57907k = 2L;
        }
        solitaireActiveStruct.k();
    }

    public void d(hx2.a aVar, int i16, int i17) {
        SolitaireClickReportStruct solitaireClickReportStruct = new SolitaireClickReportStruct();
        solitaireClickReportStruct.f57913h = solitaireClickReportStruct.b("Identifier", aVar.field_key, true);
        solitaireClickReportStruct.f57909d = solitaireClickReportStruct.b("ChatName", aVar.field_username, true);
        solitaireClickReportStruct.f57910e = aVar.field_msgSvrId;
        solitaireClickReportStruct.f57911f = i16;
        solitaireClickReportStruct.f57912g = i17;
        solitaireClickReportStruct.k();
    }

    public void e(hx2.a aVar, int i16) {
        if (aVar == null) {
            return;
        }
        SolitaireDropReportStruct solitaireDropReportStruct = new SolitaireDropReportStruct();
        solitaireDropReportStruct.f57918h = solitaireDropReportStruct.b("Identifier", aVar.field_key, true);
        solitaireDropReportStruct.f57914d = solitaireDropReportStruct.b("ChatName", aVar.field_username, true);
        solitaireDropReportStruct.f57915e = solitaireDropReportStruct.b("LaunchUserName", aVar.field_creator, true);
        solitaireDropReportStruct.f57916f = aVar.field_msgSvrId;
        solitaireDropReportStruct.f57917g = i16;
        solitaireDropReportStruct.k();
    }

    public void f(List list, int i16) {
        if (list == null && list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e((hx2.a) it.next(), i16);
        }
    }

    public void g(hx2.a aVar, int i16, int i17, boolean z16) {
        SolitaireFormatInputEnterReportStruct solitaireFormatInputEnterReportStruct = new SolitaireFormatInputEnterReportStruct();
        solitaireFormatInputEnterReportStruct.f57924i = solitaireFormatInputEnterReportStruct.b("Identifier", aVar.field_key, true);
        solitaireFormatInputEnterReportStruct.f57919d = solitaireFormatInputEnterReportStruct.b("ChatName", aVar.field_username, true);
        solitaireFormatInputEnterReportStruct.f57920e = aVar.field_msgSvrId;
        solitaireFormatInputEnterReportStruct.f57921f = i16;
        solitaireFormatInputEnterReportStruct.f57922g = i17;
        if (z16) {
            solitaireFormatInputEnterReportStruct.f57923h = 2L;
        } else {
            solitaireFormatInputEnterReportStruct.f57923h = 1L;
        }
        solitaireFormatInputEnterReportStruct.k();
    }

    public void h(String str, int i16) {
        SolitaireTipsShowReportStruct solitaireTipsShowReportStruct = new SolitaireTipsShowReportStruct();
        solitaireTipsShowReportStruct.f57930d = solitaireTipsShowReportStruct.b("ChatName", str, true);
        solitaireTipsShowReportStruct.f57931e = i16;
        solitaireTipsShowReportStruct.k();
    }

    public void i(hx2.a aVar, hx2.a aVar2, int i16) {
        if (aVar == null) {
            return;
        }
        ((t0) t0.f344539d).g(new l(this, aVar2, aVar, i16));
    }
}
