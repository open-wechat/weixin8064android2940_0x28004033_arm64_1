package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class j3 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89656d;

    public j3(CardNewMsgUI cardNewMsgUI) {
        this.f89656d = cardNewMsgUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        int i17 = CardNewMsgUI.f89516o;
        CardNewMsgUI cardNewMsgUI = this.f89656d;
        tw4.e1.g(cardNewMsgUI, cardNewMsgUI.getResources().getString(R.string.aud), null, cardNewMsgUI.getResources().getString(R.string.f46338t0), new n3(cardNewMsgUI, i16));
        return true;
    }
}
