package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class ve implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f188247a;

    /* renamed from: b */
    public final /* synthetic */ String f188248b;

    /* renamed from: c */
    public final /* synthetic */ ye f188249c;

    public ve(com.tencent.mm.ui.widget.dialog.r3 r3Var, String str, ye yeVar) {
        this.f188247a = r3Var;
        this.f188248b = str;
        this.f188249c = yeVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f188247a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        Integer numValueOf = Integer.valueOf(fVar.f66520a);
        Integer numValueOf2 = Integer.valueOf(fVar.f66521b);
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        String str = this.f188248b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", "doubleBtnClick callback errType:%s, errCode:%s, reqTalkerName:%s rsp:%s", numValueOf, numValueOf2, str, fVar2);
        int i16 = fVar.f66520a;
        ye yeVar = this.f188249c;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = yeVar.f188379f;
            if (o3Var != null) {
                o3Var.z();
            }
            lx0.l lVar = (lx0.l) ((mx0.c0) bv4.n0.c(mx0.c0.class));
            lVar.getClass();
            lVar.fa().delete(new wx0.e(str, null), new String[0]);
        } else {
            String str2 = fVar.f66522c;
            if (!(str2 == null || str2.length() == 0)) {
                nx4.c cVar = yeVar.f186947d;
                tw4.e1.x(cVar != null ? cVar.g() : null, fVar.f66522c, "", yeVar.f186947d.g().getString(R.string.x1), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
