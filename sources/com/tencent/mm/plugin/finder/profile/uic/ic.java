package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.e41;
import wq4.nh4;

/* loaded from: classes2.dex */
public final class ic implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kc f116920d;

    /* renamed from: e */
    public final /* synthetic */ e41 f116921e;

    public ic(kc kcVar, e41 e41Var) {
        this.f116920d = kcVar;
        this.f116921e = e41Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostBannerUIC$refreshPostBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kc kcVar = this.f116920d;
        kcVar.getClass();
        e41 e41Var = this.f116921e;
        int integer = e41Var.getInteger(1);
        if (integer == 1) {
            Intent intent = new Intent();
            intent.putExtra("KEY_UI_TITLE", e41Var.getString(5));
            intent.putExtra("KEY_UI_WORDS", e41Var.getString(2));
            intent.putExtra("KEY_UI_OPERATION_NAME", e41Var.getString(6));
            intent.putExtra("KEY_POST_TIPS_SCENE", e41Var.getInteger(1));
            com.tencent.mm.protobuf.g byteString2 = e41Var.getByteString(4);
            intent.putExtra("KEY_POST_TIPS_BY_PASS", byteString2 != null ? byteString2.g() : null);
            intent.putExtra("KEY_UI_CUSTOM_TITLE_BAR", true);
            Activity context = kcVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.feed.model.internal.s0 s0Var = com.tencent.mm.plugin.finder.assist.y5.f97202a;
            com.tencent.mm.plugin.finder.feed.model.p pVar = com.tencent.mm.plugin.finder.assist.y5.f97203b;
            if (s0Var != null && pVar != null) {
                ((com.tencent.mm.plugin.finder.feed.model.internal.z0) s0Var).d(pVar);
            }
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = context;
            cVar.d(intent);
            cVar.a("com.tencent.mm.plugin.finder.feed.ui.FinderAllPostFeedUI");
            cVar.f();
        } else if (integer == 2) {
            Intent intent2 = new Intent();
            nh4 nh4Var = (nh4) e41Var.getCustom(8);
            intent2.putExtra("key_activity_id", nh4Var != null ? Long.valueOf(nh4Var.getLong(0)) : null);
            nh4 nh4Var2 = (nh4) e41Var.getCustom(8);
            intent2.putExtra("key_feed_id", nh4Var2 != null ? Long.valueOf(nh4Var2.getLong(7)) : null);
            nh4 nh4Var3 = (nh4) e41Var.getCustom(8);
            if (nh4Var3 != null && (byteString = nh4Var3.getByteString(8)) != null) {
                bArrG = byteString.g();
            }
            intent2.putExtra("key_topic_info_pass_buff", bArrG);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.finder.assist.j0.og((com.tencent.mm.plugin.finder.assist.j0) mVarC, kcVar.getContext(), intent2, false, 4, null);
        }
        ConstraintLayout finderProfilePostBanner = kcVar.B3().V;
        kotlin.jvm.internal.o.f(finderProfilePostBanner, "finderProfilePostBanner");
        int integer2 = e41Var.getInteger(1);
        nh4 nh4Var4 = (nh4) e41Var.getCustom(8);
        kcVar.D3(finderProfilePostBanner, "view_clk", integer2, nh4Var4 != null ? nh4Var4.getLong(7) : 0L, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostBannerUIC$refreshPostBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
