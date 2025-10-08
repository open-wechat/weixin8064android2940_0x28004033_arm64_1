package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity;
import com.tencent.mm.plugin.textstatus.ui.cb;
import com.tencent.mm.plugin.textstatus.ui.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import e64.n1;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f163355d;

    /* renamed from: e */
    public Object f163356e;

    /* renamed from: f */
    public int f163357f;

    /* renamed from: g */
    public final /* synthetic */ Context f163358g;

    /* renamed from: h */
    public final /* synthetic */ String f163359h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f163358g = context;
        this.f163359h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f163358g, this.f163359h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        r3 r3Var;
        b64.f fVar;
        Object[] objArr;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163357f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        Context context = this.f163358g;
        oh5.f0 f0Var2 = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t54.d0 d0Var = t54.e0.f361620c;
            LinkedList historyData = t54.e0.f361623f;
            b64.f fVarM = r44.f0.f341985a.M(tf1.a.a());
            StringBuilder sb6 = new StringBuilder("get getTopicStrengthHistoryEntrance self textStatus >> ");
            sb6.append(fVarM != null ? fVarM.field_StatusID : null);
            m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", sb6.toString(), null);
            if (!(historyData == null || historyData.isEmpty())) {
                kotlin.jvm.internal.o.g(historyData, "historyData");
                if ((historyData.isEmpty() || fVarM == null || (!fVarM.O0() && (fVarM.O0() || !kotlin.jvm.internal.o.b(((n1) historyData.getFirst()).f219249d, fVarM.field_StatusID)))) ? false : true) {
                    m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "get cache data", null);
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    c1 c1VarA = zVar.a((AppCompatActivity) context).a(cb.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    cb cbVar = (cb) c1VarA;
                    cbVar.f163852e.clear();
                    ArrayList arrayList = cbVar.f163852e;
                    if (fVarM != null && fVarM.O0()) {
                        arrayList.add(fVarM);
                    }
                    arrayList.addAll(historyData);
                    l3.b(TextStatusCardFeedsActivity.f163539p, this.f163358g, tf1.a.a(), 1001, "SCENE_HISTORY_FEED", null, null, null, this.f163359h, 112, null);
                    return f0Var;
                }
            }
            m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "get cgi data", null);
            r3 r3VarG = r3.g(context, is4.a.r(context, R.string.vx), false, 0, null);
            this.f163355d = fVarM;
            this.f163356e = r3VarG;
            this.f163357f = 1;
            objG = kotlinx.coroutines.l.g(p1.f293216c, new v54.a(1L, 0L, 50L, null), this);
            if (objG == aVar) {
                return aVar;
            }
            r3Var = r3VarG;
            fVar = fVarM;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (r3) this.f163356e;
            fVar = (b64.f) this.f163355d;
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        LinkedList linkedList = (LinkedList) objG;
        if (linkedList != null) {
            String str2 = this.f163359h;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(cb.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            cb cbVar2 = (cb) c1VarA2;
            cbVar2.f163852e.clear();
            ArrayList arrayList2 = cbVar2.f163852e;
            if (fVar != null && fVar.O0()) {
                arrayList2.add(fVar);
            }
            arrayList2.addAll(linkedList);
            r3Var.dismiss();
            t54.d0 d0Var2 = t54.e0.f361620c;
            m2.j("MicroMsg.TopicSelfItemHelper", "setHistoryCacheList >> " + linkedList.size(), null);
            LinkedList linkedList2 = t54.e0.f361623f;
            linkedList2.clear();
            linkedList2.addAll(linkedList);
            objArr = null;
            str = "MicroMsg.TextStatus.TopicSelfItemConvert";
            l3.b(TextStatusCardFeedsActivity.f163539p, context, tf1.a.a(), 1001, "SCENE_HISTORY_FEED", null, null, null, str2, 112, null);
            f0Var2 = f0Var;
        } else {
            objArr = null;
            str = "MicroMsg.TextStatus.TopicSelfItemConvert";
        }
        if (f0Var2 == null) {
            m2.e(str, "jumpHistoryCardUI get data error", objArr);
            r3Var.dismiss();
        }
        return f0Var;
    }
}
