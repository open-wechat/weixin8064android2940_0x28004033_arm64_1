package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.tb;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class y extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f132892d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f132893e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f132894f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f132895g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f132896h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f132897i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z f132898m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, View view) {
        super(view);
        this.f132898m = zVar;
        this.f132892d = new HashMap();
        this.f132893e = true;
        this.f132894f = (ImageView) view.findViewById(R.id.bge);
        this.f132895g = (TextView) view.findViewById(R.id.bgf);
        TextView textView = (TextView) view.findViewById(R.id.osr);
        this.f132896h = textView;
        textView.setBackgroundResource(tb.a(zVar.f132907f.Y1));
        this.f132897i = (TextView) view.findViewById(R.id.osw);
    }
}
