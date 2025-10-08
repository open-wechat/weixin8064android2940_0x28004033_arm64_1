package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class tg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98910d;

    public tg(c75.s0 s0Var) {
        this.f98910d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        Class cls;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        String str;
        c75.s0 s0Var;
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
        int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
        int iR3 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
        int iR4 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
        int iR5 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, 0);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        c75.s0 s0Var2 = this.f98910d;
        Context context = s0Var2.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Te(context, null);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLWxBubble");
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLWxBubble");
        if (raVarI0 != null) {
            if (((Number) a20.f118939a.Z().p()).intValue() == 1) {
                i16 = iR2 > 0 ? 1 : 0;
                if (iR > 0) {
                    i16 |= 8;
                }
                if (iR3 > 0) {
                    i16 |= 2;
                }
                if (iR4 > 0) {
                    i16 |= 4;
                }
                i17 = 5;
            } else {
                i16 = 1;
                i17 = 1;
            }
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            int i18 = iR + iR2 + iR3 + iR4 + iR5;
            String str2 = raVarI0.field_tipsId;
            Context context2 = s0Var2.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            raVar = raVarI0;
            int i19 = i16;
            cls = jz.class;
            str = "getContext(...)";
            s0Var = s0Var2;
            fk2.f3.ob(f3Var, "7", i17, 2, 2, i19, i18, str2, null, 0L, jzVar != null ? jzVar.J3() : null, 0, 0, 3456, null);
        } else {
            cls = jz.class;
            raVar = raVarI0;
            str = "getContext(...)";
            s0Var = s0Var2;
        }
        if (raVar != null && kr2VarG0 != null) {
            int i26 = iR + iR2 + iR3 + iR4 + iR5;
            int i27 = iR2 + iR3 + iR4;
            com.tencent.mm.plugin.finder.feed.ru ruVar = yx.E1;
            c75.s0 s0Var3 = s0Var;
            Context context3 = s0Var3.f20431e;
            String str3 = str;
            kotlin.jvm.internal.o.f(context3, str3);
            String string = ruVar.d(context3, iR5, i27, iR, i26).toString();
            fk2.q2 q2Var = fk2.q2.f230565a;
            Context context4 = s0Var3.f20431e;
            kotlin.jvm.internal.o.f(context4, str3);
            jz jzVar2 = context4 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context4).a(cls) : null;
            fk2.q2.i(q2Var, "7", raVar, kr2VarG0, 2, jzVar2 != null ? jzVar2.J3() : null, i26, string, 1, 0, 256, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedMsgNotifyConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
