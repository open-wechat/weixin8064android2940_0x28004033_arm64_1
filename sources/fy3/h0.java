package fy3;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import pw3.x0;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsWsFoldDetailUI f234158d;

    /* renamed from: e */
    public final /* synthetic */ i0 f234159e;

    public h0(i0 i0Var, SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f234159e = i0Var;
        this.f234158d = snsWsFoldDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String str2 = "run";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
        SnsWsFoldDetailUI snsWsFoldDetailUI = this.f234158d;
        if (snsWsFoldDetailUI.f157916z) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
            return;
        }
        if (snsWsFoldDetailUI.f157906p != null) {
            Cursor cursorH2 = l4.ic().H2(snsWsFoldDetailUI.f157906p, x0.s0(snsWsFoldDetailUI.f157904n), x0.s0(snsWsFoldDetailUI.f157905o));
            ArrayList arrayList = new ArrayList();
            if (cursorH2 == null) {
                m2.s("MicroMsg.SnsWsFoldDetailAdapter", "cursor == null", null);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
                return;
            }
            if (!cursorH2.moveToFirst()) {
                cursorH2.close();
                m2.s("MicroMsg.SnsWsFoldDetailAdapter", "cursor.moveToFirst == false", null);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
                return;
            }
            if (snsWsFoldDetailUI.f157916z) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
                return;
            }
            do {
                try {
                    SnsInfo snsInfo = new SnsInfo();
                    snsInfo.convertFrom(cursorH2);
                    arrayList.add(snsInfo);
                } catch (Throwable th6) {
                    th = th6;
                    str = str2;
                }
            } while (cursorH2.moveToNext());
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                SnsInfo snsInfo2 = (SnsInfo) it.next();
                int i17 = size;
                Iterator it5 = it;
                str = str2;
                try {
                    arrayList2.add(x0.C0(snsInfo2, s5.e(snsInfo2), this.f234158d, this.f234159e.a(), i16 < size, snsWsFoldDetailUI.f157901h, snsWsFoldDetailUI.f157908r, snsWsFoldDetailUI.f157910t, snsWsFoldDetailUI.f157911u, snsWsFoldDetailUI.f157912v));
                    i16++;
                    size = i17;
                    it = it5;
                    str2 = str;
                } catch (Throwable th7) {
                    th = th7;
                    cursorH2.close();
                    SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
                    throw th;
                }
            }
            str = str2;
            m2.j("MicroMsg.SnsWsFoldDetailAdapter", "loadData finish, snsInfoList.size:%s, structlist.size:%s", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()));
            l4.sd().post(new g0(this, arrayList2));
            cursorH2.close();
            str2 = str;
        }
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1");
    }
}
