package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Paint;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.music.ui.LyricView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import wq4.i72;

/* loaded from: classes9.dex */
public final class k6 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public LyricView f142437d;

    /* renamed from: e, reason: collision with root package name */
    public i72 f142438e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.music.player.base.k f142439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142439f = new j6(this);
    }

    public final void B3() {
        LyricView lyricView;
        this.f142437d = (LyricView) getActivity().findViewById(R.id.j7q);
        int iB = is4.a.b(getActivity(), 22);
        int iA = is4.a.a(getActivity(), 4.0f);
        int iA2 = is4.a.a(getActivity(), 4.0f);
        LyricView lyricView2 = this.f142437d;
        if (lyricView2 != null) {
            Paint.Align align = Paint.Align.LEFT;
            lyricView2.f141869n = true;
            lyricView2.f141868m = align;
            lyricView2.f141866h.setTextAlign(align);
            lyricView2.f141866h.setFakeBoldText(false);
            lyricView2.f141867i.setTextAlign(align);
            lyricView2.f141866h.setFakeBoldText(false);
            lyricView2.f141870o = iA;
            lyricView2.f141871p = iB;
            lyricView2.f141872q = iA2;
            int i16 = iA + iB + iA2;
            lyricView2.f141876u = i16;
            lyricView2.f141877v = i16;
            float f16 = iB;
            lyricView2.f141866h.setTextSize(f16);
            lyricView2.f141867i.setTextSize(f16);
        }
        LyricView lyricView3 = this.f142437d;
        if (lyricView3 != null) {
            lyricView3.setMode(1);
        }
        LyricView lyricView4 = this.f142437d;
        ViewGroup.LayoutParams layoutParams = lyricView4 != null ? lyricView4.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (getActivity().getResources().getDisplayMetrics().heightPixels * 0.37f);
        i72 i72Var = this.f142438e;
        if (i72Var != null) {
            String string = i72Var.getString(6);
            i72 i72Var2 = (string == null || string.length() == 0) ^ true ? i72Var : null;
            if (i72Var2 != null) {
                da3.h1 h1VarF = da3.h1.f(i72Var2.getString(6), getActivity().getString(R.string.h4r), "", ((x50.o0) ((y50.r0) bv4.n0.c(y50.r0.class))).da(i72Var2.getString(4), i72Var2.getString(2)), i72Var2.getString(1), false, false);
                if (h1VarF.e() > 1) {
                    LyricView lyricView5 = this.f142437d;
                    if (lyricView5 != null) {
                        lyricView5.setLyricObj(h1VarF);
                    }
                    if (((x50.o0) ((y50.r0) bv4.n0.c(y50.r0.class))).da(i72Var2.getString(4), i72Var2.getString(2)) || (lyricView = this.f142437d) == null) {
                        return;
                    }
                    lyricView.setCurrentTime(1L);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        ca3.t.g().f(this.f142439f);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ca3.t tVarG = ca3.t.g();
        com.tencent.mm.plugin.music.player.base.k kVar = this.f142439f;
        ja3.b bVar = (ja3.b) tVarG.a();
        if (kVar == null) {
            bVar.getClass();
            return;
        }
        LinkedList linkedList = bVar.f278928j;
        if (linkedList.contains(kVar)) {
            return;
        }
        linkedList.add(kVar);
    }
}
