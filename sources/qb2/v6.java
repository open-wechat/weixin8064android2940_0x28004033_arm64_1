package qb2;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b70;
import wq4.c70;
import wq4.wf5;

/* loaded from: classes3.dex */
public final class v6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z52.h f335024d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f335024d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v6(this.f335024d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v6 v6Var = (v6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c70 c70VarK0;
        c70 c70Var;
        String str;
        String str2;
        int i16;
        int i17;
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w6 w6Var = w6.f335063a;
        String str3 = null;
        if (nc.f334703o) {
            z52.h hVar = this.f335024d;
            b70 b70VarJ0 = hVar.J0();
            if (b70VarJ0 != null) {
                w6Var.c("fetchCustomGiftResource", hVar, b70VarJ0);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "fetchCustomGiftResource resourceList size:" + b70VarJ0.getList(2).size() + ",lazyLoadCustomGiftPagResource:" + nc.f334704p, null);
                LinkedList<c70> list = b70VarJ0.getList(2);
                kotlin.jvm.internal.o.f(list, "getResource_list(...)");
                for (c70 c70Var2 : list) {
                    if (nc.f334704p) {
                        c70Var = c70Var2;
                        str = "field_rewardProductId";
                        str2 = "field_name";
                        i16 = 0;
                    } else {
                        wf5 wf5Var = (wf5) c70Var2.getCustom(3);
                        String string2 = wf5Var != null ? wf5Var.getString(0) : str3;
                        String field_rewardProductId = hVar.field_rewardProductId;
                        kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
                        String field_name = hVar.field_name;
                        kotlin.jvm.internal.o.f(field_name, "field_name");
                        c70Var = c70Var2;
                        str = "field_rewardProductId";
                        str2 = "field_name";
                        w6Var.d(string2, field_rewardProductId, field_name, false, false);
                        wf5 wf5Var2 = (wf5) c70Var.getCustom(4);
                        if (wf5Var2 != null) {
                            i17 = 0;
                            string = wf5Var2.getString(0);
                        } else {
                            i17 = 0;
                            string = null;
                        }
                        String str4 = hVar.field_rewardProductId;
                        kotlin.jvm.internal.o.f(str4, str);
                        String str5 = hVar.field_name;
                        kotlin.jvm.internal.o.f(str5, str2);
                        i16 = i17;
                        w6Var.d(string, str4, str5, false, true);
                    }
                    wf5 wf5Var3 = (wf5) c70Var.getCustom(2);
                    String string3 = wf5Var3 != null ? wf5Var3.getString(i16) : null;
                    String str6 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(str6, str);
                    String str7 = hVar.field_name;
                    kotlin.jvm.internal.o.f(str7, str2);
                    w6Var.d(string3, str6, str7, true, false);
                    wf5 wf5Var4 = (wf5) c70Var.getCustom(5);
                    String string4 = wf5Var4 != null ? wf5Var4.getString(i16) : null;
                    String str8 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(str8, str);
                    String str9 = hVar.field_name;
                    kotlin.jvm.internal.o.f(str9, str2);
                    w6Var.d(string4, str8, str9, true, false);
                    StringBuilder sb6 = new StringBuilder("fetchCustomGiftResource ");
                    sb6.append(hVar.field_name);
                    sb6.append(" animation is null:");
                    wf5 wf5Var5 = (wf5) c70Var.getCustom(3);
                    String string5 = wf5Var5 != null ? wf5Var5.getString(i16) : null;
                    boolean z16 = 1;
                    z16 = 1;
                    sb6.append((string5 == null || string5.length() == 0) ? 1 : i16);
                    sb6.append(",landscape_animation is null:");
                    wf5 wf5Var6 = (wf5) c70Var.getCustom(4);
                    String string6 = wf5Var6 != null ? wf5Var6.getString(i16) : null;
                    if (string6 != null && string6.length() != 0) {
                        z16 = i16;
                    }
                    sb6.append(z16);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb6.toString(), null);
                    str3 = null;
                }
                if (nc.f334704p && (c70VarK0 = hVar.K0(hVar.F0())) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "fetchCustomGiftResource default resource:" + ah0.b0.g(c70VarK0), null);
                    wf5 wf5Var7 = (wf5) c70VarK0.getCustom(3);
                    String string7 = wf5Var7 != null ? wf5Var7.getString(0) : null;
                    String field_rewardProductId2 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId2, "field_rewardProductId");
                    String field_name2 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name2, "field_name");
                    w6Var.d(string7, field_rewardProductId2, field_name2, false, false);
                    wf5 wf5Var8 = (wf5) c70VarK0.getCustom(4);
                    String string8 = wf5Var8 != null ? wf5Var8.getString(0) : null;
                    String field_rewardProductId3 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId3, "field_rewardProductId");
                    String field_name3 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name3, "field_name");
                    w6Var.d(string8, field_rewardProductId3, field_name3, false, true);
                }
                wf5 wf5Var9 = (wf5) b70VarJ0.getCustom(5);
                String string9 = wf5Var9 != null ? wf5Var9.getString(0) : null;
                String field_rewardProductId4 = hVar.field_rewardProductId;
                kotlin.jvm.internal.o.f(field_rewardProductId4, "field_rewardProductId");
                String field_name4 = hVar.field_name;
                kotlin.jvm.internal.o.f(field_name4, "field_name");
                w6Var.d(string9, field_rewardProductId4, field_name4, false, false);
                wf5 wf5Var10 = (wf5) b70VarJ0.getCustom(6);
                String string10 = wf5Var10 != null ? wf5Var10.getString(0) : null;
                String field_rewardProductId5 = hVar.field_rewardProductId;
                kotlin.jvm.internal.o.f(field_rewardProductId5, "field_rewardProductId");
                String field_name5 = hVar.field_name;
                kotlin.jvm.internal.o.f(field_name5, "field_name");
                w6Var.d(string10, field_rewardProductId5, field_name5, false, true);
                wf5 wf5Var11 = (wf5) b70VarJ0.getCustom(4);
                String string11 = wf5Var11 != null ? wf5Var11.getString(0) : null;
                String field_rewardProductId6 = hVar.field_rewardProductId;
                kotlin.jvm.internal.o.f(field_rewardProductId6, "field_rewardProductId");
                String field_name6 = hVar.field_name;
                kotlin.jvm.internal.o.f(field_name6, "field_name");
                w6Var.d(string11, field_rewardProductId6, field_name6, true, false);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "fetchCustomGiftResource but disable!", null);
        }
        return oh5.f0.f319900a;
    }
}
