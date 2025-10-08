package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes7.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f96841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tw4.h4 f96842g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f96843h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(FinderItem finderItem, boolean z16, AppCompatActivity appCompatActivity, String str, tw4.h4 h4Var, di5.l lVar) {
        super(1);
        this.f96839d = finderItem;
        this.f96840e = appCompatActivity;
        this.f96841f = str;
        this.f96842g = h4Var;
        this.f96843h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pp2.i iVar = (pp2.i) obj;
        if (iVar != null) {
            AppCompatActivity appCompatActivity = this.f96840e;
            tw4.h4 h4Var = this.f96842g;
            di5.l lVar = this.f96843h;
            FinderItem finderItem = this.f96839d;
            int i16 = finderItem.isNativeDramaFeed() ? 42 : finderItem.isMemberFeed() ? 36 : 18;
            rn0.q qVar = new rn0.q();
            qVar.f(iVar);
            qVar.f347435i = i16;
            qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
            qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48243gj0);
            ux4.i iVar2 = new ux4.i();
            qn4.c cVar = new qn4.c();
            String strT = rn0.q.t(qVar, null, null);
            kotlin.jvm.internal.o.f(strT, "makeLocalContent(...)");
            cVar.fromXml(strT);
            iVar2.m(cVar);
            ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
            j7 j7Var = new j7(appCompatActivity, h4Var, finderItem, iVar, lVar);
            ds2.t tVar = new ds2.t();
            tVar.f215825a = j7Var;
            ((b45.b0) a0Var).aa(appCompatActivity, iVar2, this.f96841f, tVar);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "can not share!", null);
        }
        return oh5.f0.f319900a;
    }
}
