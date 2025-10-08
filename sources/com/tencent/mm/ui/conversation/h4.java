package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.wcdb.core.Database;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.zi;

/* loaded from: classes7.dex */
public class h4 extends com.tencent.mm.ui.r9 {
    public static long D = 2000;
    public static final /* synthetic */ int E = 0;
    public final int A;
    public boolean B;
    public final com.tencent.mm.sdk.platformtools.e4 C;

    /* renamed from: o */
    public final String f194834o;

    /* renamed from: p */
    public final String f194835p;

    /* renamed from: q */
    public final ColorStateList[] f194836q;

    /* renamed from: r */
    public HashMap f194837r;

    /* renamed from: s */
    public final tw4.c6 f194838s;

    /* renamed from: t */
    public final float f194839t;

    /* renamed from: u */
    public final float f194840u;

    /* renamed from: v */
    public final float f194841v;

    /* renamed from: w */
    public boolean f194842w;

    /* renamed from: x */
    public boolean f194843x;

    /* renamed from: y */
    public String f194844y;

    /* renamed from: z */
    public final int f194845z;

    public h4(Context context, String str, com.tencent.mm.ui.q9 q9Var) {
        super(context, new com.tencent.mm.storage.p3());
        this.f194836q = new ColorStateList[5];
        this.f194838s = MMSlideDelView.getItemStatusCallBack();
        this.f194839t = -1.0f;
        this.f194840u = -1.0f;
        this.f194841v = -1.0f;
        this.f194842w = false;
        this.f194843x = false;
        this.f194844y = "";
        this.B = false;
        this.C = new com.tencent.mm.sdk.platformtools.e4(rg0.j1.e().a(), (com.tencent.mm.sdk.platformtools.d4) new d4(this), false);
        this.f196428h = q9Var;
        this.f194834o = str;
        try {
            this.f194835p = bu0.x2.Ka().m1(str);
        } catch (Throwable unused) {
        }
        this.f194837r = new HashMap();
        this.f194836q[0] = is4.a.e(context, R.color.tk);
        this.f194836q[1] = is4.a.e(context, R.color.yo);
        this.f194836q[3] = is4.a.e(context, R.color.a0c);
        this.f194836q[2] = is4.a.e(context, R.color.ym);
        this.f194836q[2] = is4.a.e(context, R.color.ym);
        this.f194836q[4] = is4.a.e(context, R.color.vl);
        if (is4.a.E(context)) {
            this.A = context.getResources().getDimensionPixelSize(R.dimen.as);
            this.f194845z = context.getResources().getDimensionPixelSize(R.dimen.at);
        } else if (is4.a.D(context)) {
            this.A = context.getResources().getDimensionPixelSize(R.dimen.ar);
            this.f194845z = context.getResources().getDimensionPixelSize(R.dimen.at);
        } else {
            this.A = context.getResources().getDimensionPixelSize(R.dimen.aq);
            this.f194845z = context.getResources().getDimensionPixelSize(R.dimen.au);
        }
        this.f194839t = is4.a.h(context, R.dimen.ia);
        this.f194840u = is4.a.h(context, R.dimen.h2);
        this.f194841v = is4.a.h(context, R.dimen.ja);
        ((ht4.y0) nt0.n8.b().s()).a(this);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) obj;
        if (p3Var == null) {
            p3Var = new com.tencent.mm.storage.p3();
        }
        p3Var.v1("");
        p3Var.y1("");
        p3Var.convertFrom(cursor);
        return p3Var;
    }

    @Override // com.tencent.mm.ui.r9, ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseConversationAdapter", "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
        } else {
            onNotifyChange((String) obj, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04aa  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r35, android.view.View r36, android.view.ViewGroup r37) {
        /*
            Method dump skipped, instructions count: 1714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.h4.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public Cursor j() {
        return super.j();
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        HashMap map;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseConversationAdapter", "dkpno onNotifyChange mIsFront:%b mChangedBackground:%b event:%s", Boolean.valueOf(this.f194842w), Boolean.valueOf(this.f194843x), str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (map = this.f194837r) != null) {
            map.remove(str);
        }
        if (!this.f194842w) {
            this.f194843x = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.C;
        e4Var.e();
        this.B = true;
        if (e4Var.e()) {
            com.tencent.mm.sdk.platformtools.x3.h(new e4(this));
        }
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        AbstractCollection arrayList;
        String str = this.f194834o;
        c();
        LinkedList linkedList = new LinkedList();
        try {
            try {
                bu0.m mVarX0 = bu0.x2.Ia().x0(str);
                zi ziVar = new zi();
                ziVar.parseFrom(mVarX0.field_raw_attrs);
                arrayList = ziVar.f416030e;
            } catch (Throwable unused) {
                arrayList = new ArrayList(0);
            }
            linkedList.addAll(arrayList);
        } catch (Throwable unused2) {
        }
        String str2 = this.f194835p;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            s(((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(1, linkedList, str, -1));
        } else {
            linkedList.add(str2);
            s(((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(1, linkedList, str, -1));
        }
        com.tencent.mm.ui.q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    public final String t(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public CharSequence u(com.tencent.mm.storage.p3 p3Var) {
        return p3Var.e1() == 1 ? this.f196425e.getString(R.string.gqx) : p3Var.F0() == Database.DictDefaultMatchValue ? "" : qp4.m1.f(this.f196425e, p3Var.F0(), true);
    }

    public int v(com.tencent.mm.storage.p3 p3Var) {
        String strY0 = p3Var.Y0();
        if (strY0 == null || strY0.length() <= 0) {
            return 1;
        }
        try {
            return Integer.valueOf(strY0).intValue();
        } catch (NumberFormatException unused) {
            return 1;
        }
    }
}
