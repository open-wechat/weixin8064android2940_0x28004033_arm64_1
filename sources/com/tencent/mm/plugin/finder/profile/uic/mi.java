package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import gf5.kb0;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.e54;
import wq4.g81;
import wq4.h54;
import wq4.l54;

/* loaded from: classes2.dex */
public final class mi implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ WxRecyclerAdapter f117136d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTingAudioUIC f117137e;

    public mi(WxRecyclerAdapter wxRecyclerAdapter, FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        this.f117136d = wxRecyclerAdapter;
        this.f117137e = finderProfileTingAudioUIC;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        nj2.c cVar = obj instanceof nj2.c ? (nj2.c) obj : null;
        if (cVar == null) {
            return;
        }
        int iX = i16 - this.f117136d.X();
        int i17 = iX < 0 ? 0 : iX;
        FinderProfileTingAudioUIC finderProfileTingAudioUIC = this.f117137e;
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = finderProfileTingAudioUIC.f116551o;
        if (finderProfileTingAudioListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        DataBuffer<T> dataList = finderProfileTingAudioListLoader.getDataList();
        ArrayList arrayList = new ArrayList();
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof nj2.c) {
                arrayList.add(next);
            }
        }
        l54 l54Var = cVar.f311859d;
        h54 h54Var = l54Var.B;
        int i18 = h54Var != null ? h54Var.f400554r : 0;
        if (i18 == 0) {
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) mVarC;
            Context context = finderProfileTingAudioUIC.getContext();
            kb0 kb0VarA = nj2.d.a(l54Var);
            vc0 vc0Var = vc0.TingScene_FinderProfileAudio;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(nj2.d.a(((nj2.c) it5.next()).f311859d));
            }
            e54 e54Var = cVar.f311860e;
            j0Var.hh(context, kb0VarA, vc0Var, arrayList2, e54Var != null ? nj2.a.a(e54Var) : null, i17, true);
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleClickTingAudio audio_status ");
        h54 h54Var2 = l54Var.B;
        kotlin.jvm.internal.o.d(h54Var2);
        sb6.append(h54Var2.f400554r);
        sb6.append(" can not play");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingProfileFragmentUIC", sb6.toString(), null);
        if (i18 == 2) {
            Fragment fragment = finderProfileTingAudioUIC.getFragment();
            FinderProfileTingAudioFragment finderProfileTingAudioFragment = fragment instanceof FinderProfileTingAudioFragment ? (FinderProfileTingAudioFragment) fragment : null;
            g32.n6 n6Var = finderProfileTingAudioFragment != null ? finderProfileTingAudioFragment.f116546t : null;
            if (n6Var == null || !n6Var.O() || !finderProfileTingAudioUIC.isSelf() || !finderProfileTingAudioUIC.isSelfFlag()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderTingProfileFragmentUIC", "handleClickTingAudio can not post isSelf " + finderProfileTingAudioUIC.isSelf() + ", isSelfFlag " + finderProfileTingAudioUIC.isSelfFlag(), null);
                return;
            }
            g81 g81VarS = n6Var.S();
            if (g81VarS != null) {
                h54 h54Var3 = l54Var.B;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(h54Var3 != null ? h54Var3.f400543d : null)) {
                    h54 h54Var4 = l54Var.B;
                    finderProfileTingAudioUIC.C3(g81VarS, h54Var4 != null ? h54Var4.f400543d : null);
                    return;
                }
            }
            StringBuilder sb7 = new StringBuilder("handleClickTingAudio liteApp null(");
            sb7.append(g81VarS);
            sb7.append(" !=  null) or tid null (");
            h54 h54Var5 = l54Var.B;
            sb7.append(h54Var5 != null ? h54Var5.f400543d : null);
            sb7.append(')');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingProfileFragmentUIC", sb7.toString(), null);
        }
    }
}
