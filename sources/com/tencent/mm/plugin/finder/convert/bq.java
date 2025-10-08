package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.go2;
import wq4.pw2;

/* loaded from: classes2.dex */
public class bq extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final al2 f97460e;

    /* renamed from: f, reason: collision with root package name */
    public final List f97461f;

    public bq(al2 al2Var, int i16, List list) {
        this.f97460e = al2Var;
        this.f97461f = list;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b4m;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.h item = (sf2.h) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        LinearLayout linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.kiz);
        if (linearLayout.getTag() == null) {
            linearLayout.setTag(Integer.valueOf(i16));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        com.tencent.mm.protobuf.g gVar;
        LinkedList linkedList;
        kotlin.jvm.internal.h0 h0Var;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
        h0Var3.f292782d = "";
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        boolean z16 = true;
        f0Var.f292775d = 1;
        List list = this.f97461f;
        if (list == null || list.isEmpty()) {
            gVar = null;
            linkedList = null;
        } else {
            go2 go2Var = (go2) list.get(0);
            String string = go2Var.getString(1);
            h0Var3.f292782d = string != null ? string : "";
            h0Var2.f292782d = go2Var.getList(4);
            LinkedList list2 = go2Var.getList(5);
            com.tencent.mm.protobuf.g byteString = go2Var.getByteString(6);
            List list3 = (List) h0Var2.f292782d;
            if ((list3 == null || list3.isEmpty()) ? false : true) {
                f0Var.f292775d = 3;
            }
            linkedList = list2;
            gVar = byteString;
        }
        CharSequence charSequence = (CharSequence) h0Var3.f292782d;
        if (charSequence == null || charSequence.length() == 0) {
            String string2 = recyclerView.getContext().getString(R.string.cuy);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            h0Var3.f292782d = string2;
        }
        LinearLayout linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.kiz);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f42534kj1);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        textView.setText((CharSequence) h0Var3.f292782d);
        Object tag = linearLayout.getTag();
        String str = (String) h0Var3.f292782d;
        List list4 = (List) h0Var2.f292782d;
        if (list4 != null && !list4.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            ((WeImageView) holder.itemView.findViewById(R.id.kiy)).setVisibility(0);
        }
        if (list4 == null || linkedList == null) {
            h0Var = h0Var3;
        } else {
            RecyclerView recyclerView2 = (RecyclerView) holder.itemView.findViewById(R.id.f42533kj0);
            recyclerView2.setVisibility(0);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            int dimensionPixelSize = recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
            int dimensionPixelSize2 = recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.f36462bl);
            Context context = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h0Var = h0Var3;
            vp vpVar = new vp(this, context, dimensionPixelSize, dimensionPixelSize2, tag, str, gVar);
            recyclerView2.setAdapter(vpVar);
            recyclerView2.N(new wp(this, dimensionPixelSize, dimensionPixelSize2));
            ArrayList arrayList = (ArrayList) vpVar.f99109h;
            arrayList.clear();
            arrayList.addAll(list4);
            ArrayList arrayList2 = (ArrayList) vpVar.f99110i;
            arrayList2.clear();
            arrayList2.addAll(linkedList);
            vpVar.notifyDataSetChanged();
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        kotlin.jvm.internal.h0 h0Var4 = h0Var;
        s65.a1.h(itemView, new zp(this, linearLayout, h0Var2, f0Var, h0Var4));
        linearLayout.setOnClickListener(new aq(this, f0Var, recyclerView, linearLayout, h0Var4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void n(int i16, int i17, Context context, Object obj, String wording, String feedIds) {
        int iJg;
        String str;
        int i18;
        String str2;
        ?? r36;
        int i19;
        String str3;
        String str4;
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(feedIds, "feedIds");
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        al2 al2Var = this.f97460e;
        ((mz.m) rVar).da(al2Var != null ? al2Var.getString(1) : null);
        long jK = nt0.w1.k();
        if ((34359738368L & jK) != 0) {
            long j16 = jK & (-34359738369L);
            rg0.j1.u().d().w(147457, Long.valueOf(j16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenEntranceTipConvert", "openFinderEntrance extstatus:" + j16, null);
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 57;
            pw2Var.f407715e = 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        int iIntValue = (obj == null || !(obj instanceof Integer)) ? -1 : ((Number) obj).intValue();
        if (i16 == 0) {
            iJg = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(3);
            str = "KEY_FINDER_JUMP_FOLLOW_TAB";
        } else if (i16 != 2) {
            iJg = 18;
            str = "KEY_FINDER_JUMP_FRIEND_TAB";
        } else {
            iJg = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(4);
            str = "KEY_FINDER_JUMP_HOT_TAB";
        }
        String str5 = str;
        if (iIntValue > 0) {
            i18 = 2;
            str2 = str5;
            r36 = 0;
            i19 = 1;
            str3 = null;
            fk2.o3.a(fk2.o3.f230525a, this.f97460e, 2, nt0.kc.c(), iIntValue, i17, wording, null, feedIds, 64, null);
        } else {
            i18 = 2;
            str2 = str5;
            r36 = 0;
            i19 = 1;
            str3 = null;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15185, 11, Integer.valueOf(i19), Integer.valueOf(i18));
        if (context instanceof Activity) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.o1 o1Var = (com.tencent.mm.plugin.finder.viewmodel.component.o1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.o1.class);
            if (o1Var != null) {
                o1Var.f127242e = r36;
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            yp ypVar = new yp(context);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(ypVar, 280L, r36);
        }
        Intent intent = new Intent();
        int i26 = i19;
        intent.putExtra(str2, (boolean) i26);
        intent.putExtra("KEY_FROM_SHARE_REL", (boolean) i26);
        intent.putExtra("key_auto_trigger_type", 3);
        al2 al2Var2 = this.f97460e;
        if (al2Var2 == null || (string = al2Var2.getString(i26)) == null) {
            str4 = str3;
        } else {
            char[] cArr = new char[i26];
            cArr[r36] = '-';
            str4 = (String) wk5.n0.a0(string, cArr, false, 0, 6, null).get(r36);
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str4, -1);
        if (iO > 0 && iJg > 0) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(iO, 9, iJg, intent);
        }
        fk2.p1.f230543a.d();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.na.s1((dz0.na) mVarC, context, intent, 1, false, 8, null);
    }
}
