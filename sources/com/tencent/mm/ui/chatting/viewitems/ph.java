package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class ph extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f192072b;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192075e;

    /* renamed from: c, reason: collision with root package name */
    public final th f192073c = new th();

    /* renamed from: d, reason: collision with root package name */
    public final List f192074d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final wh f192076f = new wh();

    /* renamed from: g, reason: collision with root package name */
    public final sh f192077g = new sh();

    /* renamed from: h, reason: collision with root package name */
    public final vh f192078h = new vh();

    /* renamed from: i, reason: collision with root package name */
    public final xh f192079i = new xh();

    /* renamed from: j, reason: collision with root package name */
    public final rh f192080j = new rh();

    /* renamed from: k, reason: collision with root package name */
    public final uh f192081k = new uh();

    /* renamed from: l, reason: collision with root package name */
    public final qh f192082l = new qh();

    public g0 a(View view) {
        LinearLayout linearLayout = this.f192072b;
        nh nhVar = new nh();
        nhVar.f191884a = view;
        nhVar.f191885b = view.findViewById(R.id.ofy);
        nhVar.f191886c = view.findViewById(R.id.chj);
        nhVar.f191887d = (MMNeat7extView) view.findViewById(R.id.obc);
        nhVar.f191888e = (TextView) view.findViewById(R.id.ns9);
        nhVar.f191889f = view.findViewById(R.id.ckn);
        nhVar.f191890g = (ImageView) view.findViewById(R.id.cki);
        nhVar.f191891h = (ImageView) view.findViewById(R.id.kwm);
        nhVar.f191892i = (ImageView) view.findViewById(R.id.bov);
        nhVar.f191893j = view.findViewById(R.id.api);
        nhVar.f191895l = (ImageView) view.findViewById(R.id.kvi);
        nhVar.f191894k = (TextView) view.findViewById(R.id.kvn);
        linearLayout.addView(view, linearLayout.getChildCount());
        ((ArrayList) this.f192074d).add(nhVar);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192072b;
    }
}
