package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentFooter f143057d;

    public i1(MusicMvCommentFooter musicMvCommentFooter) {
        this.f143057d = musicMvCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvCommentFooter$initEmojiBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("commentModeIv clicked, curEditMode:");
        MusicMvCommentFooter musicMvCommentFooter = this.f143057d;
        sb6.append(musicMvCommentFooter.f142838g);
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", sb6.toString(), null);
        int i16 = 202;
        if (musicMvCommentFooter.f142838g == 202) {
            com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "onlyShowVKB", null);
            i16 = 201;
            musicMvCommentFooter.f142839h = 201;
            Context context = musicMvCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).showVKB();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "onlyShowSmilePanel", null);
            musicMvCommentFooter.f142839h = 202;
            Context context2 = musicMvCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context2).hideVKB();
        }
        musicMvCommentFooter.f142838g = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentFooter$initEmojiBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
