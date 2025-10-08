package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes7.dex */
public class a7 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f193659d;

    public a7(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f193659d = onlyChatContactMgrUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f193659d;
        com.tencent.mm.ui.contact.item.d item = onlyChatContactMgrUI.f193578f.getItem(i16);
        if (item != null && (item instanceof com.tencent.mm.ui.contact.item.u)) {
            String str = ((com.tencent.mm.ui.contact.item.u) item).f193896y;
            if (!onlyChatContactMgrUI.f193578f.f194114f) {
                new o55.r(onlyChatContactMgrUI.getContext()).g(view, i16, j16, new y6(this, i16), new z6(this, str), onlyChatContactMgrUI.f193588s, onlyChatContactMgrUI.f193589t);
            }
        }
        return true;
    }
}
