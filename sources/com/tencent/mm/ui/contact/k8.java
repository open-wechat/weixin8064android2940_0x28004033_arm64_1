package com.tencent.mm.ui.contact;

import android.database.Cursor;
import android.database.MergeCursor;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class k8 extends z4 implements ht4.x0 {

    /* renamed from: n */
    public final String f194054n;

    /* renamed from: o */
    public HashMap f194055o;

    /* renamed from: p */
    public SparseArray f194056p;

    /* renamed from: q */
    public Cursor f194057q;

    public k8(String str, MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, j8 j8Var) {
        super((k4) mMBaseSelectContactUI, list, false, z16, false);
        this.f194055o = null;
        this.f194056p = null;
        this.f194054n = str;
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        s();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f194057q.getCount() + this.f194055o.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (this.f194056p.indexOfKey(i16) >= 0) {
            String str = (String) this.f194056p.get(i16);
            com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var.f193980x = str;
            return n0Var;
        }
        int i17 = 0;
        int i18 = i16;
        while (i17 <= this.f194056p.size()) {
            if (this.f194056p.indexOfKey(i18) >= 0) {
                i17++;
            }
            i18--;
            if (i18 < 0) {
                break;
            }
        }
        int i19 = i16 - i17;
        if (!this.f194057q.moveToPosition(i19)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMSelectContactAdapter", "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i19));
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f194057q);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        uVar.f193914e = this.f194114f;
        uVar.f193917h = this.f194115g;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMSelectContactAdapter", "finish!", null);
        Cursor cursor = this.f194057q;
        if (cursor != null) {
            cursor.close();
            this.f194057q = null;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d dVar) {
        return this.f194056p.indexOfKey(dVar.f193911b + 1) >= 0;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        if (str.equals("\u2191")) {
            return 0;
        }
        HashMap map = this.f194055o;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) this.f194055o.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        HashMap map = this.f194055o;
        if (map != null) {
            map.clear();
        } else {
            this.f194055o = new HashMap();
        }
        SparseArray sparseArray = this.f194056p;
        if (sparseArray != null) {
            sparseArray.clear();
        } else {
            this.f194056p = new SparseArray();
        }
        ArrayList arrayList = new ArrayList();
        wx0.d dVarDa = ((lx0.l) bv4.n0.c(lx0.l.class)).da();
        dVarDa.getClass();
        LinkedList linkedList = new LinkedList();
        String str = this.f194054n;
        Cursor cursorA = dVarDa.f417826d.a("select distinct appid from OpenIMAppIdInfo where appid=? ", new String[]{str}, 2);
        if (cursorA.moveToFirst()) {
            do {
                String string = cursorA.getString(0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    linkedList.add(string);
                }
            } while (cursorA.moveToNext());
        }
        cursorA.close();
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        List list = this.f194328m;
        arrayList.add(((com.tencent.mm.storage.o3) h7VarR).R(list, strF, linkedList));
        Cursor cursorA2 = ((xu4.a0) ((com.tencent.mm.storage.o3) nt0.n8.b().r()).f183662d).a("select rcontact.username ,rcontact.nickname ,rcontact.alias,rcontact.conRemark,rcontact.verifyFlag,rcontact.showHead,rcontact.weiboFlag,rcontact.rowid ,rcontact.deleteFlag,rcontact.lvbuff,rcontact.descWordingId, rcontact.openImAppid,  OpenIMWordingInfo.wording, OpenIMWordingInfo.quanpin  from rcontact left join OpenIMWordingInfo on rcontact.descWordingId=OpenIMWordingInfo.wordingId  and OpenIMWordingInfo.language='zh_CN'  where (type & 1!=0) and type & 32=0   and type & 8=0 and username like '%@openim' and username != 'appbrandcustomerservicemsg' and username != 'notifymessage' and username != 'weibo' and username != 'pc_share' and username != 'officialaccounts' and username != 'voicevoipapp' and username != 'cardpackage' and username != 'qqfriend' and username != 'helper_entry' and username != 'medianote' and username != 'shakeapp' and username != 'topstoryapp' and username != 'qmessage' and username != 'voipapp' and username != 'qqsync' and username != 'qqmail' and username != 'blogapp' and username != 'lbsapp' and username != 'readerapp' and username != 'feedsapp' and username != 'newsapp' and username != 'floatbottle' and username != 'fmessage' and username != 'tmessage' and username != 'weixin' and username != 'facebookapp' and username != 'meishiapp' and username != 'masssendapp' and username != 'voiceinputapp' and username != 'filehelper' and username != 'linkedinplugin' group by rcontact.openImAppid", null, 4);
        ArrayList arrayList2 = new ArrayList();
        if (cursorA2.moveToFirst()) {
            do {
                com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                d3Var.convertFrom(cursorA2);
                arrayList2.add(d3Var);
            } while (cursorA2.moveToNext());
        }
        cursorA2.close();
        com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) nt0.n8.b().r();
        Cursor cursorA3 = ((xu4.a0) o3Var.f183662d).a((o3Var.g("select count(*)  from rcontact left join OpenIMWordingInfo on rcontact.descWordingId=OpenIMWordingInfo.wordingId and rcontact.openImAppid = OpenIMWordingInfo.appid ", list, com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a), linkedList) + "group by OpenIMWordingInfo.wording ") + " order by OpenIMWordingInfo.quanpin IS NULL, OpenIMWordingInfo.quanpin ", null, 4);
        int[] iArr = new int[cursorA3.getCount()];
        if (cursorA3.moveToFirst()) {
            int i16 = 0;
            do {
                iArr[i16] = cursorA3.getInt(0);
                i16++;
            } while (cursorA3.moveToNext());
        }
        cursorA3.close();
        com.tencent.mm.storage.o3 o3Var2 = (com.tencent.mm.storage.o3) nt0.n8.b().r();
        Cursor cursorA4 = ((xu4.a0) o3Var2.f183662d).a((o3Var2.g("select rcontact.username ,rcontact.nickname ,rcontact.alias,rcontact.conRemark,rcontact.verifyFlag,rcontact.showHead,rcontact.weiboFlag,rcontact.rowid ,rcontact.deleteFlag,rcontact.lvbuff,rcontact.descWordingId, rcontact.openImAppid,  OpenIMWordingInfo.wording, OpenIMWordingInfo.quanpin  from rcontact left join OpenIMWordingInfo on rcontact.descWordingId=OpenIMWordingInfo.wordingId and rcontact.openImAppid = OpenIMWordingInfo.appid ", list, com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a), linkedList) + "group by OpenIMWordingInfo.wording ") + " order by OpenIMWordingInfo.quanpin IS NULL, OpenIMWordingInfo.quanpin ", null, 4);
        if (cursorA4.moveToFirst()) {
            int i17 = 0;
            int i18 = 0;
            do {
                com.tencent.mm.storage.d3 d3Var2 = new com.tencent.mm.storage.d3();
                d3Var2.convertFrom(cursorA4);
                String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(str, d3Var2.O0());
                this.f194055o.put(strNa, Integer.valueOf(i17));
                this.f194056p.put(i17, strNa);
                i17 = i17 + 1 + iArr[i18];
                i18++;
            } while (cursorA4.moveToNext());
        }
        cursorA4.close();
        this.f194055o.toString();
        this.f194057q = new MergeCursor((Cursor[]) arrayList.toArray(new Cursor[0]));
        notifyDataSetChanged();
    }
}
