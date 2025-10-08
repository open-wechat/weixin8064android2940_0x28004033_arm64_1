package com.tencent.mm.ui.chatting.component.biz;

import android.view.ViewGroup;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.conversation.v8;
import java.util.List;
import nt0.b2;
import rd5.t0;

/* loaded from: classes7.dex */
public class r extends v8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f187122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f187123b;

    public r(a aVar, String str, i0 i0Var) {
        this.f187122a = str;
        this.f187123b = i0Var;
    }

    @Override // com.tencent.mm.ui.conversation.v8, com.tencent.mm.ui.conversation.w8
    public void a(List list) {
        ImageView imageView;
        if (list == null) {
            return;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < list.size(); i17++) {
            p3 p3Var = (p3) list.get(i17);
            if (!p3Var.l1().equals(this.f187122a) && !b2.d(p3Var.l1())) {
                i16++;
                if (i16 == 1) {
                    imageView = (ImageView) this.f187123b.f187104f.findViewById(R.id.aja);
                } else if (i16 == 2) {
                    imageView = (ImageView) this.f187123b.f187104f.findViewById(R.id.ajb);
                } else if (i16 == 3) {
                    imageView = (ImageView) this.f187123b.f187104f.findViewById(R.id.ajc);
                } else if (i16 != 4) {
                    break;
                } else {
                    imageView = (ImageView) this.f187123b.f187104f.findViewById(R.id.ajd);
                }
                if (imageView != null && (imageView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) imageView.getParent()).setVisibility(0);
                    imageView.setBackground(null);
                    imageView.setClickable(false);
                    imageView.setLongClickable(false);
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, p3Var.l1());
                }
            }
        }
        ((t0) t0.f344539d).p(new q(this, list));
    }
}
