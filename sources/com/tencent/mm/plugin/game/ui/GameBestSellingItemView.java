package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.AutoResizeTextView;
import com.tencent.mm.plugin.game.widget.GameTagListView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class GameBestSellingItemView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public AutoResizeTextView f132239d;

    /* renamed from: e */
    public ImageView f132240e;

    /* renamed from: f */
    public TextView f132241f;

    /* renamed from: g */
    public GameTagListView f132242g;

    /* renamed from: h */
    public GameDownloadView f132243h;

    /* renamed from: i */
    public View f132244i;

    /* renamed from: m */
    public int f132245m;

    /* renamed from: n */
    public vv2.o0 f132246n;

    /* renamed from: o */
    public com.tencent.mm.plugin.game.model.c f132247o;

    public GameBestSellingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBestSellingItemView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vv2.o0 o0Var = this.f132246n;
        if (o0Var == null || x8.K0(o0Var.f386645d.f386435i)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBestSellingItemView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.game.report.l.f(getContext(), 10, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, this.f132247o.f131810e + 1, aw2.f.v(getContext(), this.f132246n.f386645d.f386435i, null, null), this.f132246n.f386645d.f386430d, GameIndexListView.getSourceScene(), wv2.a.e(this.f132247o.f131809d.f386898f));
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBestSellingItemView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132239d = (AutoResizeTextView) findViewById(R.id.gnz);
        this.f132240e = (ImageView) findViewById(R.id.glm);
        this.f132241f = (TextView) findViewById(R.id.gnr);
        this.f132242g = (GameTagListView) findViewById(R.id.nwu);
        this.f132243h = (GameDownloadView) findViewById(R.id.giw);
        this.f132244i = findViewById(R.id.nd6);
        this.f132245m = aw2.f.h(getContext()) - is4.a.b(getContext(), 190);
        setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        vv2.m1 m1Var;
        vv2.h hVar;
        if (cVar == null || (y0Var = cVar.f131809d) == null || (m1Var = y0Var.f386907r) == null || x8.L0(m1Var.f386605d)) {
            setVisibility(8);
            return;
        }
        this.f132247o = cVar;
        vv2.o0 o0Var = (vv2.o0) cVar.f131809d.f386907r.f386605d.get(cVar.f131810e);
        int i16 = cVar.f131810e + 1;
        if (o0Var == null || (hVar = o0Var.f386645d) == null) {
            setVisibility(8);
        } else {
            this.f132246n = o0Var;
            com.tencent.mm.plugin.game.model.b bVarA = com.tencent.mm.plugin.game.model.t1.a(hVar);
            bVarA.f131779h2 = 10;
            bVarA.f131780i2 = TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED;
            bVarA.f131781j2 = this.f132247o.f131810e + 1;
            this.f132243h.setDownloadInfo(new com.tencent.mm.plugin.game.model.c0(bVarA));
            setVisibility(0);
            this.f132239d.setText("" + i16);
            if (i16 == 1) {
                this.f132239d.setTextColor(aw2.f.z("#EED157"));
            } else if (i16 == 2) {
                this.f132239d.setTextColor(aw2.f.z("#BDC5CB"));
            } else if (i16 == 3) {
                this.f132239d.setTextColor(aw2.f.z("#D4B897"));
            } else {
                this.f132239d.setTextColor(aw2.f.z("#B2B2B2"));
            }
            aw2.y.a().b(this.f132240e, o0Var.f386645d.f386430d, is4.a.g(getContext()));
            this.f132241f.setText(o0Var.f386645d.f386432f);
            this.f132242g.a(o0Var.f386645d.C, this.f132245m);
            if (x8.L0(o0Var.f386646e) && o0Var.f386647f == null && o0Var.f386648g == null) {
                View view = this.f132244i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameBestSellingItemView", "setData", "(Lcom/tencent/mm/plugin/game/protobuf/Game;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameBestSellingItemView", "setData", "(Lcom/tencent/mm/plugin/game/protobuf/Game;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = this.f132244i;
                if (view2 instanceof ViewStub) {
                    this.f132244i = ((ViewStub) view2).inflate();
                }
                ((GameFeedSocialInfoView) this.f132244i.findViewById(R.id.gow)).setData(o0Var);
            }
        }
        if (cVar.f131811f) {
            return;
        }
        wv2.a.b(getContext(), 10, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, cVar.f131810e + 1, 1, o0Var.f386645d.f386430d, GameIndexListView.getSourceScene(), wv2.a.e(cVar.f131809d.f386898f));
        cVar.f131811f = true;
    }
}
