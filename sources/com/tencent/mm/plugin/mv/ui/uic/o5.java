package com.tencent.mm.plugin.mv.ui.uic;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.mv.ui.view.MusicMvSliderSeekBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f142528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa3.q f142529e;

    public o5(z5 z5Var, xa3.q qVar) {
        this.f142528d = z5Var;
        this.f142529e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5 z5Var = this.f142528d;
        int paddingStart = z5Var.D3().getPaddingStart();
        int width = z5Var.D3().getWidth() - (paddingStart * 2);
        z5Var.f142768v = (width * 1.0f) / z5Var.f142767u;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((oh5.n) z5Var.f142760n).getValue();
        int i16 = -((int) (z5Var.f142765s * z5Var.f142768v));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$setVideoData$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$setVideoData$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        xa3.o oVar = this.f142529e.f421956n;
        boolean z16 = oVar instanceof xa3.p;
        if (z16) {
            xa3.p pVar = z16 ? (xa3.p) oVar : null;
            if (pVar != null) {
                bv4.m mVarC = bv4.n0.c(jb0.v.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                cc4.a aVarDa = ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).da(jb0.v.Qg((jb0.v) mVarC, pVar.f421939b, false, 2, null));
                long j16 = z5Var.f142766t;
                aVarDa.f22831e = j16;
                aVarDa.f22827a = 80;
                aVarDa.f22828b = 120;
                aVarDa.f22832f = (z5Var.f142768v * j16) / (((z5Var.C * 1.0f) / 120) * 80);
                aVarDa.f();
                x4 x4VarC3 = z5Var.C3();
                ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
                x4VarC3.f142712e = new cc4.b();
                x4 x4VarC32 = z5Var.C3();
                List listC = ph5.b0.c(aVarDa);
                x4VarC32.getClass();
                ArrayList arrayList2 = x4VarC32.f142711d;
                arrayList2.clear();
                arrayList2.addAll(listC);
                x4VarC32.notifyDataSetChanged();
            }
        } else {
            boolean z17 = oVar instanceof xa3.l;
            if (z17) {
                xa3.l lVar = z17 ? (xa3.l) oVar : null;
                if (lVar != null) {
                    kotlinx.coroutines.l.d(z5Var.E, null, null, new u5(z5Var, lVar, null), 3, null);
                }
            }
        }
        MusicMvSliderSeekBar musicMvSliderSeekBarF3 = z5Var.F3();
        musicMvSliderSeekBarF3.getClass();
        musicMvSliderSeekBarF3.post(new com.tencent.mm.plugin.mv.ui.view.b4(musicMvSliderSeekBarF3, width, paddingStart, width));
        z5Var.F3().f(true, paddingStart);
        z5Var.F3().f(true, paddingStart + width);
    }
}
