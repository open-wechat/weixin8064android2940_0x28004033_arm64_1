package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.record.ui.RecordMsgFileUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.ba;
import dl.ca;
import java.util.ArrayList;
import java.util.Collections;
import oh3.g2;
import oh3.t1;
import sn0.g0;
import tw4.e1;
import vz1.d2;
import vz1.o1;

/* loaded from: classes7.dex */
public class s implements View.OnClickListener {
    public s(t tVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rh3.b bVar = (rh3.b) view.getTag();
        i8 i8VarCh = g0.ch(bVar.f345990k, bVar.f345982c);
        if (i8VarCh != null) {
            if (((fn.e) ((iz4.e) n0.c(iz4.e.class))).Ia(view.getContext(), i8VarCh.G, bVar.f345980a.M)) {
                ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        int i17 = bVar.f345984e;
        if (i17 == 0) {
            if (g2.K(bVar.f345980a, bVar.f345990k, bVar.f345982c)) {
                m2.j("MicroMsg.SightViewWrapper", "onclick: play sight", null);
                Intent intent = new Intent(view.getContext(), (Class<?>) RecordMsgFileUI.class);
                intent.putExtra("message_id", bVar.f345982c);
                intent.putExtra("message_talker", bVar.f345990k);
                intent.putExtra("record_xml", bVar.f345983d);
                intent.putExtra("record_data_id", bVar.f345980a.T);
                Context context = view.getContext();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) n0.c(mh3.q.class))).Ia()).O0(g2.y(bVar.f345980a.T, bVar.f345990k, bVar.f345982c, true));
                Object[] objArr = new Object[1];
                objArr[0] = yVarO0 == null ? "null" : Integer.valueOf(yVarO0.field_status);
                m2.j("MicroMsg.SightViewWrapper", "onclick: cdnInfo status %s", objArr);
                if (yVarO0 != null && 2 != (i16 = yVarO0.field_status) && 3 != i16) {
                    if (4 == i16) {
                        e1.S(view.getContext(), view.getResources().getString(R.string.ccc));
                        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    } else if (i16 == 0 || 1 == i16) {
                        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                }
                g2.O(bVar.f345980a, bVar.f345990k, bVar.f345982c, true);
            }
        } else if (i17 == 1) {
            m2.j("MicroMsg.SightViewWrapper", "click item favid %d, localid %d, itemstatus %d", Integer.valueOf(bVar.f345981b.field_id), Long.valueOf(bVar.f345981b.field_localId), Integer.valueOf(bVar.f345981b.field_itemStatus));
            if (bVar.f345981b.P0()) {
                FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                ba baVar = favoriteOperationEvent.f51591g;
                baVar.f212390a = 14;
                baVar.f212395f = bVar.f345980a;
                favoriteOperationEvent.e();
                ca caVar = favoriteOperationEvent.f51592h;
                m2.j("MicroMsg.SightViewWrapper", "favItemInfo is Done,file exist ret = %d", Integer.valueOf(caVar.f212472a));
                if (caVar.f212472a == 1) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_detail_info_id", bVar.f345981b.field_localId);
                    intent2.putExtra("key_detail_data_id", bVar.f345980a.T);
                    intent2.putExtra("key_detail_can_delete", false);
                    o1.D0(view.getContext(), ".ui.detail.FavoriteFileDetailUI", intent2, 1, null);
                    ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                if (x8.K0(bVar.f345980a.f416107s)) {
                    m2.s("MicroMsg.SightViewWrapper", "favItemInfo getCdnDataUrl empty", null);
                    ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                m2.s("MicroMsg.SightViewWrapper", "? info is done, source file not exist, cdn data url is not null", null);
            } else {
                d2 d2Var = bVar.f345981b;
                if ((d2Var.field_itemStatus == 8) || d2Var.S0()) {
                    m2.j("MicroMsg.SightViewWrapper", "favItemInfo isDownLoadFaied or isUploadFailed, wait download", null);
                } else {
                    if (bVar.f345981b.Q0() || bVar.f345981b.V0()) {
                        m2.j("MicroMsg.SightViewWrapper", "favItemInfo isDownloading or isUploadding, wait download", null);
                        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    m2.s("MicroMsg.SightViewWrapper", "other status, not done, downloading, uploading, downloadfail, uploadfail", null);
                }
            }
            FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
            d2 d2Var2 = bVar.f345981b;
            long j16 = d2Var2.field_localId;
            ba baVar2 = favoriteOperationEvent2.f51591g;
            baVar2.f212394e = j16;
            if (d2Var2.S0()) {
                m2.s("MicroMsg.SightViewWrapper", "upload failed, try to restart...", null);
                baVar2.f212390a = 15;
                favoriteOperationEvent2.e();
            } else {
                m2.s("MicroMsg.SightViewWrapper", "download failed, try to restart...", null);
                baVar2.f212390a = 16;
                favoriteOperationEvent2.e();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/SightViewWrapper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
