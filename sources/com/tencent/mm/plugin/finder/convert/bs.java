package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.protocal.protobuf.FinderContact;
import gf5.vc0;
import java.util.ArrayList;
import wq4.bb2;
import wq4.rh4;

/* loaded from: classes2.dex */
public final class bs implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bb2 f97462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.t4 f97463e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97464f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fs f97465g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97466h;

    public bs(bb2 bb2Var, sf2.t4 t4Var, c75.s0 s0Var, fs fsVar, kotlin.jvm.internal.h0 h0Var) {
        this.f97462d = bb2Var;
        this.f97463e = t4Var;
        this.f97464f = s0Var;
        this.f97465g = fsVar;
        this.f97466h = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileQQMusicConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bb2 bb2Var = this.f97462d;
        if (bb2Var != null) {
            sf2.t4 t4Var = this.f97463e;
            String strT = ah0.v.t(t4Var.getFeedObject().getFinderObject().getId());
            rh4 rh4Var = new rh4();
            rh4Var.set(0, strT);
            rh4Var.set(1, t4Var.getFeedObject().getFinderObject().getObjectNonceId());
            kotlin.jvm.internal.h0 h0Var = this.f97466h;
            rh4Var.set(2, (String) h0Var.f292782d);
            FinderContact contact = t4Var.getFeedObject().getFinderObject().getContact();
            rh4Var.set(3, contact != null ? contact.getNickname() : null);
            rh4Var.set(4, bb2Var.getString(3));
            rh4Var.set(5, bb2Var.getString(4));
            rh4Var.set(10, Integer.valueOf(bb2Var.getInteger(9)));
            rh4Var.set(14, bb2Var.getString(2));
            rh4Var.set(16, bb2Var.getString(1));
            rh4Var.set(13, (String) h0Var.f292782d);
            String string = bb2Var.getString(0);
            if (string == null) {
                string = "";
            }
            rh4Var.set(11, string);
            rh4Var.set(15, bb2Var.getString(14));
            rh4Var.set(9, bb2Var.getString(15));
            rh4Var.set(6, bb2Var.getString(16));
            c75.s0 s0Var = this.f97464f;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.profile.uic.y5) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.y5.class)).B3();
            h70 h70Var = h70.f119756a;
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            h70Var.i(context2, bb2Var, strT, 0, rh4Var, (96 & 32) != 0, (96 & 64) != 0 ? vc0.TingScene_FinderProfileMusic : null);
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.profile.uic.g4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            com.tencent.mm.plugin.finder.profile.uic.g4 g4Var = (com.tencent.mm.plugin.finder.profile.uic.g4) c1VarA;
            this.f97465g.getClass();
            com.tencent.mm.plugin.finder.profile.uic.g4.P3(g4Var, "music_play", 1, strT, context2 instanceof FinderProfileUI ? ((FinderProfileUI) context2).getA() : 0, null, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileQQMusicConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
