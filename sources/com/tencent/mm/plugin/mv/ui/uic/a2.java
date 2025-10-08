package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a2 implements im2.u0 {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142207d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f142208e;

    public a2(MusicMvMainUIC musicMvMainUIC, AppCompatActivity appCompatActivity) {
        this.f142207d = musicMvMainUIC;
        this.f142208e = appCompatActivity;
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        db3.e eVar;
        xa3.u uVar;
        Long l16;
        MusicMvMainUIC musicMvMainUIC = this.f142207d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPostEnd " + j16 + ' ' + z16, null);
        ArrayList arrayList = musicMvMainUIC.f142162g;
        ArrayList arrayList2 = arrayList.size() > 0 ? arrayList : null;
        if (arrayList2 == null || (eVar = (db3.e) arrayList2.get(0)) == null || (uVar = eVar.f209781d) == null || (l16 = uVar.f421964a) == null || l16.longValue() != j16 || z16) {
            return;
        }
        uVar.f421979p = 3;
        ah0.v.V(new w1(musicMvMainUIC));
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
        MusicMvMainUIC musicMvMainUIC = this.f142207d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPostFakeOk " + j16, null);
        ah0.v.V(new x1(musicMvMainUIC));
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f142207d.f142159d, "onPostNotify " + j16 + ' ' + z16, null);
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        oh5.f0 f0Var;
        db3.e eVar;
        xa3.u uVar;
        MusicMvMainUIC musicMvMainUIC = this.f142207d;
        ArrayList arrayList = musicMvMainUIC.f142162g;
        if (!(arrayList.size() > 0)) {
            arrayList = null;
        }
        if (arrayList == null || (eVar = (db3.e) arrayList.get(0)) == null || (uVar = eVar.f209781d) == null) {
            f0Var = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPostOk " + j16 + ' ' + j17, null);
            Long l16 = uVar.f421964a;
            if (l16 != null && l16.longValue() == j16) {
                uVar.f421979p = 4;
                FinderItem finderItemH = cl2.k.f24702a.h(j17);
                if (finderItemH != null) {
                    uVar.f421983t = finderItemH.getFeedObject();
                    musicMvMainUIC.I3(finderItemH.getId(), finderItemH.getObjectNonceId(), uVar);
                }
                ah0.v.V(new y1(musicMvMainUIC, this.f142208e));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "first item difference local id " + uVar.f421964a + ' ' + j16, null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPostOk not found mv " + j16 + ' ' + j17, null);
        }
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
        db3.e eVar;
        xa3.u uVar;
        Long l16;
        MusicMvMainUIC musicMvMainUIC = this.f142207d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPostStart " + j16, null);
        ArrayList arrayList = musicMvMainUIC.f142162g;
        ArrayList arrayList2 = arrayList.size() > 0 ? arrayList : null;
        if (arrayList2 == null || (eVar = (db3.e) arrayList2.get(0)) == null || (uVar = eVar.f209781d) == null || (l16 = uVar.f421964a) == null || l16.longValue() != j16) {
            return;
        }
        uVar.f421979p = 2;
        ah0.v.V(new z1(musicMvMainUIC));
    }
}
