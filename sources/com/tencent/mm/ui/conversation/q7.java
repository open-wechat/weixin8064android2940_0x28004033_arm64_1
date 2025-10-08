package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class q7 extends com.tencent.mm.ui.r9 {

    /* renamed from: o, reason: collision with root package name */
    public boolean f195146o;

    /* renamed from: p, reason: collision with root package name */
    public y7 f195147p;

    /* renamed from: q, reason: collision with root package name */
    public final h4 f195148q;

    /* renamed from: r, reason: collision with root package name */
    public final xw4.m f195149r;

    public q7(Context context, String str, com.tencent.mm.ui.q9 q9Var) {
        super(context, new p7());
        this.f195146o = false;
        m7 m7Var = new m7(this);
        r(false);
        h4 h4Var = new h4(context, str, q9Var);
        this.f195148q = h4Var;
        h4Var.registerDataSetObserver(m7Var);
        String strM1 = bu0.x2.Ka().m1(str);
        xw4.m mVar = new xw4.m(context, q9Var, com.tencent.mm.sdk.platformtools.x8.K0(strM1) ? str : strM1);
        this.f195149r = mVar;
        mVar.registerDataSetObserver(m7Var);
        bu0.x2.Fa().add(mVar);
        bu0.x2.Fa().f206035e.a(mVar, mVar.f428086o.getMainLooper());
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        cu0.b bVar;
        p7 p7Var = (p7) obj;
        if (p7Var == null) {
            p7Var = new p7();
        }
        p7Var.f195085b = this.f195147p.f().getPosition();
        try {
            p7Var.f195086c = null;
            xw4.m mVar = this.f195149r;
            bVar = p7Var.f195087d;
            if (bVar == null) {
                mVar.getClass();
                bVar = new cu0.b();
                mVar.C = bVar.field_bizChatId;
            }
            bVar.field_bizChatId = mVar.C;
            bVar.convertFrom(cursor);
            p7Var.f195087d = bVar;
        } catch (Throwable unused) {
            p7Var.f195087d = null;
        }
        if (bVar.field_bizChatId > 0) {
            p7Var.f195084a = 0;
            return p7Var;
        }
        p7Var.f195087d = null;
        try {
            h4 h4Var = this.f195148q;
            com.tencent.mm.storage.p3 p3Var = p7Var.f195086c;
            h4Var.getClass();
            if (p3Var == null) {
                p3Var = new com.tencent.mm.storage.p3();
            }
            p3Var.v1("");
            p3Var.y1("");
            p3Var.convertFrom(cursor);
            p7Var.f195086c = p3Var;
            p7Var.f195084a = 1;
        } catch (Throwable unused2) {
            p7Var.f195086c = null;
        }
        return p7Var;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        y7 y7Var = this.f195147p;
        return y7Var != null ? y7Var.getCount() : super.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        p7 item = getItem(i16);
        if (item == null) {
            return 0;
        }
        return item.f195084a;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        p7 item = getItem(i16);
        int i17 = item.f195084a;
        int i18 = 1;
        while (i17 != 1) {
            try {
                if (i17 == 0) {
                    return this.f195149r.getView(item.f195085b, view, viewGroup);
                }
            } catch (ClassCastException unused) {
                if (view != null) {
                    view = null;
                }
            }
            int i19 = i18 - 1;
            if (i18 <= 0) {
                return null;
            }
            i18 = i19;
        }
        return this.f195148q.getView(item.f195085b, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        if (this.f195146o) {
            y7 y7Var = new y7(x7.ASC, new s7());
            this.f195147p = y7Var;
            s(y7Var);
        } else {
            this.f195146o = true;
            q();
            this.f195146o = false;
        }
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        this.f195148q.q();
        this.f195149r.q();
        y7 y7Var = new y7(x7.DESC, new n7(this), new o7(this));
        this.f195147p = y7Var;
        s(y7Var);
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public p7 getItem(int i16) {
        xw4.m mVar = this.f195149r;
        h4 h4Var = this.f195148q;
        p7 p7Var = (p7) super.getItem(i16);
        if (p7Var != null) {
            return p7Var;
        }
        try {
            int count = h4Var.getCount();
            int count2 = mVar.getCount();
            y7 y7Var = this.f195147p;
            com.tencent.mm.sdk.platformtools.m2.s("MergeBizChatConversationAdapter", "getItem NULL, position=%d, size=%d, cursor.size=[%d, %d], window=[%d, %d)", Integer.valueOf(i16), Integer.valueOf(getCount()), Integer.valueOf(count), Integer.valueOf(count2), Integer.valueOf(this.f195147p.f195327m), Integer.valueOf(y7Var.f195327m + y7Var.f195328n.size()));
            if (count > 0 && i16 < count) {
                p7 p7Var2 = new p7();
                try {
                    p7Var2.f195084a = 1;
                    int iMax = Math.max(0, i16);
                    p7Var2.f195085b = iMax;
                    p7Var2.f195086c = (com.tencent.mm.storage.p3) h4Var.getItem(iMax);
                    p7Var = p7Var2;
                } catch (Throwable unused) {
                    return p7Var2;
                }
            }
            int i17 = i16 - count;
            if (p7Var != null || count2 <= 0 || i17 >= count2) {
                return p7Var;
            }
            p7 p7Var3 = new p7();
            try {
                p7Var3.f195084a = 0;
                int iMax2 = Math.max(0, i17);
                p7Var3.f195085b = iMax2;
                p7Var3.f195087d = (cu0.b) mVar.getItem(iMax2);
            } catch (Throwable unused2) {
            }
            return p7Var3;
        } catch (Throwable unused3) {
            return p7Var;
        }
    }
}
