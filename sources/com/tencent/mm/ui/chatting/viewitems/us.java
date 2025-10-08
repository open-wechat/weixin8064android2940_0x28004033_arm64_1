package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class us extends vo {
    @Override // com.tencent.mm.ui.chatting.viewitems.vo
    public void a(g0 g0Var, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String strV = cVar.v();
        wo woVar = (wo) g0Var;
        Bundle bundle = new Bundle();
        bundle.putString("conv_talker_username", strV);
        if (cVar.f315264l instanceof AppBrandServiceChattingUI.AppBrandServiceChattingFmUI) {
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 10);
        } else if (cVar.B()) {
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        } else {
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putLong("msg_id", i8Var.getMsgId());
        bundle.putLong("msg_sever_id", i8Var.P0());
        bundle.putString("send_msg_username", i8Var.V0());
        vt0.o0 o0Var = (vt0.o0) bv4.n0.c(vt0.o0.class);
        String strJ = i8Var.j();
        WeakReference weakReference = new WeakReference(cVar.g());
        WeakReference weakReference2 = new WeakReference(woVar.f192987b);
        ca1.o1 o1Var = (ca1.o1) o0Var;
        o1Var.getClass();
        vn0.d dVarA = vn0.d.a(strJ);
        Context context = (Context) weakReference.get();
        CharSequence charSequenceConcat = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSubscribeMsgService", "context is null", null);
        } else {
            String str2 = dVarA.f385002a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSubscribeMsgService", "content is null, return", null);
            } else {
                String string = bundle.getString("conv_talker_username");
                int i16 = bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                long j16 = bundle.getLong("msg_sever_id");
                String string2 = bundle.getString("send_msg_username");
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new ca1.m1(o1Var, 1, null, dVarA, string, i16, j16, string2), str2.indexOf(dVarA.f385004c), str2.indexOf(dVarA.f385004c) + dVarA.f385004c.length(), 17);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeMsgService", "wxaSubscribeSysContent.forbids:%d", Integer.valueOf(dVarA.f385010i));
                if (dVarA.f385010i == 1) {
                    charSequenceConcat = spannableString;
                } else {
                    h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(dVarA.f385006e);
                    String str3 = b5VarDa != null ? b5VarDa.field_brandIconURL : "";
                    wt0.b bVar = wt0.d0.f417016a;
                    Bitmap bitmapF = bVar.f(str3, null);
                    if (bitmapF == null) {
                        bVar.m(new ca1.n1(o1Var, weakReference2, weakReference, spannableString), str3, null);
                        charSequenceConcat = TextUtils.concat(o1Var.aa(context, dVarA.f385011j, null), spannableString);
                    } else {
                        charSequenceConcat = TextUtils.concat(o1Var.aa(context, dVarA.f385011j, bitmapF), spannableString);
                    }
                }
            }
        }
        if (charSequenceConcat == null || charSequenceConcat.length() == 0) {
            View view = woVar.f192988c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemWxaSubscribeSysImpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemWxaSubscribeSysImpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = woVar.f192988c;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemWxaSubscribeSysImpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemWxaSubscribeSysImpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            woVar.f192987b.b(charSequenceConcat);
        }
        mv0.a aVarE0 = mv0.r0.aa().e0(strV);
        int iIntValue = ((Integer) nt0.n8.b().q().l(12311, -2)).intValue();
        if ((aVarE0 == null || aVarE0.f307163b == -2) && (aVarE0 != null || iIntValue == -2)) {
            woVar.f192987b.setTextColor(cVar.g().getResources().getColor(R.color.FG_2));
            woVar.f192987b.setBackground(cVar.g().getResources().getDrawable(R.drawable.f37971mc));
        } else {
            woVar.f192987b.setTextColor(cVar.g().getResources().getColor(R.color.i_));
            woVar.f192987b.setBackground(cVar.g().getResources().getDrawable(R.drawable.f37972md));
        }
        woVar.f192987b.setOnClickListener(new ts(this));
        woVar.f192987b.invalidate();
    }
}
