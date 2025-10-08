package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class h implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193806d;

    public h(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193806d = addressUIFragment;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "onItemLongClick, targetview is SearchBar::ListView, pos = " + i16, null);
        AddressUI.AddressUIFragment addressUIFragment = this.f193806d;
        if (i16 < addressUIFragment.f193377o.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddressUI", "on item long click, but match header view", null);
            return true;
        }
        w45.u uVar = addressUIFragment.f193380r;
        if (uVar != null && uVar.f388960x) {
            return true;
        }
        com.tencent.mm.storage.g item = addressUIFragment.f193379q.getItem(i16 - addressUIFragment.f193377o.getHeaderViewsCount());
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressUI", "cont is null. position:%d, header count:%d", Integer.valueOf(i16), Integer.valueOf(addressUIFragment.f193377o.getHeaderViewsCount()));
            return true;
        }
        String strE = item.e();
        if (!com.tencent.mm.storage.d3.b4(strE) && !com.tencent.mm.storage.d3.U3(strE)) {
            AddressUI.AddressUIFragment addressUIFragment2 = this.f193806d;
            addressUIFragment2.f193383u = strE;
            addressUIFragment2.H.g(view, i16, j16, addressUIFragment2, addressUIFragment2.S, addressUIFragment2.I, addressUIFragment2.f193376J);
        }
        return true;
    }
}
