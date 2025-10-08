package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.r9;

/* loaded from: classes10.dex */
public class t0 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ IPCallAllRecordUI f134534o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(IPCallAllRecordUI iPCallAllRecordUI, Context context) {
        super(context, null);
        this.f134534o = iPCallAllRecordUI;
        r(true);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        bz2.l lVar = (bz2.l) obj;
        if (lVar == null) {
            lVar = new bz2.l();
        }
        lVar.convertFrom(cursor);
        return lVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f134534o.getLayoutInflater().inflate(R.layout.bly, viewGroup, false);
            s0 s0Var = new s0(this);
            s0Var.f134525a = (TextView) view.findViewById(R.id.l_z);
            s0Var.f134526b = (TextView) view.findViewById(R.id.f42762la1);
            s0Var.f134527c = (TextView) view.findViewById(R.id.f42763la2);
            view.setTag(s0Var);
        }
        bz2.l lVar = (bz2.l) getItem(i16);
        s0 s0Var2 = (s0) view.getTag();
        s0Var2.f134526b.setText(cz2.c.c(lVar.field_phonenumber));
        long j16 = lVar.field_duration;
        if (j16 > 0) {
            s0Var2.f134527c.setText(cz2.f.a(j16));
        } else {
            s0Var2.f134527c.setText(cz2.f.h(lVar.field_status));
        }
        s0Var2.f134525a.setText(cz2.f.b(lVar.field_calltime));
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    @Override // com.tencent.mm.ui.r9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q() {
        /*
            r10 = this;
            com.tencent.mm.plugin.ipcall.ui.IPCallAllRecordUI r0 = r10.f134534o
            java.lang.String r1 = r0.f134078f
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L2e
            java.lang.String r0 = r0.f134078f
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto L13
            goto L51
        L13:
            bz2.d r1 = com.tencent.mm.plugin.ipcall.model.r.aa()
            bz2.c r0 = r1.O0(r0)
            if (r0 == 0) goto L51
            long r0 = r0.systemRowid
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L51
            bz2.m r2 = com.tencent.mm.plugin.ipcall.model.r.Ba()
            android.database.Cursor r0 = r2.x0(r0)
            goto L52
        L2e:
            java.lang.String r1 = r0.f134077e
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L51
            bz2.m r1 = com.tencent.mm.plugin.ipcall.model.r.Ba()
            java.lang.String r0 = r0.f134077e
            ht4.i0 r2 = r1.f18744d
            java.lang.String r3 = "IPCallRecord"
            java.lang.String[] r4 = bz2.m.f18743f
            java.lang.String r5 = "phonenumber=?"
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r8 = 0
            java.lang.String r9 = "calltime desc"
            android.database.Cursor r0 = r2.l(r3, r4, r5, r6, r7, r8, r9)
            goto L52
        L51:
            r0 = 0
        L52:
            r10.s(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.ui.t0.q():void");
    }
}
