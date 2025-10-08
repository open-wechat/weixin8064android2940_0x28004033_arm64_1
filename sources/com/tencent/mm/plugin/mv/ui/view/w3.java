package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import wq4.dm2;

/* loaded from: classes10.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvTabSearchFragment f143162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(MusicMvTabSearchFragment musicMvTabSearchFragment) {
        super(1);
        this.f143162d = musicMvTabSearchFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w3 w3Var;
        dm2 dm2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar != null ? fVar.f66520a : 0;
        int i17 = fVar != null ? fVar.f66521b : 0;
        if (fVar != null) {
            dm2Var = (dm2) fVar.f66523d;
            w3Var = this;
        } else {
            w3Var = this;
            dm2Var = null;
        }
        MusicMvTabSearchFragment musicMvTabSearchFragment = w3Var.f143162d;
        musicMvTabSearchFragment.getClass();
        if (i16 == 0 && i17 == 0) {
            musicMvTabSearchFragment.f142920x = dm2Var != null ? dm2Var.getByteString(5) : null;
            if (dm2Var != null) {
                musicMvTabSearchFragment.f142919w = dm2Var.getInteger(2);
                musicMvTabSearchFragment.setHasMore(dm2Var.getInteger(3) != 0);
                Iterator it = dm2Var.getList(4).iterator();
                while (it.hasNext()) {
                    FinderObject finderObject = (FinderObject) it.next();
                    if (finderObject != null) {
                        bb3.h1.f14026a.a(finderObject);
                        long id6 = finderObject.getId();
                        String objectNonceId = finderObject.getObjectNonceId();
                        if (!musicMvTabSearchFragment.getFeedIdMap().contains(Long.valueOf(id6))) {
                            musicMvTabSearchFragment.getDataList().add(new q3(new t3(id6, objectNonceId, finderObject, false, 8, null)));
                        }
                    }
                }
                musicMvTabSearchFragment.getAdapter().notifyDataSetChanged();
                di5.a onSceneEndListener = musicMvTabSearchFragment.getOnSceneEndListener();
                if (onSceneEndListener != null) {
                    onSceneEndListener.invoke();
                }
                com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "onSceneEnd BGFinderFeed " + musicMvTabSearchFragment.getDataList().size(), null);
            }
        }
        musicMvTabSearchFragment.getRlLayout().N(0);
        p3 resultListener = musicMvTabSearchFragment.getResultListener();
        if (resultListener != null) {
            ((h0) resultListener).a(4, musicMvTabSearchFragment.getAdapter().getItemCount());
        }
        return oh5.f0.f319900a;
    }
}
