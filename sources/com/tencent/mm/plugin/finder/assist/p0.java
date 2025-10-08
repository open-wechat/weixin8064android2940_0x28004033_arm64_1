package com.tencent.mm.plugin.finder.assist;

import android.util.Base64;
import wq4.kg1;
import wq4.yl;
import x52.nl;

/* loaded from: classes3.dex */
public final class p0 {

    /* renamed from: a */
    public static final p0 f96971a = new p0();

    public final boolean a(tb2.e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<this>");
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.U4).getValue()).p()).intValue() == 1;
        boolean z17 = z16 || ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.e0) eVar.a(zd2.e0.class)).f443730f).getValue()).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxCommon", "svr enable:" + ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.e0) eVar.a(zd2.e0.class)).f443730f).getValue()).booleanValue() + ", local enable:" + z16, null);
        return z17;
    }

    public final String b(yl ylVar) {
        String strEncodeToString;
        kotlin.jvm.internal.o.g(ylVar, "<this>");
        StringBuilder sb6 = new StringBuilder("hashCode:");
        sb6.append(ylVar.hashCode());
        sb6.append(", liveId:");
        sb6.append(ah0.v.t(ylVar.f415306f));
        sb6.append(", boxId:");
        kg1 kg1Var = ylVar.f415304d;
        String str = null;
        sb6.append(kg1Var != null ? kg1Var.getString(1) : null);
        sb6.append(", lastEnterTimeStamp:");
        sb6.append(ylVar.f415308h);
        sb6.append(", dataSize:");
        sb6.append(ylVar.f415307g.size());
        sb6.append(", lastBuffer:");
        com.tencent.mm.protobuf.g gVar = ylVar.f415305e;
        if (gVar != null) {
            try {
                strEncodeToString = Base64.encodeToString(gVar.g(), 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder", "ByteString encode failed.", null);
                strEncodeToString = "";
            }
            str = strEncodeToString;
        }
        sb6.append(str);
        sb6.append('}');
        return sb6.toString();
    }

    public final void c(String tag, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "mainFlowLog ".concat(str), null);
    }

    public final void d(String tag, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "memDataLog ".concat(str), null);
    }

    public final void e(String tag, int i16, tb2.e buContext) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.U4).getValue()).p()).intValue() == 1;
        boolean zY = ah0.v.y(i16, 16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxCommon", "setBoxEnableByFlag tag:" + tag + ", flag:" + i16 + ", enable:" + zY, null);
        ((kotlinx.coroutines.flow.g3) ((zd2.e0) buContext.a(zd2.e0.class)).f443730f).i(Boolean.valueOf(z16 || zY));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxCommon", "[commentHeightChange] setBoxEnableByFlag change", null);
        ((zd2.t4) buContext.a(zd2.t4.class)).A.postValue(null);
    }
}
