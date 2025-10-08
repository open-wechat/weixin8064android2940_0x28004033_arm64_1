package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class oh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderRingtoneTimelineUI f104598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(FinderRingtoneTimelineUI finderRingtoneTimelineUI) {
        super(0);
        this.f104598d = finderRingtoneTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104598d.getIntent().getIntExtra("key_comment_scene", 25));
    }
}
