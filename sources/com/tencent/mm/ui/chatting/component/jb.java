package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class jb extends androidx.recyclerview.widget.h3 {

    /* renamed from: g */
    public static final wu0.g f187602g;

    /* renamed from: d */
    public final View f187603d;

    /* renamed from: e */
    public final ImageView f187604e;

    /* renamed from: f */
    public final TextView f187605f;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417299t = true;
        fVar.f417281b = true;
        fVar.f417280a = true;
        f187602g = fVar.a();
    }

    public jb(View view) {
        super(view);
        this.f187603d = view;
        this.f187604e = (ImageView) view.findViewById(R.id.oev);
        this.f187605f = (TextView) view.findViewById(R.id.oex);
    }
}
