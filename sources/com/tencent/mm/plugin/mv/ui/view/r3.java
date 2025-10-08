package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f143121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f143122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMvTabFragment f143123f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CheckBox f143124g;

    public r3(q3 q3Var, int i16, MusicMvTabFragment musicMvTabFragment, CheckBox checkBox) {
        this.f143121d = q3Var;
        this.f143122e = i16;
        this.f143123f = musicMvTabFragment;
        this.f143124g = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment$MusicFeedsConverter$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q3 q3Var = this.f143121d;
        boolean z16 = true;
        q3Var.f143109d.f143135c = !r1.f143135c;
        xa3.g0 g0Var = xa3.g0.f421913a;
        int i16 = this.f143122e;
        xa3.g0.f421916d = i16;
        MusicMvTabFragment musicMvTabFragment = this.f143123f;
        xa3.g0.f421915c = musicMvTabFragment.getFeedFrom();
        o3 listener = musicMvTabFragment.getListener();
        Boolean boolValueOf = null;
        if (listener != null) {
            t3 data = q3Var.f143109d;
            boolean z17 = data.f143135c;
            int type = musicMvTabFragment.getType();
            kotlin.jvm.internal.o.g(data, "data");
            int i17 = MusicMVCardChooseView.f142803u1;
            MusicMVCardChooseView musicMVCardChooseView = ((g0) listener).f143027a;
            if (musicMVCardChooseView.h()) {
                b0 b0Var = musicMVCardChooseView.G;
                if (b0Var != null) {
                    MusicMvMakerUI musicMvMakerUI = (MusicMvMakerUI) b0Var;
                    String strT = ah0.v.t(data.f143133a);
                    FinderObject finderObject = data.f143134b;
                    int videoDuration = (finderObject == null || (objectDesc2 = finderObject.getObjectDesc()) == null || (media2 = objectDesc2.getMedia()) == null || (finderMedia2 = (FinderMedia) ph5.n0.Y(media2, 0)) == null) ? 0 : finderMedia2.getVideoDuration() * 1000;
                    androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(musicMvMakerUI).a(v4.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    v4 v4Var = (v4) c1VarA;
                    v4Var.f142684s = true;
                    MusicMvFlexLiveList musicMvFlexLiveList = v4Var.f142676h;
                    if (z17) {
                        if (musicMvMakerUI.N6(videoDuration, 3, true)) {
                            xa3.q qVar = new xa3.q();
                            qVar.f421952g = 2;
                            xa3.q.f421947p.a(data, qVar);
                            g0Var.b(musicMvFlexLiveList.f143239o.size(), qVar);
                            int i18 = videoDuration;
                            ya3.c cVar = new ya3.c(strT, 2, System.currentTimeMillis(), type);
                            ya3.b bVar = new ya3.b(null, null, 3, null);
                            cVar.f433460i = bVar;
                            bVar.f433454b = finderObject;
                            if (finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.Y(media, 0)) == null) {
                                str = null;
                            } else {
                                str = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
                            }
                            bVar.f433453a = str;
                            cVar.f433461m = i18;
                            MvvmList.p(musicMvFlexLiveList, cVar, false, 2, null);
                            musicMvFlexLiveList.C();
                        }
                        z16 = false;
                    } else {
                        musicMvFlexLiveList.r(strT);
                        musicMvFlexLiveList.C();
                        musicMvMakerUI.f142064s -= 3;
                    }
                    z16 = true;
                } else {
                    z16 = false;
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMVCardChooseView", "onItemChecked, but not on flex mode", null);
            }
            boolValueOf = Boolean.valueOf(z16);
        }
        if (boolValueOf != null && !boolValueOf.booleanValue()) {
            q3Var.f143109d.f143135c = false;
        }
        this.f143124g.setChecked(q3Var.f143109d.f143135c);
        musicMvTabFragment.getAdapter().notifyItemChanged(i16);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment$MusicFeedsConverter$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
