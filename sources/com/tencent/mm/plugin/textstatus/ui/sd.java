package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusStrengthenHistory;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class sd implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity$onCreate$dataList$1 f164320d;

    /* renamed from: e */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164321e;

    public sd(TextStatusOtherTopicFriendsActivity$onCreate$dataList$1 textStatusOtherTopicFriendsActivity$onCreate$dataList$1, TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        this.f164320d = textStatusOtherTopicFriendsActivity$onCreate$dataList$1;
        this.f164321e = textStatusOtherTopicFriendsActivity;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object next;
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            Iterator it = this.f164320d.f143239o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((c64.g) next) instanceof c64.c) {
                        break;
                    }
                }
            }
            boolean z16 = true;
            boolean z17 = next == null;
            TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity = this.f164321e;
            if (!z17) {
                dd ddVar = TextStatusOtherTopicFriendsActivity.f163719y;
                textStatusOtherTopicFriendsActivity.M6().setVisibility(0);
                Object value = ((oh5.n) textStatusOtherTopicFriendsActivity.f163728p).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                ((ViewGroup) value).setVisibility(8);
                jf.C3((jf) textStatusOtherTopicFriendsActivity.component(jf.class), 0, 1, null);
                return;
            }
            boolean z18 = qy1.d.g().c(new RepairerConfigTextStatusStrengthenHistory()) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopicExptConfig", "getTopicStrengthHistoryEntrance >> " + z18, null);
            if (!z18) {
                dd ddVar2 = TextStatusOtherTopicFriendsActivity.f163719y;
                textStatusOtherTopicFriendsActivity.M6().setVisibility(8);
            }
            Object value2 = ((oh5.n) textStatusOtherTopicFriendsActivity.f163728p).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((ViewGroup) value2).setVisibility(0);
            Object value3 = ((oh5.n) textStatusOtherTopicFriendsActivity.f163728p).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            ((ViewGroup) value3).setPadding(0, 0, 0, (nk.a(textStatusOtherTopicFriendsActivity.getContext()) + nk.h(textStatusOtherTopicFriendsActivity.getContext())) / 2);
            Object value4 = ((oh5.n) textStatusOtherTopicFriendsActivity.f163729q).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            oj.p0(((TextView) value4).getPaint());
            b64.f fVarE = r44.f0.f341985a.E();
            String str = fVarE != null ? fVarE.field_IconID : null;
            if (str != null && !wk5.n0.K(str)) {
                z16 = false;
            }
            oh5.g gVar = textStatusOtherTopicFriendsActivity.f163730r;
            if (!z16) {
                Object value5 = ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(value5, "getValue(...)");
                ((LinearLayout) value5).setVisibility(8);
                return;
            }
            Object value6 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value6, "getValue(...)");
            ((LinearLayout) value6).setVisibility(0);
            Object value7 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value7, "getValue(...)");
            ((LinearLayout) value7).setOnClickListener(new rd(textStatusOtherTopicFriendsActivity));
            f64.o.f(f64.o.f226133a, 35L, null, null, 0L, null, 0L, 62, null);
        }
    }
}
