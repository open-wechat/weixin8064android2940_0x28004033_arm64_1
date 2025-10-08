package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class tk implements aw0.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f188161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mk f188162b;

    public tk(mk mkVar, String str) {
        this.f188162b = mkVar;
        this.f188161a = str;
    }

    @Override // aw0.i0
    public void a(int i16, String str, String str2, String str3, int i17) {
        mk mkVar = this.f188162b;
        if (i16 == -50002) {
            co.a.makeText(mkVar.f186947d.g(), mkVar.f186947d.g().getString(R.string.k76), 0).show();
        } else if (i16 < 0) {
            co.a.makeText(mkVar.f186947d.g(), mkVar.f186947d.g().getString(R.string.f49182k75), 0).show();
        } else {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                aw0.b3.p(str2, null, i17, this.f188161a, str3, 0, "", 43, null, "", g73.a.f236579c, null, null, true);
            }
            aw0.b3.o(str, str2, i17, this.f188161a, str3, 0, "", 43, null, "", null, null, null);
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            aw0.b3.N(str);
        }
        mkVar.f186947d.b();
    }
}
