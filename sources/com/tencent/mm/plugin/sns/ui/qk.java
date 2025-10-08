package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class qk extends bk {
    public Cursor A;
    public int B;
    public int C;
    public boolean D;
    public final /* synthetic */ SnsMsgUIWithRelevance E;

    /* renamed from: z */
    public Cursor f160383z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(SnsMsgUIWithRelevance snsMsgUIWithRelevance, Context context, com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        super(snsMsgUIWithRelevance, context, q1Var);
        this.E = snsMsgUIWithRelevance;
        this.f160383z = null;
        this.A = null;
        this.D = false;
        o();
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk
    public boolean H() {
        SnsMethodCalculate.markStartTimeMs("showAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        SnsMethodCalculate.markEndTimeMs("showAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return false;
    }

    public Cursor J(int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        int iM = M();
        int iK = K();
        int i18 = 0;
        boolean z16 = iM > 0;
        boolean z17 = iK > 0;
        int i19 = (z16 && this.D) ? 1 : 0;
        if (z17 && this.D) {
            i18 = 1;
        }
        if (i19 == 1 && i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return null;
        }
        if (z16 && i16 >= i19 && i16 < iM + i19) {
            Cursor cursor = this.f160383z;
            if (cursor == null || !cursor.moveToPosition(i16 - i19)) {
                SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
                return null;
            }
            Cursor cursor2 = this.f160383z;
            SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return cursor2;
        }
        if (i18 == 1 && i16 == iM + i19) {
            SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return null;
        }
        if (!z17 || i16 < (i17 = i19 + iM + i18) || i16 >= i17 + iK) {
            SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return null;
        }
        Cursor cursor3 = this.A;
        if (cursor3 == null || !cursor3.moveToPosition(((i16 - i19) - iM) - i18)) {
            SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return null;
        }
        Cursor cursor4 = this.A;
        SnsMethodCalculate.markEndTimeMs("getCurCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return cursor4;
    }

    public int K() {
        Cursor cursor;
        SnsMethodCalculate.markStartTimeMs("getFriendsUnReadCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        if (this.C < 0 && (cursor = this.A) != null) {
            this.C = cursor.getCount();
        }
        int i16 = this.C;
        SnsMethodCalculate.markEndTimeMs("getFriendsUnReadCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return i16;
    }

    public com.tencent.mm.plugin.sns.storage.q1 L(int i16) throws Exception {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        Map map = this.f196427g;
        if (map != null) {
            com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) ((HashMap) map).get(Integer.valueOf(i16));
            if (q1Var != null) {
                SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
                return q1Var;
            }
        }
        Cursor cursorJ = J(i16);
        if (cursorJ == null) {
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return null;
        }
        if (this.f196427g == null) {
            com.tencent.mm.plugin.sns.storage.q1 q1VarX = x((com.tencent.mm.plugin.sns.storage.q1) this.f196424d, cursorJ);
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return q1VarX;
        }
        com.tencent.mm.plugin.sns.storage.q1 q1VarX2 = x(null, cursorJ);
        ((HashMap) this.f196427g).put(Integer.valueOf(i16), q1VarX2);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return q1VarX2;
    }

    public int M() {
        Cursor cursor;
        SnsMethodCalculate.markStartTimeMs("getToMeUnReadCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        if (this.B < 0 && (cursor = this.f160383z) != null) {
            this.B = cursor.getCount();
        }
        int i16 = this.B;
        SnsMethodCalculate.markEndTimeMs("getToMeUnReadCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return i16;
    }

    @Override // com.tencent.mm.ui.r9
    public void c() {
        SnsMethodCalculate.markStartTimeMs("closeCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        Cursor cursor = this.f160383z;
        if (cursor != null) {
            cursor.close();
        }
        this.B = -1;
        Cursor cursor2 = this.A;
        if (cursor2 != null) {
            cursor2.close();
        }
        this.C = -1;
        Map map = this.f196427g;
        if (map != null) {
            map.clear();
        }
        SnsMethodCalculate.markEndTimeMs("closeCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        int iM = M();
        int iK = K();
        int i16 = 0;
        if (iM > 0) {
            i16 = (this.D ? 1 : 0) + iM + 0;
        }
        if (iK > 0) {
            i16 = i16 + iK + (this.D ? 1 : 0);
        }
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return i16;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i16) throws Exception {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        com.tencent.mm.plugin.sns.storage.q1 q1VarL = L(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return q1VarL;
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk, com.tencent.mm.ui.r9, android.widget.Adapter
    public long getItemId(int i16) throws Exception {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        com.tencent.mm.plugin.sns.storage.q1 q1VarL = L(i16);
        if (q1VarL == null) {
            SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return 0L;
        }
        long j16 = q1VarL.field_snsID;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return j16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        rk rkVar;
        rk rkVar2;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        int iM = M();
        int iK = K();
        boolean z16 = false;
        boolean z17 = iM > 0;
        boolean z18 = iK > 0;
        int i17 = (z17 && this.D) ? 1 : 0;
        if (z18 && this.D) {
            z16 = true;
        }
        if (i17 == 1 && i16 == 0) {
            SnsMethodCalculate.markStartTimeMs("getToMeTitleView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            if (view == null || !(view.getTag() instanceof rk)) {
                view = com.tencent.mm.ui.ad.b(this.f196425e).inflate(R.layout.ec9, (ViewGroup) null);
                rkVar2 = new rk();
                rkVar2.f160464a = (TextView) view.findViewById(R.id.txf);
                view.setTag(rkVar2);
            } else {
                rkVar2 = (rk) view.getTag();
            }
            if (rkVar2 != null) {
                rkVar2.f160464a.setText(R.string.o9m);
            }
            SnsMethodCalculate.markEndTimeMs("getToMeTitleView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return view;
        }
        if (!z16 || i16 != iM + i17) {
            View view2 = super.getView(i16, view, viewGroup);
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            return view2;
        }
        SnsMethodCalculate.markStartTimeMs("getFriendsTitleView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        if (view == null || !(view.getTag() instanceof rk)) {
            view = com.tencent.mm.ui.ad.b(this.f196425e).inflate(R.layout.ec9, (ViewGroup) null);
            rkVar = new rk();
            rkVar.f160464a = (TextView) view.findViewById(R.id.txf);
            view.setTag(rkVar);
        } else {
            rkVar = (rk) view.getTag();
        }
        if (rkVar != null) {
            rkVar.f160464a.setText(R.string.o9d);
        }
        SnsMethodCalculate.markEndTimeMs("getFriendsTitleView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public Object k(int i16, Object obj) throws Exception {
        com.tencent.mm.plugin.sns.storage.q1 q1VarX;
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) obj;
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        Cursor cursorJ = J(i16);
        if (cursorJ == null) {
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            q1VarX = null;
        } else {
            q1VarX = x(q1Var, cursorJ);
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        }
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return q1VarX;
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk, com.tencent.mm.ui.r9
    public void q() throws Throwable {
        int i16;
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        int iG1 = com.tencent.mm.plugin.sns.model.l4.Qb().G1(1);
        if (iG1 >= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUIWithRelevance", "adapter resetToMeCursor toMeUnreadCnt = %d", Integer.valueOf(iG1));
            Cursor cursorG1 = com.tencent.mm.plugin.sns.model.l4.Qb().g1(1);
            SnsMethodCalculate.markStartTimeMs("setToMeCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            this.f160383z = cursorG1;
            this.B = -1;
            SnsMethodCalculate.markEndTimeMs("setToMeCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        }
        int iG12 = com.tencent.mm.plugin.sns.model.l4.Qb().G1(2);
        if (iG12 >= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUIWithRelevance", "adapter resetFriendsCursor friendsUnreadCnt = %d", Integer.valueOf(iG12));
            Cursor cursorG12 = com.tencent.mm.plugin.sns.model.l4.Qb().g1(2);
            SnsMethodCalculate.markStartTimeMs("setFriendsCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
            this.A = cursorG12;
            this.C = -1;
            SnsMethodCalculate.markEndTimeMs("setFriendsCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        }
        int i17 = iG1 + iG12;
        if (iG1 > 0 && iG12 > 0) {
            this.D = true;
        }
        SnsMethodCalculate.markStartTimeMs("updateMainTitle", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        this.E.b7();
        if (!this.D && M() > 0) {
            SnsMethodCalculate.markStartTimeMs("getMyInteractionMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
            SnsMethodCalculate.markEndTimeMs("getMyInteractionMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
            i16 = R.string.o9l;
        } else if (this.D || K() <= 0) {
            i16 = R.string.jcy;
        } else {
            SnsMethodCalculate.markStartTimeMs("getMutualFriendMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
            SnsMethodCalculate.markEndTimeMs("getMutualFriendMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
            i16 = R.string.o9k;
        }
        com.tencent.mm.plugin.appbrand.utils.s4.b(new pk(this, i16));
        SnsMethodCalculate.markEndTimeMs("updateMainTitle", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        u(i17);
        notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk
    public int t() {
        SnsMethodCalculate.markStartTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        SnsMethodCalculate.markEndTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return 0;
    }

    @Override // com.tencent.mm.plugin.sns.ui.bk
    public int y() {
        SnsMethodCalculate.markStartTimeMs("getShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        int count = getCount();
        SnsMethodCalculate.markEndTimeMs("getShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance");
        return count;
    }
}
