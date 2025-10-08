package com.tencent.mm.plugin.mv.ui.view;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class s3 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvTabFragment f143129e;

    public s3(MusicMvTabFragment musicMvTabFragment) {
        this.f143129e = musicMvTabFragment;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c4s;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0292  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r28, c75.c r29, int r30, int r31, boolean r32, java.util.List r33) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.view.s3.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        MusicMvTabFragment musicMvTabFragment = this.f143129e;
        int screenWidth = (musicMvTabFragment.getScreenWidth() - is4.a.b(musicMvTabFragment.getContext(), 4)) / 3;
        RelativeLayout relativeLayout = (RelativeLayout) holder.n(R.id.m7j);
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = screenWidth;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.height = screenWidth;
    }
}
