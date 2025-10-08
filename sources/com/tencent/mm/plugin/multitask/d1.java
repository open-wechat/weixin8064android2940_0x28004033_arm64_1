package com.tencent.mm.plugin.multitask;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class d1 implements c93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f141617a;

    public d1(i1 i1Var) {
        this.f141617a = i1Var;
    }

    @Override // c93.b
    public final void a(List list) throws JSONException {
        if (list != null) {
            i1 i1Var = this.f141617a;
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator it = list.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    MultiTaskInfo multiTaskInfo = (MultiTaskInfo) it.next();
                    JSONObject jSONObjectD0 = MultiTaskInfo.D0(multiTaskInfo.field_id, multiTaskInfo.field_type);
                    if (jSONObjectD0 != null) {
                        int i17 = i16 + 1;
                        jSONArray.put(i16, jSONObjectD0);
                        String field_id = multiTaskInfo.field_id;
                        kotlin.jvm.internal.o.f(field_id, "field_id");
                        if (!i1Var.fa(field_id, multiTaskInfo.field_type)) {
                            CopyOnWriteArrayList copyOnWriteArrayList = i1Var.f141639g;
                            String field_id2 = multiTaskInfo.field_id;
                            kotlin.jvm.internal.o.f(field_id2, "field_id");
                            copyOnWriteArrayList.add(new a93.r(field_id2, multiTaskInfo.field_type));
                        }
                        i16 = i17;
                    }
                }
            } catch (JSONException e16) {
                m2.n(i1Var.f141636d, e16, "restoreDataFromStorageToMMKV fail, exception:%s", e16);
            }
            String string = jSONArray.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            r4.H(i1Var.f141643n).A(i1Var.f141640h, string);
            i1Var.f141638f = true;
            String str = i1Var.f141636d;
            StringBuilder sb6 = new StringBuilder("restore data done! multiTaskInfoList: ");
            CopyOnWriteArrayList copyOnWriteArrayList2 = i1Var.f141639g;
            ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArrayList2, 10));
            Iterator it5 = copyOnWriteArrayList2.iterator();
            while (it5.hasNext()) {
                a93.r rVar = (a93.r) it5.next();
                arrayList.add(rVar.f1797b + '_' + rVar.f1796a);
            }
            sb6.append(arrayList);
            m2.j(str, sb6.toString(), null);
            mx2.i iVar = (mx2.i) bv4.n0.c(mx2.i.class);
            if (iVar != null) {
                iVar.cc(list);
            }
            String strB = u0.f141695a.b("Home");
            if (w6.k(strB)) {
                w6.h(strB);
            }
        }
    }
}
