package com.tencent.mm.plugin.finder.megavideo.multitask;

import ah0.v;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import dz0.a8;
import dz0.w6;
import fk2.p5;
import j42.z;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b0;
import ph5.d0;
import ph5.n0;
import pp2.f5;
import pp2.i9;
import wq4.al2;
import wq4.f94;

/* loaded from: classes2.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final Bundle a(MultiTaskInfo multiTaskInfo, boolean z16) throws JSONException {
        f0 f0Var;
        f94 f94Var = new f94();
        try {
            f94Var.parseFrom(multiTaskInfo.field_data);
        } catch (Throwable th6) {
            m2.e("FinderVideoMultiTaskHelper", "MegaVideoFloatBallInfo parse fail", th6);
        }
        Intent intent = new Intent();
        LinkedList list = f94Var.getList(6);
        kotlin.jvm.internal.o.f(list, "getCacheNewVideoList(...)");
        if (n0.Y(list, f94Var.getInteger(2)) == null) {
            m2.e("FinderVideoMultiTaskHelper", "onTaskBarItemClicked: currVideoPos item is null pos = " + f94Var.getInteger(2), null);
            f94Var.set(2, 0);
        }
        f94Var.set(0, multiTaskInfo.field_id);
        LinkedList<FinderObject> list2 = f94Var.getList(6);
        kotlin.jvm.internal.o.f(list2, "getCacheNewVideoList(...)");
        ArrayList arrayList = new ArrayList(d0.q(list2, 10));
        for (FinderObject finderObject : list2) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(t.f214868a.p(o30Var.a(finderObject, 1)));
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) n0.Y(arrayList, f94Var.getInteger(2));
        List listC = baseFinderFeed != null ? b0.c(baseFinderFeed) : new LinkedList();
        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) n0.X(listC);
        if (baseFinderFeed2 != null) {
            m2.j("FinderVideoMultiTaskHelper", "handleClickMultiTask: case1, enter feed id=" + v.t(baseFinderFeed2.getFeedObject().getId()) + ", isFromMultiTask=" + z16, null);
            if (f94Var.getLong(7) > kc.c()) {
                m2.j("FinderVideoMultiTaskHelper", "handleClickMultiTask: had valid cache feed", null);
                z.b(intent, f94Var.getInteger(2), listC, f94Var.getByteString(4), null);
                if (z16) {
                    cl2.k kVar = cl2.k.f24702a;
                    FinderItem feedObject = baseFinderFeed2.getFeedObject();
                    cl2.j jVar = cl2.j.f24690b;
                    kVar.o(feedObject, cl2.j.f24700l);
                }
            }
            intent.putExtra("KEY_CACHE_OBJECT_ID", baseFinderFeed2.getFeedObject().getId());
            intent.putExtra("KEY_CACHE_OBJECT_NONCE_ID", baseFinderFeed2.getFeedObject().getObjectNonceId());
            if (z16) {
                intent.putExtra("feed_object_id", baseFinderFeed2.getFeedObject().getId());
                intent.putExtra("feed_object_nonceId", baseFinderFeed2.getFeedObject().getObjectNonceId());
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("FinderVideoMultiTaskHelper", "handleClickMultiTask: case2 enter feed id=" + v.t(f94Var.getLong(9)) + ", isFromMultiTask=" + z16, null);
            intent.putExtra("KEY_CACHE_OBJECT_ID", f94Var.getLong(9));
            if (z16) {
                intent.putExtra("feed_object_id", f94Var.getLong(9));
            }
        }
        ((a8) ((i9) bv4.n0.c(i9.class))).Pa(4, intent);
        intent.putExtra("KEY_ROUTER_UI", 0);
        intent.putExtra("KEY_FLOAT_BALL_INFO", f94Var.toByteArray());
        intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", f94Var.getInteger(3) * 1000);
        ((p1) ((l0) bv4.n0.c(l0.class))).getClass();
        intent.putExtra("KEY_VIDEO_THUMB_LOCAL_PATH", u0.f141695a.c(multiTaskInfo));
        if (z16) {
            String strRb = ((w6) ((f5) bv4.n0.c(f5.class))).Rb(18, 2, 25, intent);
            intent.putExtra("key_extra_info", "{\"feedid\":" + multiTaskInfo.field_id + '}');
            l0 l0Var = (l0) bv4.n0.c(l0.class);
            String field_id = multiTaskInfo.field_id;
            kotlin.jvm.internal.o.f(field_id, "field_id");
            int iGa = ((p1) l0Var).ga(field_id, multiTaskInfo.field_type);
            p5 p5Var = p5.f230556a;
            al2 al2Var = new al2();
            al2Var.set(1, strRb);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", multiTaskInfo.field_id);
            jSONObject.put("feed_index", iGa + 1);
            jSONObject.put("import_time", multiTaskInfo.field_createTime);
            p5.e(p5Var, al2Var, "float_feed", 1, jSONObject, false, 16, null);
        } else {
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(17, 2, 4, intent);
        }
        z.a(intent, 0, null, 3, null);
        return intent.getExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007e  */
    /* JADX WARN: Type inference failed for: r9v11, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.plugin.multitask.model.MultiTaskInfo r9, wq4.yf4 r10, boolean r11, android.app.Activity r12) {
        /*
            r8 = this;
            java.lang.String r0 = "multiTaskInfo"
            kotlin.jvm.internal.o.g(r9, r0)
            boolean r1 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r1 == 0) goto L10
            android.os.Bundle r9 = r8.a(r9, r11)
            goto L2e
        L10:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r1.putParcelable(r0, r9)
            java.lang.String r9 = "isFromMultiTask"
            r1.putBoolean(r9, r11)
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.z9.f182649a
            java.lang.Class<com.tencent.mm.plugin.finder.megavideo.multitask.a> r0 = com.tencent.mm.plugin.finder.megavideo.multitask.a.class
            android.os.Parcelable r9 = com.tencent.mm.ipcinvoker.d0.f(r9, r1, r0)
            android.os.Bundle r9 = (android.os.Bundle) r9
            if (r9 != 0) goto L2e
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
        L2e:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            if (r9 == 0) goto L38
            r2.putExtras(r9)
        L38:
            java.lang.String r9 = "key_multi_task_common_info"
            r0 = 2
            r1 = 3
            r7 = 0
            if (r10 == 0) goto L7e
            wq4.r30 r3 = new wq4.r30
            r3.<init>()
            java.lang.String r4 = com.tencent.mm.app.z.f51272c
            r3.set(r1, r4)
            r3.set(r7, r10)
            r10 = r11 ^ 1
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r3.set(r0, r10)
            if (r12 == 0) goto L74
            java.lang.Class<z80.e> r10 = z80.e.class
            bv4.m r10 = bv4.n0.c(r10)
            z80.e r10 = (z80.e) r10
            r4 = 5
            y80.e r10 = (y80.e) r10
            com.tencent.mm.protobuf.f r10 = r10.aa(r12, r4)
            wq4.dg4 r10 = (wq4.dg4) r10
            if (r10 == 0) goto L6f
            java.lang.String r10 = r10.getString(r7)
            goto L70
        L6f:
            r10 = 0
        L70:
            r4 = 1
            r3.set(r4, r10)
        L74:
            byte[] r10 = r3.toByteArray()
            android.content.Intent r10 = r2.putExtra(r9, r10)
            if (r10 != 0) goto L98
        L7e:
            wq4.r30 r10 = new wq4.r30
            r10.<init>()
            java.lang.String r3 = com.tencent.mm.app.z.f51272c
            r10.set(r1, r3)
            r1 = r11 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r10.set(r0, r1)
            byte[] r10 = r10.toByteArray()
            r2.putExtra(r9, r10)
        L98:
            r9 = 536870912(0x20000000, float:1.0842022E-19)
            r2.addFlags(r9)
            java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r9 = com.tencent.mm.plugin.finder.assist.j0.class
            if (r11 == 0) goto Lb4
            bv4.m r9 = bv4.n0.c(r9)
            com.tencent.mm.plugin.finder.assist.j0 r9 = (com.tencent.mm.plugin.finder.assist.j0) r9
            if (r12 == 0) goto Lab
            r10 = r12
            goto Lad
        Lab:
            android.content.Context r10 = com.tencent.mm.sdk.platformtools.a3.f181960a
        Lad:
            kotlin.jvm.internal.o.d(r10)
            r9.Ke(r10, r2, r7, r7)
            goto Ld2
        Lb4:
            bv4.m r9 = bv4.n0.c(r9)
            java.lang.String r10 = "getService(...)"
            kotlin.jvm.internal.o.f(r9, r10)
            r0 = r9
            com.tencent.mm.plugin.finder.assist.j0 r0 = (com.tencent.mm.plugin.finder.assist.j0) r0
            if (r12 == 0) goto Lc4
            r1 = r12
            goto Lc7
        Lc4:
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = r9
        Lc7:
            kotlin.jvm.internal.o.d(r1)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            com.tencent.mm.plugin.finder.assist.j0.Xe(r0, r1, r2, r3, r4, r5, r6)
        Ld2:
            if (r11 == 0) goto Ld9
            if (r12 == 0) goto Ld9
            r12.overridePendingTransition(r7, r7)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.multitask.c.b(com.tencent.mm.plugin.multitask.model.MultiTaskInfo, wq4.yf4, boolean, android.app.Activity):void");
    }
}
