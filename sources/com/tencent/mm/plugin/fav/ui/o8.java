package com.tencent.mm.plugin.fav.ui;

import java.util.List;

/* loaded from: classes3.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f95634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a02.a f95635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(p8 p8Var, a02.a aVar) {
        super(0);
        this.f95634d = p8Var;
        this.f95635e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        p8 p8Var = this.f95634d;
        int size = p8Var.f95654e.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                break;
            }
            List list = p8Var.f95654e;
            a02.a aVar = (a02.a) list.get(i16);
            a02.a aVar2 = this.f95635e;
            if (aVar2.field_id == aVar.field_id) {
                list.set(i16, aVar2);
                p8Var.notifyDataSetChanged();
                String str = "[updateTag] tag id = " + aVar.field_id + ", tag name = " + aVar.field_name;
                int i17 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
                break;
            }
            i16++;
        }
        return oh5.f0.f319900a;
    }
}
