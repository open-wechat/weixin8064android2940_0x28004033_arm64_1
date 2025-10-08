package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class y implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.e f115079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f115080e;

    public y(ug2.e eVar, i0 i0Var) {
        this.f115079d = eVar;
        this.f115080e = i0Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        String string;
        ug2.e eVar;
        String str;
        Class cls;
        Object objValueOf;
        String string2;
        FinderItem feedObject;
        jp1 liveInfo;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        ug2.e eVar2 = this.f115079d;
        Object obj = eVar2.f372840e.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var = (sf2.j5) obj;
        i0 i0Var = this.f115080e;
        al2 al2Var = i0Var.f114796i;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            boolean z16 = activity instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            androidx.lifecycle.c1 c1VarA = zVar.a(appCompatActivity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qh2.w wVar = (qh2.w) c1VarA;
            lf0.g gVar = new lf0.g();
            str = string;
            gVar.s("page_index", Integer.valueOf(wVar.f337115e));
            gVar.s("banner_live_index", String.valueOf(i17));
            boolean z17 = j5Var instanceof vg2.b;
            vg2.b bVar = z17 ? (vg2.b) j5Var : null;
            if (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) {
                cls = qh2.w.class;
                objValueOf = "";
            } else {
                cls = qh2.w.class;
                objValueOf = Long.valueOf(liveInfo.getLong(0));
            }
            gVar.s("liveid", objValueOf);
            al2 al2Var2 = i0Var.f114796i;
            String string3 = al2Var2 != null ? al2Var2.getString(1) : null;
            String string4 = gVar.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            eVar = eVar2;
            wVar.D3(string3, "main_page_banner_live", wk5.i0.r(string4, ",", ";", false));
            vg2.b bVar2 = z17 ? (vg2.b) j5Var : null;
            if (bVar2 != null) {
                lf0.g gVar2 = new lf0.g();
                gVar2.s("main_page_position", 2);
                i0Var.f114793f.b(bVar2, i17, gVar2);
                if (wVar.f337122o != 0) {
                    String str2 = wVar.f337123p;
                    if (!(str2 == null || str2.length() == 0)) {
                        gVar2.s("pull_liveid", Long.valueOf(wVar.f337122o));
                        gVar2.s("pull_commentsence", wVar.f337123p);
                    }
                }
                NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) view.findViewWithTag("nearby-live-preview-view-tag");
                if (nearbyLivePreviewView != null) {
                    gVar2.o("playstatus", nearbyLivePreviewView.getPlayStatus());
                    String streamId = nearbyLivePreviewView.getStreamId();
                    if (streamId == null) {
                        streamId = "";
                    }
                    gVar2.h("streamid", streamId);
                }
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                long j16 = i17;
                yc2.u1 u1Var = yc2.u1.f434591n;
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                jz jzVar = (jz) zVar.a(appCompatActivity).a(jz.class);
                String str3 = (jzVar == null || (string2 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string2;
                String string5 = gVar2.toString();
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                h0Var.ob(bVar2, j16, u1Var, str3, "", "", string5);
            }
        } else {
            eVar = eVar2;
            str = string;
            cls = qh2.w.class;
        }
        sg2.e eVar3 = i0Var.f114795h;
        if (eVar3 != null) {
            ArrayList arrayList = eVar.f372840e;
            Bundle bundle = new Bundle();
            bundle.putString("main_page_position", "2");
            bundle.putInt("card_index", i17);
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            qh2.w wVar2 = (qh2.w) zVar2.a((AppCompatActivity) context2).a(cls);
            if (wVar2 != null && wVar2.f337122o != 0) {
                String str4 = wVar2.f337123p;
                if (!(str4 == null || str4.length() == 0)) {
                    bundle.putLong("pull_liveid", wVar2.f337122o);
                    bundle.putString("pull_commentsence", wVar2.f337123p);
                }
            }
            sg2.e.d(eVar3, j5Var, i16, i17, view, arrayList, str, 2, bundle, null, null, 0L, 1792, null);
        }
    }
}
