package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.ui.r9;

/* loaded from: classes13.dex */
public class k extends r9 implements r4 {

    /* renamed from: o */
    public final gm1.r f89663o;

    /* renamed from: p */
    public cm1.k f89664p;

    public k(Context context, gm1.r rVar) {
        super(context, new CardInfo());
        this.f89663o = rVar;
        r(true);
        this.f89664p = new l4(context, this);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        CardInfo cardInfo = (CardInfo) obj;
        if (cardInfo == null) {
            cardInfo = new CardInfo();
        }
        if (cursor.isClosed()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAdapter", "cursor is closed!", null);
        } else {
            cardInfo.convertFrom(cursor);
        }
        return cardInfo;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return this.f89664p.a(i16, view, viewGroup, (CardInfo) getItem(i16));
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        c();
        Cursor cursorX0 = gm1.t0.Ka().x0(this.f89663o);
        if (cursorX0 != null) {
            cursorX0.getCount();
        }
        s(cursorX0);
        notifyDataSetChanged();
    }

    public void t() {
        c();
        this.f89664p.release();
        this.f89664p = null;
    }
}
