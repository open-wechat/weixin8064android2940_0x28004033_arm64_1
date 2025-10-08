package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.contact.OpenIMAddressUI;

/* loaded from: classes7.dex */
public class x7 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194299d;

    public x7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194299d = openIMAddressUIFragment;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "onItemLongClick, targetview is SearchBar::ListView, pos = " + i16, null);
        OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194299d;
        if (i16 < openIMAddressUIFragment.f193594e.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenIMAddressUI", "on item long click, but match header view", null);
            return true;
        }
        w45.u uVar = openIMAddressUIFragment.f193596g;
        if (uVar != null && uVar.f388960x) {
            return true;
        }
        com.tencent.mm.storage.g item = openIMAddressUIFragment.f193595f.getItem(i16 - openIMAddressUIFragment.f193594e.getHeaderViewsCount());
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenIMAddressUI", "cont is null. position:%d, header count:%d", Integer.valueOf(i16), Integer.valueOf(openIMAddressUIFragment.f193594e.getHeaderViewsCount()));
            return true;
        }
        String strE = item.e();
        if (!com.tencent.mm.storage.d3.b4(strE) && !com.tencent.mm.storage.d3.U3(strE) && !com.tencent.mm.storage.d3.G3(strE)) {
            OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment2 = this.f194299d;
            openIMAddressUIFragment2.f193597h = strE;
            openIMAddressUIFragment2.f193598i.g(view, i16, j16, openIMAddressUIFragment2, openIMAddressUIFragment2.f193604r, openIMAddressUIFragment2.f193599m, openIMAddressUIFragment2.f193600n);
        }
        return true;
    }
}
