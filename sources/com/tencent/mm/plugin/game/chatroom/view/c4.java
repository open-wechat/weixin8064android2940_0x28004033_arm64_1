package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Panel;

/* loaded from: classes9.dex */
public final class c4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public Panel f130653d;

    /* renamed from: e */
    public final ImageView f130654e;

    /* renamed from: f */
    public final TextView f130655f;

    /* renamed from: g */
    public final /* synthetic */ PanelGridView f130656g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(PanelGridView panelGridView, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f130656g = panelGridView;
        View viewFindViewById = this.itemView.findViewById(R.id.kop);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f130654e = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.kou);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f130655f = (TextView) viewFindViewById2;
        itemView.setOnClickListener(new b4(this, itemView, panelGridView));
    }
}
