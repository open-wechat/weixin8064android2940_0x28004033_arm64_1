package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.mmdata.rpt.NewGroupRecommendStruct;
import java.util.List;

/* loaded from: classes.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sb f188046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f188047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f188048f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(sb sbVar, long j16, int i16) {
        super(0);
        this.f188046d = sbVar;
        this.f188047e = j16;
        this.f188048f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Long lH;
        com.tencent.mm.storage.e2 e2VarG0;
        List listJ0;
        sb sbVar = this.f188046d;
        String strV = sbVar.f186947d.v();
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        int size = (f2VarA == null || (e2VarG0 = f2VarA.G0(strV)) == null || (listJ0 = e2VarG0.J0()) == null) ? 0 : listJ0.size();
        NewGroupRecommendStruct newGroupRecommendStruct = new NewGroupRecommendStruct();
        newGroupRecommendStruct.f56774e = this.f188047e;
        String stringExtra = sbVar.f186947d.g().getIntent().getStringExtra("from_create_group_session_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        newGroupRecommendStruct.f56776g = newGroupRecommendStruct.b("create_group_sessionid", stringExtra, true);
        newGroupRecommendStruct.f56777h = newGroupRecommendStruct.b("chat_username", sbVar.f186947d.v(), true);
        newGroupRecommendStruct.f56778i = size;
        String stringExtra2 = sbVar.f186947d.g().getIntent().getStringExtra("from_create_group_select_num");
        newGroupRecommendStruct.f56775f = (stringExtra2 == null || (lH = wk5.h0.h(stringExtra2)) == null) ? 0L : lH.longValue();
        newGroupRecommendStruct.f56773d = this.f188048f;
        newGroupRecommendStruct.f56779j = 20250909L;
        newGroupRecommendStruct.k();
        return oh5.f0.f319900a;
    }
}
