package com.tencent.mm.plugin.finder.convert;

import java.util.Map;

/* loaded from: classes2.dex */
public final class di implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ ji f97635a;

    /* renamed from: b */
    public final /* synthetic */ tq1.a f97636b;

    public di(ji jiVar, tq1.a aVar) {
        this.f97635a = jiVar;
        this.f97636b = aVar;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        Map mapB = this.f97636b.b(str);
        ji jiVar = this.f97635a;
        jiVar.f98115y = mapB;
        Map map2 = jiVar.f98115y;
        if (map2 != null) {
            Object obj = map2.get("finder_tab_context_id");
            if (obj == null) {
                obj = "";
            }
            map2.put("from_tab_contextid", obj);
        }
    }
}
