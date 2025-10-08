package kd2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dz0.qa;
import f12.a1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import rg0.j1;
import wq4.cv0;
import wq4.dr4;
import wq4.ez5;
import wq4.fz1;
import wq4.sv1;
import wq4.tj1;
import wq4.v52;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f288495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f288496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(m82.h hVar, Continuation continuation, g0 g0Var, h0 h0Var) {
        super(2, continuation);
        this.f288494d = hVar;
        this.f288495e = g0Var;
        this.f288496f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f288494d, continuation, this.f288495e, this.f288496f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        fz1 fz1Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cv0 cv0Var = (cv0) ((m82.i) this.f288494d).f303345b;
        String strL = null;
        m2.j(this.f288495e.f288471d, "result success", null);
        String str = "";
        this.f288496f.f292782d = new h(0, "", cv0Var);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = cv0Var.R;
        if (linkedList2 != null) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                LinkedList list = ((sv1) it.next()).getList(0);
                if (list != null) {
                    if (!(!list.isEmpty())) {
                        list = null;
                    }
                    if (list != null) {
                        linkedList.addAll(list);
                    }
                }
            }
        }
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_ACCOUNT_LIVE_RECOMMEND_SWITCH_SETTING_BOOLEAN_SYNC;
        v52 v52Var = cv0Var.E;
        r2VarD.x(y2Var, Boolean.valueOf(v52Var != null ? v52Var.getBoolean(0) : false));
        r2 r2VarD2 = j1.u().d();
        y2 y2Var2 = y2.USERINFO_ACCOUNT_LIVE_RECOMMEND_CONFIG_STRING_SYNC;
        v52 v52Var2 = cv0Var.E;
        if (v52Var2 != null && (fz1Var = (fz1) v52Var2.getCustom(1)) != null) {
            strL = x8.l(fz1Var.toByteArray());
        }
        if (strL == null) {
            strL = "";
        }
        r2VarD2.x(y2Var2, strL);
        r2 r2VarD3 = j1.u().d();
        y2 y2Var3 = y2.USERINFO_ACCOUNT_LIVE_HAS_SING_SONG_ABILITY_SETTING_BOOLEAN_SYNC;
        ez5 ez5Var = cv0Var.F;
        r2VarD3.x(y2Var3, Boolean.valueOf(ez5Var != null ? ez5Var.getBoolean(2) : false));
        ((a1) ((qa) n0.c(qa.class))).getClass();
        List list2 = com.tencent.mm.plugin.finder.feed.model.j1.f102219d;
        list2.clear();
        list2.addAll(linkedList);
        r2 r2VarD4 = j1.u().d();
        y2 y2Var4 = y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_URL_STRING_SYNC;
        tj1 tj1Var = cv0Var.H;
        if (tj1Var != null && (string = tj1Var.getString(1)) != null) {
            str = string;
        }
        r2VarD4.x(y2Var4, str);
        r2 r2VarD5 = j1.u().d();
        y2 y2Var5 = y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_ENABLED_BOOLEAN_SYNC;
        tj1 tj1Var2 = cv0Var.H;
        r2VarD5.x(y2Var5, Boolean.valueOf(tj1Var2 != null ? tj1Var2.getBoolean(0) : false));
        r2 r2VarD6 = j1.u().d();
        y2 y2Var6 = y2.USERINFO_SENSITIVE_WORDS_LIMIT_INT;
        dr4 dr4Var = cv0Var.K;
        r2VarD6.x(y2Var6, new Integer(dr4Var != null ? dr4Var.getInteger(0) : 500));
        return oh5.f0.f319900a;
    }
}
