package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import pp2.qa;
import qb2.dd;
import qb2.nc;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class j4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f110708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w4 f110709e;

    public j4(w4 w4Var) {
        int i16;
        this.f110709e = w4Var;
        if (md2.k4.f304092a.Z1(w4Var.B3())) {
            RecyclerView recyclerView = w4Var.f111016n;
            ViewParent parent = recyclerView != null ? recyclerView.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            int width = (viewGroup != null ? viewGroup.getWidth() : 0) - ((int) w4Var.B3().getResources().getDimension(R.dimen.f36490c9));
            i16 = (width >= 0 ? width : 0) / 6;
        } else {
            int dimension = nk.b(w4Var.B3()).x - ((int) w4Var.B3().getResources().getDimension(R.dimen.f36506cn));
            i16 = (dimension >= 0 ? dimension : 0) / 6;
        }
        this.f110708d = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110709e.f111017o.size();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws JSONException {
        TextView textView;
        Object obj;
        TextView textView2;
        TextView textView3;
        k4 holder = (k4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w4 w4Var = this.f110709e;
        Object obj2 = w4Var.f111017o.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        e6 e6Var = (e6) obj2;
        WeImageView weImageView = holder.f110734e;
        weImageView.setRotationY(0.0f);
        Context contextB3 = w4Var.B3();
        AppCompatActivity appCompatActivity = contextB3 instanceof AppCompatActivity ? (AppCompatActivity) contextB3 : null;
        View view = holder.f110736g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        boolean z16 = false;
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = holder.f110736g;
        int i17 = e6Var.f110625a;
        TextView textView4 = holder.f110735f;
        switch (i17) {
            case 0:
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.finder_live_view_setting_icon));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView4.setText(textView4.getContext().getResources().getString(R.string.du_));
                if (((zd2.v0) w4Var.business(zd2.v0.class)).Y3()) {
                    xc2.e eVar = xc2.e.f422337a;
                    textView = textView4;
                    obj = zd2.v0.class;
                    xc2.e.l(eVar, appCompatActivity, "startlive.bottom.audiosetting", holder.f110736g, null, null, 24, null);
                    eVar.o(appCompatActivity, "anchorlive.bottom.audiosetting", true);
                    eVar.j("startlive.bottom.audiosetting", false);
                } else {
                    textView = textView4;
                    obj = zd2.v0.class;
                    com.tencent.mm.plugin.finder.live.plugin.t4 t4Var = (com.tencent.mm.plugin.finder.live.plugin.t4) w4Var.E3(com.tencent.mm.plugin.finder.live.plugin.t4.class);
                    if (t4Var != null && t4Var.F1()) {
                        xc2.e eVar2 = xc2.e.f422337a;
                        xc2.e.l(eVar2, appCompatActivity, "startlive.bottom.videosetting", holder.f110736g, null, null, 24, null);
                        eVar2.o(appCompatActivity, "anchorlive.bottom.videosetting", true);
                        eVar2.j("startlive.bottom.videosetting", false);
                    }
                }
                boolean zY3 = ((zd2.v0) w4Var.business(obj)).Y3();
                View view3 = holder.f110737h;
                if (zY3) {
                    if (view3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else if (vi0.d0.f381965a.b() || vi0.i1.f382029a.c() || vi0.t0.f382084a.d()) {
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else if (view3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                com.tencent.mm.plugin.finder.live.plugin.t4 t4Var2 = (com.tencent.mm.plugin.finder.live.plugin.t4) w4Var.E3(com.tencent.mm.plugin.finder.live.plugin.t4.class);
                if (t4Var2 != null) {
                    t4Var2.Y = view2;
                }
                com.tencent.mm.plugin.finder.live.plugin.t4 t4Var3 = (com.tencent.mm.plugin.finder.live.plugin.t4) w4Var.E3(com.tencent.mm.plugin.finder.live.plugin.t4.class);
                if (t4Var3 != null) {
                    t4Var3.Z = view3;
                }
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout = holder.f110733d;
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                layoutParams.width = this.f110708d;
                relativeLayout.setLayoutParams(layoutParams);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 1:
                textView2 = textView4;
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_perspective));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(weImageView.getContext().getResources().getString(R.string.f47332d21));
                ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) w4Var.business(zd2.z0.class)).f444365i).getValue();
                zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
                com.tencent.mm.plugin.finder.assist.b3.f96532a.o(w4Var.getStore().getLiveRoomData(), 1, 2 - (zw2Var != null ? zw2Var.getInteger(13) : 0), zw2Var != null ? zw2Var.getString(0) : null);
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout2 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams2 = relativeLayout2.getLayoutParams();
                layoutParams2.width = this.f110708d;
                relativeLayout2.setLayoutParams(layoutParams2);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 2:
                textView2 = textView4;
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_game_add));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(weImageView.getContext().getResources().getString(R.string.f47641e50));
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout22 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams22 = relativeLayout22.getLayoutParams();
                layoutParams22.width = this.f110708d;
                relativeLayout22.setLayoutParams(layoutParams22);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 3:
                xc2.e eVar3 = xc2.e.f422337a;
                textView2 = textView4;
                xc2.e.l(eVar3, appCompatActivity, "startlive.bottom.shopping", view2, null, null, 24, null);
                eVar3.j("startlive.bottom.shopping", false);
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_shop));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(textView2.getContext().getResources().getString(R.string.dug));
                dd ddVarK = nc.f334681a.k(w4Var.getStore().getLiveRoomData());
                if (ddVarK == null) {
                    Context contextB32 = w4Var.B3();
                    d05.z zVar = d05.z.f207384a;
                    if (!(contextB32 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ddVarK = ((u) zVar.a((AppCompatActivity) contextB32).a(u.class)).f110968g;
                }
                zd2.x0 x0Var = (zd2.x0) w4Var.business(zd2.x0.class);
                if (x0Var != null) {
                    ((qb2.e4) ddVarK).N((MMActivity) w4Var.B3(), x0Var.f444317q.getLong(0), x0Var.f444313m, np2.c.e(w4Var.B3()), ((zd2.x0) x0Var.business(zd2.x0.class)).f444314n, null, 1, null, new v4(w4Var));
                }
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams222 = relativeLayout222.getLayoutParams();
                layoutParams222.width = this.f110708d;
                relativeLayout222.setLayoutParams(layoutParams222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 4:
                xc2.e eVar4 = xc2.e.f422337a;
                textView2 = textView4;
                xc2.e.l(eVar4, appCompatActivity, "startlive.bottom.lottery", view2, null, null, 24, null);
                eVar4.j("startlive.bottom.lottery", false);
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_prize, null));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(textView2.getContext().getResources().getString(R.string.nkz));
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout2222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams2222 = relativeLayout2222.getLayoutParams();
                layoutParams2222.width = this.f110708d;
                relativeLayout2222.setLayoutParams(layoutParams2222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 5:
                textView3 = textView4;
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_live_notice));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView3.setText(textView3.getContext().getResources().getString(R.string.e8o));
                textView2 = textView3;
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout22222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams22222 = relativeLayout22222.getLayoutParams();
                layoutParams22222.width = this.f110708d;
                relativeLayout22222.setLayoutParams(layoutParams22222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 6:
                xc2.e eVar5 = xc2.e.f422337a;
                xc2.e.l(eVar5, appCompatActivity, "startlive.bottom.music", view2, null, null, 24, null);
                eVar5.j("startlive.bottom.music", false);
                Context context = textView4.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                oh5.l lVarT3 = w4Var.T3(context, true);
                String str = (String) lVarT3.f319907d;
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(((Number) lVarT3.f319908e).intValue()));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView3 = textView4;
                textView3.setText(str);
                textView2 = textView3;
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams222222 = relativeLayout222222.getLayoutParams();
                layoutParams222222.width = this.f110708d;
                relativeLayout222222.setLayoutParams(layoutParams222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 7:
                xc2.e eVar6 = xc2.e.f422337a;
                textView2 = textView4;
                xc2.e.l(eVar6, appCompatActivity, "startlive.bottom.link", view2, null, null, 24, null);
                eVar6.j("startlive.bottom.link", false);
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_link));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(textView2.getContext().getResources().getString(R.string.duf));
                w62.c.b(w62.c.f389175a, w4Var.getStore().getLiveRoomData(), 1, 0, null, 0, 28, null);
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout2222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams2222222 = relativeLayout2222222.getLayoutParams();
                layoutParams2222222.width = this.f110708d;
                relativeLayout2222222.setLayoutParams(layoutParams2222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 8:
                xc2.e eVar7 = xc2.e.f422337a;
                textView2 = textView4;
                xc2.e.l(eVar7, appCompatActivity, "anchorlive.more.fansgroup", view2, null, null, 24, null);
                eVar7.j("anchorlive.more.fansgroup", false);
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_fans));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView2.setText(textView2.getContext().getResources().getString(R.string.dxb));
                textView = textView2;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout22222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams22222222 = relativeLayout22222222.getLayoutParams();
                layoutParams22222222.width = this.f110708d;
                relativeLayout22222222.setLayoutParams(layoutParams22222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 9:
                xc2.e eVar8 = xc2.e.f422337a;
                xc2.e.l(eVar8, appCompatActivity, "anchorlive.more.giftwish", view2, null, null, 24, null);
                eVar8.j("anchorlive.more.giftwish", false);
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icons_filled_wish));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView4.setText(textView4.getContext().getResources().getString(R.string.ekt));
                textView = textView4;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout222222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams222222222 = relativeLayout222222222.getLayoutParams();
                layoutParams222222222.width = this.f110708d;
                relativeLayout222222222.setLayoutParams(layoutParams222222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 10:
                int iM4 = ((zd2.v0) w4Var.business(zd2.v0.class)).m4();
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.icon_finder_post_lucky_money));
                textView4.setText(weImageView.getContext().getResources().getString(R.string.f47551lz4));
                ((zd2.v0) w4Var.business(zd2.v0.class)).getClass();
                if (iM4 == 3) {
                    z16 = true;
                }
                if (z16) {
                    weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.f35389aj));
                } else {
                    weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                }
                lf0.g gVar = new lf0.g();
                gVar.o("type", 1);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa qaVar = (qa) mVarC;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 49L, gVar.toString(), null, 4, null);
                textView = textView4;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout2222222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams2222222222 = relativeLayout2222222222.getLayoutParams();
                layoutParams2222222222.width = this.f110708d;
                relativeLayout2222222222.setLayoutParams(layoutParams2222222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            case 11:
                weImageView.setImageDrawable(weImageView.getContext().getResources().getDrawable(R.raw.finder_live_icons_filled_more_option));
                weImageView.setIconColor(w4Var.B3().getResources().getColor(R.color.BW_100_Alpha_0_9));
                textView4.setText(weImageView.getContext().getResources().getString(R.string.m0j));
                Context contextB33 = w4Var.B3();
                d05.z zVar2 = d05.z.f207384a;
                if (!(contextB33 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                t5 t5Var = (t5) zVar2.a((AppCompatActivity) contextB33).a(t5.class);
                kotlin.jvm.internal.o.f(view2, "<get-redDot>(...)");
                t5Var.getClass();
                cc2.p8 p8Var = t5Var.f110961e;
                if (p8Var != null) {
                    cc2.q8 q8Var = new cc2.q8(p8Var, view2);
                    cc2.l8 l8Var = p8Var.f22527g;
                    if (l8Var != null) {
                        cc2.p8 p8Var2 = l8Var.f22429i;
                        p8Var2.f22529h = q8Var;
                        if (((ArrayList) l8Var.f22426f).isEmpty()) {
                            l8Var.a(new cc2.g2(p8Var2, 1));
                            l8Var.a(new cc2.h2(p8Var2, 1));
                            l8Var.a(new cc2.e1(p8Var2, 1));
                            l8Var.a(new cc2.k0(p8Var2, 1));
                            l8Var.a(new cc2.g4(p8Var2, 1));
                            l8Var.a(new cc2.b0(p8Var2, 1));
                            l8Var.a(new cc2.v2(p8Var2, 1));
                            l8Var.a(new cc2.f1(p8Var2, 1));
                            l8Var.a(new cc2.l2(p8Var2, 1));
                            l8Var.a(new cc2.q1(p8Var2, 1));
                            l8Var.a(new cc2.t1(p8Var2, 1));
                            l8Var.a(new cc2.z(p8Var2, 1));
                            l8Var.a(new cc2.n0(p8Var2, 1));
                        }
                        q8Var.b();
                        q8Var.n();
                    }
                }
                textView = textView4;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout22222222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams22222222222 = relativeLayout22222222222.getLayoutParams();
                layoutParams22222222222.width = this.f110708d;
                relativeLayout22222222222.setLayoutParams(layoutParams22222222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
            default:
                textView = textView4;
                holder.itemView.setOnClickListener(new i4(w4Var, i16));
                RelativeLayout relativeLayout222222222222 = holder.f110733d;
                ViewGroup.LayoutParams layoutParams222222222222 = relativeLayout222222222222.getLayoutParams();
                layoutParams222222222222.width = this.f110708d;
                relativeLayout222222222222.setLayoutParams(layoutParams222222222222);
                holder.itemView.setTag(R.id.f40978e64, textView.getText());
                return;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aok, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new k4(this.f110709e, viewInflate);
    }
}
