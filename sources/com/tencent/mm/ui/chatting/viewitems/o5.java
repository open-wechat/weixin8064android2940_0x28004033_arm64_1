package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;

/* loaded from: classes7.dex */
public class o5 extends g0 {

    /* renamed from: i */
    public static final int f191963i = ((int) is4.a.g(com.tencent.mm.app.z.f51270a.getApplication())) * 64;

    /* renamed from: b */
    public MMImageView f191964b;

    /* renamed from: c */
    public TextView f191965c;

    /* renamed from: d */
    public TextView f191966d;

    /* renamed from: e */
    public TextView f191967e;

    /* renamed from: f */
    public View f191968f;

    /* renamed from: g */
    public boolean f191969g;

    /* renamed from: h */
    public int f191970h = 0;

    public o5 a(View view, boolean z16) {
        super.create(view);
        this.f191969g = z16;
        this.timeTV = (TextView) this.convertView.findViewById(R.id.br1);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f191964b = (MMImageView) this.convertView.findViewById(R.id.a42);
        this.f191965c = (TextView) this.convertView.findViewById(R.id.a43);
        this.f191966d = (TextView) this.convertView.findViewById(R.id.a41);
        this.f191967e = (TextView) this.convertView.findViewById(R.id.a3z);
        this.f191968f = this.convertView.findViewById(R.id.a40);
        this.f191970h = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return this;
    }

    public void b(com.tencent.mm.storage.i8 i8Var, Context context, rn0.q qVar, String str) {
        resetChatBubbleWidth(this.clickArea, this.f191970h);
        int i16 = qVar.f347435i;
        int i17 = f191963i;
        if (i16 == 16) {
            this.f191965c.setText(qVar.f347427g);
            this.f191966d.setText(qVar.T0);
            this.f191964b.setVisibility(0);
            vu0.a aVarB = vu0.a.b();
            String str2 = qVar.f347499y;
            MMImageView mMImageView = this.f191964b;
            wu0.f fVar = new wu0.f();
            fVar.f417303x = r5.a();
            fVar.f417289j = i17;
            fVar.f417290k = i17;
            fVar.f417294o = R.raw.app_attach_file_icon_webpage;
            fVar.f417299t = true;
            aVarB.h(str2, mMImageView, fVar.a());
            return;
        }
        if (i16 != 34) {
            this.f191965c.setText(qVar.f347427g);
            this.f191966d.setText(qVar.T0);
            this.f191964b.setVisibility(0);
            vu0.a aVarB2 = vu0.a.b();
            String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, str, true);
            MMImageView mMImageView2 = this.f191964b;
            wu0.f fVar2 = new wu0.f();
            fVar2.f417303x = r5.a();
            fVar2.f417288i = 1;
            fVar2.f417289j = i17;
            fVar2.f417290k = i17;
            fVar2.f417294o = R.raw.app_attach_file_icon_webpage;
            fVar2.f417299t = true;
            aVarB2.h(strPa, mMImageView2, fVar2.a());
            return;
        }
        String str3 = qVar.f347423f;
        if (str3 == null || str3.length() <= 0) {
            this.f191965c.setVisibility(8);
        } else {
            this.f191965c.setVisibility(0);
            this.f191965c.setText(qVar.f347423f);
            if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347409b1)) {
                this.f191965c.setTextColor(context.getResources().getColor(R.color.a0c));
            } else {
                this.f191965c.setTextColor(com.tencent.mm.sdk.platformtools.x8.e(qVar.f347409b1, context.getResources().getColor(R.color.a0c)));
            }
        }
        this.f191966d.setMaxLines(2);
        this.f191966d.setVisibility(0);
        this.f191966d.setText(qVar.f347427g);
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347413c1)) {
            this.f191966d.setTextColor(context.getResources().getColor(R.color.sz));
        } else {
            this.f191966d.setTextColor(com.tencent.mm.sdk.platformtools.x8.e(qVar.f347413c1, context.getResources().getColor(R.color.sz)));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.X0)) {
            this.f191967e.setText(R.string.b3b);
        } else {
            this.f191967e.setText(qVar.X0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347405a1)) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            Bitmap bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(i8Var, str, is4.a.g(context), false);
            if (bitmapE0 == null || bitmapE0.isRecycled()) {
                vu0.a aVarB3 = vu0.a.b();
                String str4 = qVar.f347499y;
                MMImageView mMImageView3 = this.f191964b;
                wu0.f fVar3 = new wu0.f();
                fVar3.f417303x = r5.a();
                fVar3.f417289j = i17;
                fVar3.f417290k = i17;
                fVar3.f417294o = R.raw.app_attach_file_icon_webpage;
                fVar3.f417299t = true;
                aVarB3.h(str4, mMImageView3, fVar3.a());
            } else {
                this.f191964b.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmapE0, false, bitmapE0.getWidth() / 2));
            }
            this.f191968f.getViewTreeObserver().addOnPreDrawListener(new n5(this, context, bitmapE0));
            return;
        }
        vu0.a aVarB4 = vu0.a.b();
        String str5 = qVar.f347499y;
        MMImageView mMImageView4 = this.f191964b;
        wu0.f fVar4 = new wu0.f();
        fVar4.f417303x = r5.a();
        fVar4.f417289j = i17;
        fVar4.f417290k = i17;
        fVar4.f417294o = R.raw.app_attach_file_icon_webpage;
        fVar4.f417299t = true;
        aVarB4.h(str5, mMImageView4, fVar4.a());
        vu0.a aVarB5 = vu0.a.b();
        String str6 = qVar.f347405a1;
        ImageView imageView = new ImageView(context);
        wu0.f fVar5 = new wu0.f();
        fVar5.f417303x = r5.a();
        fVar5.f417281b = true;
        aVarB5.i(str6, imageView, fVar5.a(), new m5(this, context));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.convertView;
    }
}
