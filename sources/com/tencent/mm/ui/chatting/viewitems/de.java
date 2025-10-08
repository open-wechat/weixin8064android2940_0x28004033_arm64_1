package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class de implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fe f190807d;

    public de(fe feVar) {
        this.f190807d = feVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan tag not valid", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan msg not valid", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String strJ = i8Var.j();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan content not valid", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        OfflineScanContext offlineScanContextA = OfflineScanContext.CREATOR.a(strJ);
        Integer numValueOf = Integer.valueOf(offlineScanContextA.f149435h);
        boolean z16 = offlineScanContextA.f149439o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan onClick codeType: %d, selectFromAlbum: %b", numValueOf, Boolean.valueOf(z16));
        boolean zA = pz4.l0.f331997a.a();
        fe feVar = this.f190807d;
        if (zA) {
            ix4.l0.c(feVar.f191025t, i8Var, null, ix4.l0.a(view.getResources().getString(R.string.he9), offlineScanContextA.f149438n), view.getId() == R.id.khi ? 3 : 2);
        }
        com.tencent.mm.plugin.scanner.model.o0 o0Var = com.tencent.mm.plugin.scanner.model.o0.f149673a;
        String str = offlineScanContextA.f149433f;
        String str2 = offlineScanContextA.f149440p;
        int i16 = z16 ? 2 : 1;
        o0Var.a(str, str2, i16, offlineScanContextA.f149441q, 1, offlineScanContextA.f149442r + "");
        if (rg0.j1.d().o() == 0) {
            tw4.e1.x(feVar.f191025t.g(), feVar.f191025t.g().getString(R.string.f48477he4), "", feVar.f191025t.g().getString(R.string.f46426vj), new ce(this));
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!com.tencent.mm.plugin.scanner.i1.c(offlineScanContextA.f149440p)) {
            String str3 = offlineScanContextA.f149433f;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan zBar result invalid", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ((go3.f) feVar.f191027v).b(feVar.f191025t.g(), null, null, str3, offlineScanContextA.f149439o, offlineScanContextA.f149436i, offlineScanContextA.f149440p, offlineScanContextA.f149437m, 99, true, offlineScanContextA.f149441q, false, false, 0, null);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(offlineScanContextA.f149433f)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgOfflineScan", "OfflineScan qBar result invalid", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ((go3.p) feVar.f191026u).h(feVar.f191025t.g(), offlineScanContextA.f149433f, offlineScanContextA.f149434g, offlineScanContextA.f149440p, offlineScanContextA.f149435h, offlineScanContextA.f149436i, null, null, offlineScanContextA.f149437m, true, offlineScanContextA.f149441q, false);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgOfflineScan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
