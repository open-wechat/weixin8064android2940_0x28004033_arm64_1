package dd2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.l4;
import ht4.e0;
import ht4.i0;
import java.util.ArrayList;
import nt0.kc;
import x52.nl;

/* loaded from: classes9.dex */
public class l extends y52.h {

    /* renamed from: e */
    public final i0 f210257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i0 i0Var) {
        super(i0Var, z52.k.N, "FinderLiveNotifyExposureInfo", l4.f250738v);
        e0 e0Var = z52.k.N;
        this.f210257e = i0Var;
    }

    public z52.k G0(long j16) {
        Cursor cursorJ = this.f210257e.j("select *, rowid from FinderLiveNotifyExposureInfo where msgId = " + j16, null);
        z52.k kVar = new z52.k();
        kVar.field_msgId = j16;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                kVar.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        return kVar;
    }

    public z52.k O0(String str) {
        Cursor cursorJ = this.f210257e.j("select *, rowid from FinderLiveNotifyExposureInfo where revokeId = '" + str + "'", null);
        z52.k kVar = new z52.k();
        kVar.field_revokeId = str;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                kVar.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        return kVar;
    }

    public ArrayList R0() {
        ArrayList arrayList = new ArrayList();
        nl nlVar = nl.f420402a;
        long jIntValue = ((Integer) ((o32.g) ((oh5.n) nl.f420479j4).getValue()).p()).intValue();
        m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "[getLast48HourItem] duration = " + jIntValue, null);
        Cursor cursorJ = this.f210257e.j("select *, rowid from FinderLiveNotifyExposureInfo where insertTime > " + (((long) kc.e()) - jIntValue), null);
        while (cursorJ.moveToNext()) {
            z52.k kVar = new z52.k();
            kVar.convertFrom(cursorJ);
            arrayList.add(kVar);
        }
        cursorJ.close();
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            sb6.append(((z52.k) arrayList.get(i16)).field_tipsId);
            sb6.append(",");
        }
        m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "[getLast48HourItem] result = " + ((Object) sb6), null);
        return arrayList;
    }

    public void S0(long j16, int i16) {
        z52.k kVarG0 = G0(j16);
        m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "updateLiveStatus ,msgId = " + j16 + ", liveStatus = " + i16, null);
        if (kVarG0.systemRowid != -1) {
            kVarG0.field_liveStatus = i16;
            updateNotify(kVarG0, false, new String[0]);
        }
    }

    public boolean x0(long j16) {
        z52.k kVarG0 = G0(j16);
        m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "[delByMsgId] msgId = " + j16 + ",tipsId = " + kVarG0.field_tipsId, null);
        long j17 = kVarG0.systemRowid;
        if (j17 != -1) {
            return deleteNotify(j17, false);
        }
        return false;
    }
}
