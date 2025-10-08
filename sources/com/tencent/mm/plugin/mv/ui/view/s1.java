package com.tencent.mm.plugin.mv.ui.view;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvCommentView f143127d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f143128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(MusicMvCommentView musicMvCommentView, ArrayList arrayList) {
        super(0);
        this.f143127d = musicMvCommentView;
        this.f143128e = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        this.f143127d.setMaxHeight(this.f143128e.size());
        return oh5.f0.f319900a;
    }
}
