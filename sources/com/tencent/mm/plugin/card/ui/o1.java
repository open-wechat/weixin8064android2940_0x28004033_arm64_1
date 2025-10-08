package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class o1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f89719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89720e;

    public o1(CardGiftReceiveUI cardGiftReceiveUI, LinkedList linkedList) {
        this.f89720e = cardGiftReceiveUI;
        this.f89719d = linkedList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89719d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (CardGiftInfo.AcceptedCardItem) this.f89719d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        p1 p1Var;
        CardGiftInfo.AcceptedCardItem acceptedCardItem = (CardGiftInfo.AcceptedCardItem) this.f89719d.get(i16);
        CardGiftReceiveUI cardGiftReceiveUI = this.f89720e;
        if (view == null) {
            view = View.inflate(cardGiftReceiveUI, R.layout.f44400ph, null);
            p1Var = new p1(cardGiftReceiveUI);
            p1Var.f89733a = (TextView) view.findViewById(R.id.olg);
            p1Var.f89734b = (TextView) view.findViewById(R.id.olf);
            view.setTag(p1Var);
        } else {
            p1Var = (p1) view.getTag();
        }
        p1Var.f89733a.setText(acceptedCardItem.f89299d);
        p1Var.f89734b.setText(acceptedCardItem.f89300e + cardGiftReceiveUI.getContext().getString(R.string.ask));
        return view;
    }
}
