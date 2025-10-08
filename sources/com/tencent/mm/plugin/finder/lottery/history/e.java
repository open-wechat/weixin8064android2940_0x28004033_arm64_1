package com.tencent.mm.plugin.finder.lottery.history;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import b32.s1;
import c75.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.na;
import dz0.pa;
import fe2.l5;
import lq1.v;
import nz.q;
import org.json.JSONException;
import pp2.f5;
import sf2.j5;
import sf2.v2;
import wq4.x05;
import y42.l0;
import y42.t2;
import yc2.c4;
import yc2.g1;
import yc2.h0;
import yc2.p0;

/* loaded from: classes.dex */
public final class e implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f113922d;

    public e(g gVar) {
        this.f113922d = gVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException, NumberFormatException {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderJumpInfo finderJumpInfo = null;
        if (i16 - ((n0) adapter).X() < 0) {
            m2.j("FinderLotteryHistoryContract.Presenter", "onItemClick: click header position = " + i16, null);
        } else {
            j5 j5Var = (j5) holder.f20435i;
            if (j5Var instanceof v2) {
                v2 v2Var = (v2) j5Var;
                Intent intent = new Intent();
                bv4.m mVarC = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
                int integer = v2Var.f355632d.getInteger(0);
                x05 x05Var = v2Var.f355632d;
                if (integer != 2) {
                    g gVar = this.f113922d;
                    if (gVar.f113924h != 2) {
                        intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", x05Var.getLong(8));
                        intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", x05Var.getLong(5));
                        intent.putExtra("KEY_LOTTERY_ID", x05Var != null ? x05Var.getString(4) : null);
                        intent.putExtra("KEY_SCENE", gVar.f113924h);
                        Activity activity = (Activity) context;
                        intent.putExtra("KEY_SHOW_SETTING_TITLE", activity.getIntent().getBooleanExtra("KEY_SHOW_SETTING_TITLE", false));
                        ((j0) ((na) bv4.n0.c(na.class))).ld(activity, intent);
                        ((h0) bv4.n0.c(h0.class)).hc(g1.f433888p, "");
                        return;
                    }
                    String str = gVar.f113925i;
                    intent.putExtra("KEY_LIVE_ANCHOR_USERNAME", str);
                    intent.putExtra("FROM_SCENE", 2);
                    s1 s1VarB = b32.h.f11556a.b(str);
                    if (s1VarB != null) {
                        intent.putExtra("FINDER_NICKNAME", s1VarB.G0());
                    }
                    intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", x05Var.getLong(8));
                    byte[] bArr = gVar.f113926m;
                    if (bArr != null) {
                        intent.putExtra("KEY_LIVE_COOKIES", bArr);
                    }
                    ((mz.m) ((q) bv4.n0.c(q.class))).getClass();
                    String str2 = ex1.a.f224471n;
                    intent.putExtra("KEY_FROM_COMMENT_SCENE", str2 != null ? str2 : "");
                    intent.putExtra("KEY_LOTTERY_HISTORY_SOURCE", gVar.f113927n);
                    intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", x05Var.getLong(5));
                    intent.putExtra("KEY_LOTTERY_ID", x05Var != null ? x05Var.getString(4) : null);
                    ((j0) ((na) bv4.n0.c(na.class))).dd((Activity) context, intent);
                    bv4.m mVarC2 = bv4.n0.c(p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    p0.Md((p0) mVarC2, c4.f433788p, "", null, 0, null, 28, null);
                    ((kq1.a) ((v) bv4.n0.c(v.class))).hc("finder_live_lottery_record_item", view, l5.f228148u1.a(), 25561);
                    return;
                }
                m2.j("FinderLotteryHistoryContract.Presenter", "onItemClick: click gift", null);
                FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
                com.tencent.mm.protobuf.g byteString = x05Var.getByteString(7);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        finderJumpInfo2.parseFrom(bArrG);
                        finderJumpInfo = finderJumpInfo2;
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                if (finderJumpInfo != null) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    t2 t2Var = t2.f429717a;
                    l0 l0Var = new l0(finderJumpInfo);
                    l0Var.f429624n = 0;
                    t2.g(t2Var, context, l0Var, 0, null, 8, null);
                }
            }
        }
    }
}
