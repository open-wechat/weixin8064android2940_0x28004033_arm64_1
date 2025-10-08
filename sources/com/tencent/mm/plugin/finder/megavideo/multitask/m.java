package com.tencent.mm.plugin.finder.megavideo.multitask;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.ArrayMap;
import bv4.n0;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import dl2.w;
import dz0.a8;
import dz0.w6;
import fk2.p5;
import gf5.i30;
import gf5.l30;
import gf5.m30;
import gf5.qj;
import gf5.sl;
import gf5.u30;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import n53.g1;
import oh5.f0;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;
import urgen.ur_54A4.UR_6075;
import wq4.al2;
import wq4.dg4;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes2.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final void a(MultiTaskInfo multiTaskInfo, yf4 yf4Var, boolean z16, Activity activity) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        Bundle bundle = new Bundle();
        if (yf4Var != null) {
            r30 r30Var = new r30();
            r30Var.set(3, z.f51272c);
            r30Var.set(0, yf4Var);
            r30Var.set(2, Boolean.valueOf(!z16));
            if (activity != null) {
                dg4 dg4Var = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).aa(activity, 5);
                r30Var.set(1, dg4Var != null ? dg4Var.getString(0) : null);
            }
            bundle.putByteArray("key_multi_task_common_info", r30Var.toByteArray());
            obj = f0.f319900a;
        }
        if (obj == null) {
            r30 r30Var2 = new r30();
            r30Var2.set(3, z.f51272c);
            r30Var2.set(2, Boolean.valueOf(!z16));
            bundle.putByteArray("key_multi_task_common_info", r30Var2.toByteArray());
        }
        bundle.putBoolean("megavideo_openFormMultiTask", z16);
        if (a3.q()) {
            b(multiTaskInfo, bundle, z16, activity);
        } else {
            bundle.putParcelable("multiTaskInfo", multiTaskInfo);
            d0.f(z9.f182649a, bundle, j.class);
        }
    }

    public final void b(MultiTaskInfo multiTaskInfo, Bundle bundle, boolean z16, Activity activity) {
        int i16;
        qj qjVar = new qj();
        try {
            qjVar.parseFrom(multiTaskInfo.field_data);
        } catch (Throwable th6) {
            m2.e("MegaVideoMultiTaskHelper", "FinderLongVideoStarContext parse fail", th6);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i17 = g1.f308956d;
        String strUR_BC6E = UR_6075.UR_BC6E();
        u30 u30Var = new u30();
        u30Var.f(strUR_BC6E);
        u30Var.f244861n = qjVar.f243712d;
        Boolean bool = Boolean.TRUE;
        ArrayMap arrayMap = u30Var.f244872y;
        arrayMap.put(100, bool);
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        Intent intent = new Intent();
        ((a8) ((i9) n0.c(i9.class))).Pa(4, intent);
        u30Var.d(0);
        if (z16) {
            h0Var.f292782d = ((w6) ((f5) n0.c(f5.class))).Rb(18, 2, 0, intent);
            intent.putExtra("key_extra_info", "{\"feedid\":" + multiTaskInfo.field_id + '}');
            l0 l0Var = (l0) n0.c(l0.class);
            String field_id = multiTaskInfo.field_id;
            kotlin.jvm.internal.o.f(field_id, "field_id");
            int iGa = ((p1) l0Var).ga(field_id, multiTaskInfo.field_type);
            p5 p5Var = p5.f230556a;
            al2 al2Var = new al2();
            al2Var.set(1, (String) h0Var.f292782d);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", multiTaskInfo.field_id);
            jSONObject.put("feed_index", iGa + 1);
            jSONObject.put("import_time", multiTaskInfo.field_createTime);
            p5.e(p5Var, al2Var, "float_feed", 1, jSONObject, false, 16, null);
            i16 = 0;
        } else {
            i16 = 0;
            h0Var.f292782d = ((w6) ((f5) n0.c(f5.class))).Rb(17, 2, 0, intent);
        }
        j42.z.a(intent, i16, null, 3, null);
        bundle.putAll(intent.getExtras());
        long jY = v.Y(qjVar.hasFieldNumber(31) ? qjVar.f243714f : "");
        int iE = (int) (w.f214876a.e("", "", jY) * 1000);
        if (iE <= 0) {
            iE = qjVar.f243713e;
        }
        u30Var.g(iE);
        Context context = activity != null ? activity : a3.f181960a;
        FinderItem finderItemH = cl2.k.f24702a.h(jY);
        if (((finderItemH == null || !finderItemH.isUrlValid()) ? i16 : 1) != 0) {
            l30 l30Var = new l30();
            l30Var.d(new sl().parseFrom(finderItemH.getFeedObject().toByteArray()));
            u30Var.e(l30Var);
        } else {
            m30 m30Var = new m30();
            String str = qjVar.hasFieldNumber(33) ? qjVar.f243716h : "";
            kotlin.jvm.internal.o.f(str, "getFeedSessionBuffer(...)");
            int i18 = str.length() > 0 ? 1 : i16;
            boolean[] zArr = m30Var.f242181h;
            if (i18 != 0) {
                m30Var.f242179f = qjVar.hasFieldNumber(33) ? qjVar.f243716h : "";
                zArr[3] = true;
            }
            m30Var.f242177d = qjVar.hasFieldNumber(31) ? qjVar.f243714f : "";
            zArr[1] = true;
            m30Var.f242178e = qjVar.hasFieldNumber(32) ? qjVar.f243715g : "";
            zArr[2] = true;
            u30Var.f244863p = m30Var;
            arrayMap.put(102, bool);
        }
        String str2 = qjVar.hasFieldNumber(54) ? qjVar.f243720o : "";
        kotlin.jvm.internal.o.f(str2, "getChannelIdStr(...)");
        if (str2.length() > 0) {
            i16 = 1;
        }
        if (i16 != 0) {
            i30 i30Var = new i30();
            i30Var.f240875n = qjVar.hasFieldNumber(54) ? qjVar.f243720o : "";
            boolean[] zArr2 = i30Var.f240878q;
            zArr2[8] = true;
            i30Var.f240873i = qjVar.f243719n;
            zArr2[6] = true;
            i30Var.f240871g = qjVar.f243718m;
            zArr2[4] = true;
            i30Var.f240868d = qjVar.hasFieldNumber(51) ? qjVar.f243717i : "";
            zArr2[1] = true;
            i30Var.f240870f = qjVar.hasFieldNumber(55) ? qjVar.f243721p : "";
            zArr2[3] = true;
            if (u30Var.b() != null && u30Var.b().f241853g[1]) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(u30Var.b());
                i30Var.f240869e = linkedList;
                zArr2[2] = true;
            }
            u30Var.f244865r = i30Var;
            arrayMap.put(202, bool);
        } else {
            u30Var.f244858h = 40;
            arrayMap.put(50, bool);
        }
        byte[] byteArray = u30Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        linkedHashMap.put("open_params", byteArray);
        zs4.b.g(new k(context, linkedHashMap, bundle, h0Var));
    }
}
