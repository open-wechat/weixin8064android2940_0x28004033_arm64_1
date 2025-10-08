package com.tencent.mm.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.story.ui.album.StoryAlbumUI;
import com.tencent.mm.plugin.textstatus.ui.StatusAlbumUI;
import com.tencent.mm.plugin.textstatus.ui.TextStatusHistoryUI;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class p extends androidx.fragment.app.e2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumUI f196331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AlbumUI albumUI, FragmentManager fragmentManager) {
        super(fragmentManager, 0);
        this.f196331d = albumUI;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f196331d.f184964g ? 1 : 2;
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        AlbumUI albumUI = this.f196331d;
        MMFragment mMFragment = null;
        if (i16 < 0) {
            int i17 = AlbumUI.f184961i;
            albumUI.getClass();
            return null;
        }
        HashMap map = albumUI.f184963f;
        if (map.containsKey(Integer.valueOf(i16))) {
            return (MMFragment) map.get(Integer.valueOf(i16));
        }
        Bundle bundle = new Bundle();
        if (albumUI.f184964g) {
            ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
            fy0.f fVar = v14.j0.f377860a;
            Fragment fragmentInstantiate = Fragment.instantiate(albumUI, StoryAlbumUI.class.getName(), bundle);
            kotlin.jvm.internal.o.e(fragmentInstantiate, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragment");
            mMFragment = (MMFragment) fragmentInstantiate;
        } else if (i16 != 0) {
            if (i16 == 1) {
                if (s44.r1.f()) {
                    ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
                    Fragment fragmentInstantiate2 = Fragment.instantiate(albumUI, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_history_v2_and, v55.y.RepairerConfig_TextStatus_NewTextStatusHistory_Int, 1) == 1 ? TextStatusHistoryUI.class.getName() : StatusAlbumUI.class.getName(), bundle);
                    kotlin.jvm.internal.o.e(fragmentInstantiate2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragment");
                    mMFragment = (MMFragment) fragmentInstantiate2;
                } else {
                    ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                    fy0.f fVar2 = v14.j0.f377860a;
                    Fragment fragmentInstantiate3 = Fragment.instantiate(albumUI, StoryAlbumUI.class.getName(), bundle);
                    kotlin.jvm.internal.o.e(fragmentInstantiate3, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragment");
                    mMFragment = (MMFragment) fragmentInstantiate3;
                }
            }
        } else {
            ((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("instantiateAlbumFragment", "com.tencent.mm.plugin.sns.PluginSns");
            MMFragment mMFragment2 = (MMFragment) Fragment.instantiate(albumUI, SnsAlbumUI.class.getName(), bundle);
            SnsMethodCalculate.markEndTimeMs("instantiateAlbumFragment", "com.tencent.mm.plugin.sns.PluginSns");
            mMFragment = mMFragment2;
        }
        if (mMFragment != null) {
            mMFragment.setParent(albumUI);
        }
        map.put(Integer.valueOf(i16), mMFragment);
        return mMFragment;
    }
}
