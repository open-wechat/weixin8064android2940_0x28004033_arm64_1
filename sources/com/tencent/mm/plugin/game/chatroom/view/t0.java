package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class t0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f130892d;

    public t0(View view) {
        super(view);
        this.f130892d = view.getContext();
    }

    public abstract void h(fu2.a aVar, Lbs lbs, int i16, long j16, long j17, List list);
}
