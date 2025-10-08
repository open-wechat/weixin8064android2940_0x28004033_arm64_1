package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j4 extends k {

    /* renamed from: q */
    public cm1.k f89657q;

    /* renamed from: r */
    public final gm1.r f89658r;

    /* renamed from: s */
    public int f89659s;

    /* renamed from: t */
    public final ArrayList f89660t;

    /* renamed from: u */
    public final ArrayList f89661u;

    /* renamed from: v */
    public final ArrayList f89662v;

    public j4(Context context, gm1.r rVar) {
        super(context, rVar);
        this.f89659s = 0;
        this.f89658r = rVar;
        this.f89657q = new tm1.k0(context, this);
        this.f89660t = new ArrayList();
        this.f89661u = new ArrayList();
        this.f89662v = new ArrayList();
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f89660t;
        return arrayList.isEmpty() ? super.getCount() : arrayList.size();
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public Object getItem(int i16) {
        return (CardInfo) this.f89660t.get(i16);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        CardInfo cardInfo = (CardInfo) this.f89660t.get(i16);
        if (cardInfo.field_card_id.equals("PRIVATE_TICKET_TITLE") || cardInfo.field_card_id.equals("PRIVATE_INVOICE_TITLE")) {
            return 0;
        }
        return cardInfo.v0() ? 2 : 1;
    }

    @Override // com.tencent.mm.plugin.card.ui.k, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return ((tm1.k0) this.f89657q).a(i16, view, viewGroup, (CardInfo) this.f89660t.get(i16));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.card.ui.k, com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.plugin.card.ui.k, com.tencent.mm.ui.r9
    public void q() {
        c();
        Cursor cursorX0 = gm1.t0.Ka().x0(this.f89658r);
        if (cursorX0 != null) {
            this.f89659s = cursorX0.getCount();
        }
        s(cursorX0);
        ArrayList arrayList = this.f89660t;
        arrayList.clear();
        ArrayList arrayList2 = this.f89661u;
        arrayList2.clear();
        ArrayList arrayList3 = this.f89662v;
        arrayList3.clear();
        for (int i16 = 0; i16 < this.f89659s; i16++) {
            CardInfo cardInfo = (CardInfo) super.getItem(i16);
            if (cardInfo != null) {
                if (cardInfo.v0()) {
                    arrayList3.add(cardInfo);
                } else {
                    arrayList2.add(cardInfo);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            CardInfo cardInfo2 = new CardInfo();
            cardInfo2.field_card_id = "PRIVATE_TICKET_TITLE";
            arrayList.add(cardInfo2);
            arrayList.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            CardInfo cardInfo3 = new CardInfo();
            cardInfo3.field_card_id = "PRIVATE_INVOICE_TITLE";
            arrayList.add(cardInfo3);
            arrayList.addAll(arrayList3);
        }
        this.f89659s = arrayList.size();
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.card.ui.k
    public void t() {
        c();
        this.f89657q.release();
        this.f89657q = null;
    }
}
