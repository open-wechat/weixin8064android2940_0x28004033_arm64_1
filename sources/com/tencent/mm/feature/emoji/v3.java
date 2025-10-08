package com.tencent.mm.feature.emoji;

import android.content.Context;

@cv4.b
/* loaded from: classes10.dex */
public final class v3 extends bv4.w implements com.tencent.mm.feature.emoji.api.q6 {

    /* renamed from: d, reason: collision with root package name */
    public final String f62681d = "EmoticonPageFeatureService";

    public void aa(Context context, vj.l7 pageContext) {
        kotlin.jvm.internal.o.g(pageContext, "pageContext");
        if (!(pageContext instanceof vj.v)) {
            vc5.g.d(this.f62681d, "unable to handle this page context");
            return;
        }
        ju1.a aVar = new ju1.a();
        vj.v vVar = (vj.v) pageContext;
        aVar.f383014f = vVar.f383014f;
        String str = vVar.f383015g;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        aVar.f383015g = str;
        String str2 = vVar.f383016h;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        aVar.f383016h = str2;
        String str3 = vVar.f383017i;
        kotlin.jvm.internal.o.g(str3, "<set-?>");
        aVar.f383017i = str3;
        String str4 = vVar.f383018j;
        kotlin.jvm.internal.o.g(str4, "<set-?>");
        aVar.f383018j = str4;
        String str5 = vVar.f383019k;
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        aVar.f383019k = str5;
        String str6 = vVar.f383020l;
        kotlin.jvm.internal.o.g(str6, "<set-?>");
        aVar.f383020l = str6;
        String str7 = vVar.f383021m;
        kotlin.jvm.internal.o.g(str7, "<set-?>");
        aVar.f383021m = str7;
        aVar.f383022n = vVar.f383022n;
        String str8 = vVar.f383023o;
        kotlin.jvm.internal.o.g(str8, "<set-?>");
        aVar.f383023o = str8;
        String str9 = vVar.f383024p;
        kotlin.jvm.internal.o.g(str9, "<set-?>");
        aVar.f383024p = str9;
        String str10 = vVar.f383025q;
        kotlin.jvm.internal.o.g(str10, "<set-?>");
        aVar.f383025q = str10;
        String str11 = vVar.f383026r;
        kotlin.jvm.internal.o.g(str11, "<set-?>");
        aVar.f383026r = str11;
        String str12 = vVar.f383027s;
        kotlin.jvm.internal.o.g(str12, "<set-?>");
        aVar.f383027s = str12;
        aVar.f383028t = vVar.f383028t;
        aVar.f383029u = vVar.f383029u;
        aVar.f383030v = vVar.f383030v;
        aVar.f383031w = vVar.f383031w;
        aVar.f383033y = vVar.f383033y;
        aVar.f383032x = vVar.f383032x;
        aVar.f383170a = pageContext.f383170a;
        String str13 = pageContext.f383172c;
        kotlin.jvm.internal.o.g(str13, "<set-?>");
        aVar.f383172c = str13;
        aVar.f383034z = vVar.f383034z;
        ju1.d.f284299a.a(context, aVar);
    }
}
