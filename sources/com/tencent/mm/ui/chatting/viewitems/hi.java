package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class hi implements xp4.k0 {

    /* renamed from: a */
    public final /* synthetic */ int f191410a;

    /* renamed from: b */
    public final /* synthetic */ ph f191411b;

    /* renamed from: c */
    public final /* synthetic */ yh f191412c;

    public hi(yh yhVar, int i16, ph phVar) {
        this.f191412c = yhVar;
        this.f191410a = i16;
        this.f191411b = phVar;
    }

    @Override // xp4.p3
    public void onFinish() {
        int i16 = this.f191410a;
        ph phVar = this.f191411b;
        if (i16 > 1) {
            phVar.f192073c.f192715g.setTextColor(this.f191412c.f193126s.g().getResources().getColor(R.color.ab0));
            phVar.f192073c.f192715g.setBackgroundResource(R.drawable.gv);
        }
        phVar.f192073c.f192719k.setVisibility(0);
    }

    @Override // xp4.p3
    public void onStart() {
    }
}
