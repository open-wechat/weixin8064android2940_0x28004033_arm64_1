package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.sr;

/* loaded from: classes13.dex */
public class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f89610a;

    /* renamed from: b, reason: collision with root package name */
    public final View f89611b;

    /* renamed from: c, reason: collision with root package name */
    public View f89612c;

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f89613d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f89614e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f89615f;

    /* renamed from: g, reason: collision with root package name */
    public CdnImageView f89616g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView[] f89617h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f89618i;

    public e2(MMActivity mMActivity, View view, int i16, nm1.f fVar) {
        this(mMActivity, view, i16, fVar, null);
    }

    public void a(int i16) {
        View view = this.f89611b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void b() {
        int i16 = this.f89610a;
        if (i16 != 2) {
            if (i16 == 3) {
                this.f89614e.setText(R.string.f46791aw3);
                View viewFindViewById = this.f89611b.findViewById(R.id.b_i);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "updateTicket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "updateTicket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                String str = (String) gm1.t0.ga().a("key_card_entrance_tips");
                if (x8.K0(str)) {
                    this.f89615f.setVisibility(8);
                    return;
                } else {
                    this.f89615f.setText(str);
                    this.f89615f.setVisibility(0);
                    return;
                }
            }
            return;
        }
        om1.j jVar = (om1.j) gm1.t0.ga().a("key_share_card_layout_data");
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CardHomePageItemController", "updateShareCardView data is null", null);
            return;
        }
        if (x8.K0(jVar.f320882i)) {
            this.f89615f.setVisibility(8);
        } else {
            this.f89615f.setVisibility(0);
            this.f89615f.setText(jVar.f320882i);
        }
        boolean zL0 = x8.L0(jVar.f320881h);
        ImageView[] imageViewArr = this.f89617h;
        if (zL0) {
            for (int i17 = 0; i17 < 3; i17++) {
                imageViewArr[i17].setVisibility(8);
            }
        } else {
            for (int i18 = 0; i18 < 3; i18++) {
                if (i18 < jVar.f320881h.size()) {
                    imageViewArr[i18].setVisibility(0);
                    um1.g0.b(imageViewArr[i18], (String) jVar.f320881h.get(i18), this.f89613d.getResources().getDimensionPixelSize(R.dimen.f36680hi), R.drawable.cbt, false);
                } else {
                    imageViewArr[i18].setVisibility(8);
                }
            }
        }
        if (x8.L0(jVar.f320881h) || jVar.f320881h.size() != 1 || !jVar.f320879f || jVar.f320880g) {
            this.f89618i.setVisibility(8);
        } else {
            this.f89618i.setVisibility(0);
        }
    }

    public e2(MMActivity mMActivity, View view, int i16, nm1.f fVar, sr srVar) {
        this.f89617h = new ImageView[]{(ImageView) view.findViewById(R.id.b_j), (ImageView) view.findViewById(R.id.b_k), (ImageView) view.findViewById(R.id.b_l)};
        this.f89613d = mMActivity;
        this.f89611b = view;
        this.f89610a = i16;
        this.f89612c = view.findViewById(R.id.b_m);
        this.f89614e = (TextView) view.findViewById(R.id.b_o);
        this.f89615f = (TextView) view.findViewById(R.id.b_n);
        this.f89616g = (CdnImageView) view.findViewById(R.id.b_p);
        this.f89618i = (ImageView) view.findViewById(R.id.bbo);
        if (i16 == 1) {
            this.f89614e.setText(mMActivity.getString(R.string.f46779au1, 0));
            this.f89616g.setImageResource(R.raw.card_home_member_card_icon);
            return;
        }
        if (i16 == 2) {
            this.f89614e.setText(R.string.avd);
            this.f89616g.setImageResource(R.raw.card_home_friend_ticket_icon);
            return;
        }
        if (i16 == 3) {
            this.f89614e.setText(R.string.f46791aw3);
            this.f89616g.setImageResource(R.raw.card_home_my_ticket_icon);
            return;
        }
        if (i16 == 4) {
            if (srVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CardHomePageItemController", "cell element is null", null);
                a(8);
            }
            View viewFindViewById = view.findViewById(R.id.b_i);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/CardHomePageItemController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f89614e.setText(srVar.f410115e);
            this.f89616g.setUseSdcardCache(true);
            this.f89616g.setUrl(srVar.f410116f);
            if (x8.K0(srVar.f410117g)) {
                this.f89615f.setVisibility(8);
            } else {
                this.f89615f.setText(srVar.f410117g);
                this.f89615f.setVisibility(0);
            }
        }
    }
}
