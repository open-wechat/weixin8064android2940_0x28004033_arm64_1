package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;

/* loaded from: classes9.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ dk f123814d;

    /* renamed from: e */
    public final /* synthetic */ MMTPEffectVideoLayout f123815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(dk dkVar, MMTPEffectVideoLayout mMTPEffectVideoLayout) {
        super(3);
        this.f123814d = dkVar;
        this.f123815e = mMTPEffectVideoLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        dk dkVar = this.f123814d;
        com.tencent.mm.sdk.platformtools.m2.j(dkVar.f124055q, "onFirstFrameAvailable", null);
        e64.t tVar = dkVar.f124966g;
        if (tVar.f219339e == 1 && !tVar.f219340f) {
            StringBuilder sb6 = new StringBuilder("[onPlayStarted] isViewOpen=");
            sb6.append(dkVar.f124060v);
            sb6.append(" width=");
            sb6.append(iIntValue);
            sb6.append(" height=");
            sb6.append(iIntValue2);
            sb6.append(" isPlaying=");
            y64.b player = this.f123815e.getPlayer();
            sb6.append(player != null ? Boolean.valueOf(((y64.v) player).s()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(dkVar.f124055q, sb6.toString(), null);
            if (!dkVar.f124060v) {
                dkVar.q();
            }
        }
        dkVar.f124057s.setVisibility(8);
        return oh5.f0.f319900a;
    }
}
