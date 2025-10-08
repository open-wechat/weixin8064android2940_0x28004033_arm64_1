package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class ni implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f191896a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f191897b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f191898c;

    public ni(WeakReference weakReference, TextView textView, Context context) {
        this.f191896a = weakReference;
        this.f191897b = textView;
        this.f191898c = context;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws Resources.NotFoundException {
        ImageView imageView;
        WeakReference weakReference = this.f191896a;
        if (weakReference == null || (imageView = (ImageView) weakReference.get()) == null) {
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        String str2 = (String) imageView.getTag();
        Context context = this.f191898c;
        TextView textView = this.f191897b;
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !(imageView.getTag() instanceof String) || !nt0.b2.E(str) || !com.tencent.mm.sdk.platformtools.x8.D0(str2, str)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = context.getResources().getString(R.string.aj6);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
        if (q0VarQ0 == null || com.tencent.mm.sdk.platformtools.x8.K0(q0VarQ0.d())) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
        } else {
            bk1.j.a(imageView, d3VarN, q0VarQ0.d(), true);
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(str);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize2));
    }
}
