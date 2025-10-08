package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import wq4.br3;
import wq4.fq3;
import wq4.jj5;
import wq4.kq5;
import wq4.xi6;

/* loaded from: classes8.dex */
public class k1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f175529d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f175530e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f175531f;

    /* renamed from: g, reason: collision with root package name */
    public final kq5 f175532g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthAppDataUI f175533h;

    public k1(SDKOAuthAppDataUI sDKOAuthAppDataUI, Context context, LinkedList linkedList, jj5 jj5Var) {
        this.f175533h = sDKOAuthAppDataUI;
        LayoutInflater.from(context);
        this.f175529d = linkedList;
        this.f175530e = linkedList;
        this.f175531f = context;
        kq5 kq5Var = new kq5();
        this.f175532g = kq5Var;
        kq5Var.f403367e = sDKOAuthAppDataUI.f173613x;
        LinkedList linkedList2 = sDKOAuthAppDataUI.f173612w;
        kq5Var.f403366d = linkedList2;
        sDKOAuthAppDataUI.f173611v = new d1(context, sDKOAuthAppDataUI.f173614y.f416046e.f415260d, linkedList2);
        View viewInflate = View.inflate(context, R.layout.cih, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.mcw);
        textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView.getPaint().setStrokeWidth(0.8f);
        d1 d1Var = sDKOAuthAppDataUI.f173611v;
        d1Var.f174018a.s(viewInflate);
        d1Var.f174022e = viewInflate;
        sDKOAuthAppDataUI.f173611v.f174025h.observe((MMActivity) context, new i1(this, sDKOAuthAppDataUI));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f175530e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        l1 l1Var = (l1) h3Var;
        fq3 fq3Var = (fq3) this.f175530e.get(i16);
        l1Var.f175568e.setText(fq3Var.f399294e);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(fq3Var.f399295f);
        TextView textView = l1Var.f175570g;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setText(fq3Var.f399295f);
        }
        l1Var.f175567d.setOnClickListener(new j1(this, i16));
        for (int i17 = 0; i17 < ((fq3) this.f175530e.get(i16)).f399297h.size(); i17++) {
            int i18 = ((xi6) this.f175532g.f403366d.get(i16)).f414368e;
            br3 br3Var = (br3) ((fq3) this.f175530e.get(i16)).f399297h.get(i17);
            if (br3Var.f395874d == i18) {
                l1Var.f175569f.setText(br3Var.f395875e);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        SDKOAuthAppDataUI sDKOAuthAppDataUI = this.f175533h;
        return new l1(sDKOAuthAppDataUI, com.tencent.mm.ui.ad.b(sDKOAuthAppDataUI.getContext()).inflate(R.layout.cij, viewGroup, false));
    }
}
