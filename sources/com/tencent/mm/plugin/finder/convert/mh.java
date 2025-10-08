package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.al2;
import wq4.pw2;

/* loaded from: classes2.dex */
public final class mh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ji f98337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98338e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f98339f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f98340g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f98341h;

    public mh(ji jiVar, c75.s0 s0Var, FinderObject finderObject, kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f98337d = jiVar;
        this.f98338e = s0Var;
        this.f98339f = finderObject;
        this.f98340g = c0Var;
        this.f98341h = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f98338e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ji jiVar = this.f98337d;
        jiVar.getClass();
        FinderObject finderObject = this.f98339f;
        if (finderObject != null) {
            String str2 = "jump finder " + finderObject.getId();
            String tag = jiVar.f98101h;
            com.tencent.mm.sdk.platformtools.m2.j(tag, str2, null);
            long jK = nt0.w1.k();
            if ((34359738368L & jK) != 0) {
                kotlin.jvm.internal.o.g(tag, "tag");
                long j16 = jK & (-34359738369L);
                rg0.j1.u().d().w(147457, Long.valueOf(j16));
                com.tencent.mm.sdk.platformtools.m2.j(tag, "openFinderEntrance extstatus:" + j16, null);
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = 57;
                pw2Var.f407715e = 1;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            }
            int iJg = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(4);
            d05.u uVar = d05.u.f207372a;
            to2.g0 g0VarA3 = ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(4);
            to2.i0 i0Var = to2.i0.f366252e;
            g0VarA3.a(i0Var);
            g0VarA3.f366226i = System.currentTimeMillis();
            al2 al2VarJ3 = ((jz) uVar.b(context).a(jz.class)).J3();
            ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(4).a(i0Var);
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
            intent.putExtra("KEY_FROM_SHARE_REL", true);
            intent.putExtra("KEY_TARGET_TAB_TYPE", 4);
            intent.putExtra("KEY_OBJECT_ID", finderObject.getId());
            intent.putExtra("KEY_OBJECT_NONCE_ID", finderObject.getObjectNonceId());
            intent.putExtra("insert_source_feed", true);
            String string = al2VarJ3.getString(1);
            int i16 = (string == null || (str = (String) wk5.n0.a0(string, new char[]{'-'}, false, 0, 6, null).get(0)) == null) ? -1 : Integer.parseInt(str);
            if (i16 > 0 && iJg > 0) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(i16, 9, iJg, intent);
            }
            fk2.p1.f230543a.d();
            cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 0), cl2.j.f24700l);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na.s1((dz0.na) mVarC, context, intent, 1, false, 8, null);
        }
        this.f98340g.f292771d = true;
        this.f98341h.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
