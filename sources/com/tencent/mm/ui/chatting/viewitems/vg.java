package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand0IPCService;
import com.tencent.mm.plugin.appbrand.xweb_ext.video.AppBrandWeishiVideoOperation;

/* loaded from: classes7.dex */
public class vg extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f192868b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f192869c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192870d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192871e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f192872f;

    public g0 a(View view) {
        super.create(view);
        this.f192868b = (ImageView) view.findViewById(R.id.bkm);
        this.f192869c = (ImageView) view.findViewById(R.id.bko);
        this.clickArea = view.findViewById(R.id.bkg);
        this.f192870d = (ImageView) view.findViewById(R.id.bqy);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f192871e = (TextView) view.findViewById(R.id.bjp);
        this.f192872f = (ProgressBar) view.findViewById(R.id.br_);
        this.stateIV = (ImageView) view.findViewById(R.id.bqx);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    public void b(a0 a0Var, vg vgVar, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, boolean z16, ug ugVar, q0 q0Var) {
        String str;
        rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeishiVideoItemViewHolder", "parseMsgInfo, content is null", null);
            return;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str2 = qVarU.f347415d;
        int i16 = qVarU.F;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str2, i16);
        String str3 = (mVarH == null || (str = mVarH.field_appName) == null || str.trim().length() <= 0) ? qVarU.G : mVarH.field_appName;
        String str4 = qVarU.f347415d;
        if (str4 == null || str4.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str3)) {
            vgVar.f192871e.setVisibility(8);
        } else {
            vgVar.f192871e.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarH, str3));
            vgVar.f192871e.setVisibility(0);
            com.tencent.mm.ui.chatting.l5.s(cVar, vgVar.f192871e, qVarU.f347415d);
        }
        vgVar.f192870d.setImageDrawable(is4.a.i(cVar.g(), R.raw.shortvideo_play_btn));
        ProgressBar progressBar = vgVar.f192872f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeishiVideoItemViewHolder", "parseMsgInfo, msgImgPath:%s, thumbFullPath:%s", i8Var.I0(), strP3);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        Bitmap bitmapT4 = com.tencent.mm.modelimage.c2.ya().t4(strP3, is4.a.g(cVar.g()), cVar.g(), R.drawable.bzt);
        if (bitmapT4 == null || bitmapT4.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeishiVideoItemViewHolder", "parseMsgInfo, has no video thumb", null);
            vgVar.f192869c.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
            int iB = is4.a.b(cVar.g(), 85);
            int iH = is4.a.h(cVar.g(), R.dimen.f36405a3);
            vgVar.f192868b.setImageBitmap(com.tencent.mm.sdk.platformtools.x.p(com.tencent.mm.sdk.platformtools.x.o(cVar.g().getResources().getColor(R.color.f36049t7), iB, iH), R.drawable.bzt, iB, iH));
            vgVar.f192868b.setLayoutParams(new FrameLayout.LayoutParams(iB, iH));
            vgVar.f192869c.setLayoutParams(new FrameLayout.LayoutParams(iB, iH));
        } else {
            vgVar.f192868b.setImageBitmap(bitmapT4);
            vgVar.f192868b.setLayoutParams(new FrameLayout.LayoutParams(bitmapT4.getWidth(), bitmapT4.getHeight()));
            vgVar.f192869c.setLayoutParams(new FrameLayout.LayoutParams(bitmapT4.getWidth(), bitmapT4.getHeight()));
        }
        if (z16) {
            if (i8Var.S0() == 5 || i8Var.S0() == 2) {
                ProgressBar progressBar2 = vgVar.f192872f;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
            } else {
                ProgressBar progressBar3 = vgVar.f192872f;
                if (progressBar3 != null) {
                    progressBar3.setVisibility(0);
                }
            }
        }
        vgVar.clickArea.setTag(new gt(i8Var, cVar.B(), vgVar, i8Var.V0()));
        vgVar.clickArea.setOnClickListener(ugVar);
        vgVar.clickArea.setOnLongClickListener(q0Var);
        vgVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16979, qVarU.f347434h2, qVarU.f347426f2, 0, 0);
        wt0.b bVar = wt0.d0.f417016a;
        bVar.k("file://" + strP3);
        rn0.a aVar = (rn0.a) qVarU.x(rn0.a.class);
        if (aVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(aVar.C)) {
            bVar.k(aVar.C);
        }
        if (bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class) != null) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ze(com.tencent.mm.plugin.appbrand.service.r5.B);
        }
        if (!com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) || aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.B)) {
            return;
        }
        String str5 = aVar.B;
        if (bv4.n0.c(com.tencent.mm.plugin.appbrand.service.r4.class) != null) {
            ((com.tencent.mm.plugin.appbrand.service.r4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.r4.class)).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeishiVideoItemViewHolder", "[weishi] parseMsgInfo, invoke video cache task", null);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_weishi_video_preload_size, -1);
            if (iSa != -1) {
                iSa = iSa * 1024 * 1024;
            }
            com.tencent.mm.ipcinvoker.extension.l.a(Appbrand0IPCService.f64449e, new AppBrandWeishiVideoOperation(str5, 0L, iSa), tg.class, null);
        }
    }
}
