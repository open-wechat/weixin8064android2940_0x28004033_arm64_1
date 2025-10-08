package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.ting.AudioFragmentStub;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioFragment;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import java.util.ArrayList;
import java.util.List;
import wq4.ts0;

/* loaded from: classes13.dex */
public final class x2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145472d;

    /* renamed from: e */
    public final /* synthetic */ AudioFragmentStub f145473e;

    /* renamed from: f */
    public final /* synthetic */ String f145474f;

    public x2(ContactWidgetTabBizInfo contactWidgetTabBizInfo, AudioFragmentStub audioFragmentStub, String str) {
        this.f145472d = contactWidgetTabBizInfo;
        this.f145473e = audioFragmentStub;
        this.f145474f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.tencent.mm.plugin.profile.ui.tab.ting.BaseAudioFragment, com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment] */
    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        BizProfileTabAudioFragment bizProfileTabAudioFragment;
        hg3.i iVar = (hg3.i) obj;
        if (iVar.f261483h) {
            ts0 ts0Var = iVar.f261482g;
            if (ts0Var != null && ts0Var.getInteger(1) > 0 && ts0Var.getList(0).size() > 0) {
                ?? bizProfileTabAudioWithAlbumFragment = new BizProfileTabAudioWithAlbumFragment();
                String str = this.f145474f;
                ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145472d;
                bizProfileTabAudioWithAlbumFragment.f145336d = str;
                com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
                bizProfileTabAudioWithAlbumFragment.f145337e = d3Var != null ? d3Var.h1() : null;
                bizProfileTabAudioWithAlbumFragment.f145339g = iVar;
                bizProfileTabAudioFragment = bizProfileTabAudioWithAlbumFragment;
            } else {
                BizProfileTabAudioFragment bizProfileTabAudioFragment2 = new BizProfileTabAudioFragment();
                String str2 = this.f145474f;
                ContactWidgetTabBizInfo contactWidgetTabBizInfo2 = this.f145472d;
                bizProfileTabAudioFragment2.f145336d = str2;
                com.tencent.mm.storage.d3 d3Var2 = contactWidgetTabBizInfo2.f145148m;
                bizProfileTabAudioFragment2.f145337e = d3Var2 != null ? d3Var2.h1() : null;
                bizProfileTabAudioFragment2.f145339g = iVar;
                List list = iVar.f261476a;
                if (list != null) {
                    ((ArrayList) bizProfileTabAudioFragment2.f145341m).clear();
                    ((ArrayList) bizProfileTabAudioFragment2.f145341m).addAll(list);
                }
                BizProfileDataFetcher dataFetcher = contactWidgetTabBizInfo2.f();
                kotlin.jvm.internal.o.g(dataFetcher, "dataFetcher");
                bizProfileTabAudioFragment2.f145338f = dataFetcher;
                dataFetcher.f145198p.observe(bizProfileTabAudioFragment2, new mg3.i(bizProfileTabAudioFragment2));
                bizProfileTabAudioFragment = bizProfileTabAudioFragment2;
            }
            Integer numValueOf = Integer.valueOf(((ArrayList) this.f145472d.f145161x).indexOf(this.f145473e));
            ContactWidgetTabBizInfo contactWidgetTabBizInfo3 = this.f145472d;
            int iIntValue = numValueOf.intValue();
            if (!(iIntValue >= 0 && iIntValue < ((ArrayList) contactWidgetTabBizInfo3.f145161x).size())) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                ContactWidgetTabBizInfo contactWidgetTabBizInfo4 = this.f145472d;
                ((ArrayList) contactWidgetTabBizInfo4.f145161x).set(numValueOf.intValue(), bizProfileTabAudioFragment);
                w2 w2Var = contactWidgetTabBizInfo4.A;
                if (w2Var != null) {
                    w2Var.notifyDataSetChanged();
                } else {
                    kotlin.jvm.internal.o.o("pagerAdapter");
                    throw null;
                }
            }
        }
    }
}
