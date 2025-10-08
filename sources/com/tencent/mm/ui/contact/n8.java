package com.tencent.mm.ui.contact;

import android.database.Cursor;
import android.database.MergeCursor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class n8 extends z4 implements ht4.x0 {

    /* renamed from: n */
    public Cursor f194094n;

    /* renamed from: o */
    public Cursor f194095o;

    /* renamed from: p */
    public Cursor f194096p;

    /* renamed from: q */
    public int f194097q;

    /* renamed from: r */
    public int f194098r;

    /* renamed from: s */
    public final boolean f194099s;

    /* renamed from: t */
    public final int f194100t;

    /* renamed from: u */
    public int f194101u;

    /* renamed from: v */
    public final Map f194102v;

    /* renamed from: w */
    public final Map f194103w;

    /* renamed from: x */
    public int f194104x;

    /* renamed from: y */
    public int f194105y;

    public n8(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, boolean z18, int i16) {
        super(mMBaseSelectContactUI, list, z16, z17);
        this.f194097q = -1;
        this.f194098r = -1;
        this.f194100t = 0;
        this.f194101u = 0;
        this.f194102v = new HashMap();
        this.f194103w = new HashMap();
        this.f194104x = 0;
        this.f194105y = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "create!", null);
        this.f194099s = z18;
        this.f194100t = i16;
        s();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f194096p;
        if (cursor != null) {
            return cursor.getCount() + this.f194101u;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentConversationAdapter", "getCount: dataCursor == null ", null);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0126  */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.tencent.mm.ui.contact.item.a, com.tencent.mm.ui.contact.item.c0, com.tencent.mm.ui.contact.item.d] */
    @Override // com.tencent.mm.ui.contact.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.ui.contact.item.d j(int r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.n8.j(int):com.tencent.mm.ui.contact.item.d");
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "finish!", null);
        t();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        List listD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "resetData", null);
        t();
        ArrayList arrayList = new ArrayList();
        this.f194105y = 0;
        int i16 = this.f194100t;
        if (h5.d(i16, 4)) {
            listD = j3.c();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
                com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list = this.f194328m;
                ht4.e0 e0Var = no.a.K1;
                this.f194095o = q3VarGa.t(listD, 3, list, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list2 = this.f194328m;
            ht4.e0 e0Var2 = no.a.K1;
            this.f194094n = q3VarGa2.D(3, list2, null, this.f194327i, "");
        } else if (h5.d(i16, 16)) {
            listD = j3.b();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
                com.tencent.mm.storage.q3 q3VarGa3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list3 = this.f194328m;
                ht4.e0 e0Var3 = no.a.K1;
                this.f194095o = q3VarGa3.t(listD, 5, list3, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list4 = this.f194328m;
            ht4.e0 e0Var4 = no.a.K1;
            this.f194094n = q3VarGa4.D(5, list4, null, this.f194327i, "");
        } else {
            listD = j3.d();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
                com.tencent.mm.storage.q3 q3VarGa5 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list5 = this.f194328m;
                ht4.e0 e0Var5 = no.a.K1;
                this.f194095o = q3VarGa5.t(listD, 1, list5, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list6 = this.f194328m;
            ht4.e0 e0Var6 = no.a.K1;
            this.f194094n = q3VarGa6.D(1, list6, null, this.f194327i, "");
        }
        int i17 = this.f194099s ? 2 : 0;
        this.f194101u = 0;
        if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
            int count = this.f194095o.getCount();
            this.f194105y = count;
            if (count > 0) {
                arrayList.add(this.f194095o);
                this.f194097q = 0 + i17;
                this.f194101u++;
            }
        }
        if (this.f194094n.getCount() > 0) {
            this.f194101u++;
            int i18 = this.f194097q;
            if (i18 == -1) {
                this.f194098r = i17 + 0;
            } else {
                this.f194098r = i18 + this.f194105y + 1;
            }
        } else {
            this.f194098r = this.f194112d.M3().getHeaderViewsCount();
        }
        arrayList.add(this.f194094n);
        this.f194096p = new MergeCursor((Cursor[]) arrayList.toArray(new Cursor[0]));
        h();
    }

    public final void t() {
        Cursor cursor = this.f194094n;
        if (cursor != null) {
            cursor.close();
            this.f194094n = null;
        }
        Cursor cursor2 = this.f194095o;
        if (cursor2 != null) {
            cursor2.close();
            this.f194095o = null;
        }
        Cursor cursor3 = this.f194096p;
        if (cursor3 != null) {
            cursor3.close();
            this.f194096p = null;
        }
    }
}
