package com.tencent.mm.plugin.websearch;

import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import pq3.u4;

/* loaded from: classes.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public String f171578d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f171579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f171580f;

    public o0(r0 r0Var, g0 g0Var) {
        this.f171580f = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(this.f171578d);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                TimeLineObject timeLineObjectDa = ((u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).da(jSONArray.getString(i16));
                h50.e eVar = (h50.e) bv4.n0.c(h50.e.class);
                rg0.j1.i();
                String strE = rg0.j1.u().e();
                ((g50.e) eVar).getClass();
                iv0.r rVarC = iv0.u.c(strE, timeLineObjectDa, 9, null);
                if (rVarC != null) {
                    arrayList.add(rVarC);
                }
            }
            boolean z16 = this.f171579e;
            r0 r0Var = this.f171580f;
            if (!z16 || (list = r0Var.f171599o) == null) {
                r0Var.f171599o = arrayList;
            } else {
                list.addAll(arrayList);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
        }
    }
}
