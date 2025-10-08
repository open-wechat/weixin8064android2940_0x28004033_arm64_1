package com.tencent.mm.plugin.fav.ui;

import java.util.List;

/* loaded from: classes3.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f95913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f95914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(List list, p8 p8Var) {
        super(0);
        this.f95913d = list;
        this.f95914e = p8Var;
    }

    @Override // di5.a
    public Object invoke() {
        for (a02.a aVar : this.f95913d) {
            String field_name = aVar.field_name;
            kotlin.jvm.internal.o.f(field_name, "field_name");
            p8 p8Var = this.f95914e;
            if (!p8Var.v(field_name)) {
                p8Var.f95654e.add(aVar);
                String str = "[addTag] tag id = " + aVar.field_id + ", tag name = " + aVar.field_name;
                int i16 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
                p8Var.notifyItemInserted(p8Var.getItemCount() - 1);
            }
        }
        return oh5.f0.f319900a;
    }
}
