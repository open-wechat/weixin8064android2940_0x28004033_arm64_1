package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;

/* loaded from: classes4.dex */
public class o3 extends LinearLayout implements r4 {

    /* renamed from: d, reason: collision with root package name */
    public final n3 f160072d;

    /* renamed from: e, reason: collision with root package name */
    public Context f160073e;

    /* renamed from: f, reason: collision with root package name */
    public SnsInfo f160074f;

    /* renamed from: g, reason: collision with root package name */
    public m3 f160075g;

    /* renamed from: h, reason: collision with root package name */
    public int f160076h;

    /* renamed from: i, reason: collision with root package name */
    public String f160077i;

    /* renamed from: m, reason: collision with root package name */
    public int f160078m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f160079n;

    /* renamed from: o, reason: collision with root package name */
    public final View.OnTouchListener f160080o;

    /* renamed from: p, reason: collision with root package name */
    public String f160081p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f160082q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f160083r;

    public o3(Context context, int i16, boolean z16) {
        super(context);
        this.f160072d = new n3(this);
        this.f160074f = null;
        this.f160076h = 0;
        this.f160077i = "";
        this.f160079n = false;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f160080o = new com.tencent.mm.sdk.platformtools.s8();
        this.f160081p = "";
        this.f160082q = false;
        this.f160083r = true;
        this.f160076h = i16;
        this.f160079n = z16;
        e(context);
    }

    public static /* synthetic */ SnsInfo c(o3 o3Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        SnsInfo snsInfo = o3Var.f160074f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        return snsInfo;
    }

    public static /* synthetic */ m3 d(o3 o3Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        m3 m3Var = o3Var.f160075g;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        return m3Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.r4
    public void a(tz3.x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("getFooterH", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        SnsMethodCalculate.markEndTimeMs("getFooterH", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    @Override // com.tencent.mm.plugin.sns.ui.r4
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onFooterIdChange", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        setFooter(str);
        SnsMethodCalculate.markEndTimeMs("onFooterIdChange", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public final void e(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160073e = context;
        if (this.f160076h == -1) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        this.f160081p = nt0.w1.s();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.crt, (ViewGroup) this, true);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.nh_);
        n3 n3Var = this.f160072d;
        n3Var.f159998a = linearLayout;
        n3Var.f160009l = (LinearLayout) viewInflate.findViewById(R.id.p1m);
        n3Var.f160001d = (LinearLayout) viewInflate.findViewById(R.id.i1v);
        LinearLayout linearLayout2 = n3Var.f160001d;
        View.OnTouchListener onTouchListener = this.f160080o;
        linearLayout2.setOnTouchListener(onTouchListener);
        n3Var.f160002e = (ImageView) viewInflate.findViewById(R.id.haj);
        n3Var.f160003f = (LinearLayout) viewInflate.findViewById(R.id.c7h);
        n3Var.f160003f.setOnTouchListener(onTouchListener);
        n3Var.f160004g = (LinearLayout) viewInflate.findViewById(R.id.chc);
        n3Var.f160006i = (TextView) viewInflate.findViewById(R.id.f43230n74);
        n3Var.f160007j = (TextView) viewInflate.findViewById(R.id.f43231n75);
        n3Var.f160005h = (TextView) viewInflate.findViewById(R.id.gx5);
        n3Var.f159999b = (TextView) viewInflate.findViewById(R.id.mnb);
        n3Var.f160000c = (LinearLayout) viewInflate.findViewById(R.id.mnd);
        n3Var.f160008k = (TextView) viewInflate.findViewById(R.id.n7v);
        n3Var.f160014q = (LinearLayout) viewInflate.findViewById(R.id.hcs);
        n3Var.f160010m = (ImageView) viewInflate.findViewById(R.id.a_r);
        n3Var.f160011n = (ImageView) viewInflate.findViewById(R.id.f42105io3);
        n3Var.f160012o = (ImageView) viewInflate.findViewById(R.id.dhf);
        n3Var.f160013p = (LinearLayout) viewInflate.findViewById(R.id.cs6);
        n3Var.f160015r = (TextView) viewInflate.findViewById(R.id.csd);
        int i16 = this.f160076h;
        if (i16 == 2) {
            n3Var.f160009l.setVisibility(8);
            n3Var.f160013p.setVisibility(8);
            n3Var.f160000c.setVisibility(0);
        } else if (i16 == 3) {
            n3Var.f160009l.setVisibility(8);
            n3Var.f160000c.setVisibility(8);
            n3Var.f160013p.setVisibility(0);
        } else {
            n3Var.f160009l.setVisibility(0);
            n3Var.f160000c.setVisibility(8);
            n3Var.f160013p.setVisibility(8);
        }
        n3Var.f160001d.setOnClickListener(new h3(this));
        n3Var.f160003f.setOnClickListener(new i3(this, context));
        n3Var.f160004g.setOnClickListener(new j3(this, context));
        n3Var.f159999b.setOnClickListener(new k3(this));
        n3Var.f160015r.setOnClickListener(new l3(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        if (this.f160076h == -1) {
            SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        this.f160074f = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f160077i);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f160077i) || this.f160074f == null) {
            SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        n3 n3Var = this.f160072d;
        n3Var.f160012o.setVisibility(8);
        int localPrivate = this.f160074f.getLocalPrivate();
        boolean z16 = this.f160079n;
        if (com.tencent.mm.plugin.sns.model.s5.i(localPrivate, z16)) {
            n3Var.f160003f.setVisibility(8);
            n3Var.f160001d.setVisibility(8);
        } else if (this.f160074f.isExtFlag()) {
            if (this.f160083r) {
                n3Var.f159998a.setVisibility(0);
            }
            n3Var.f160004g.setVisibility(0);
            n3Var.f160003f.setVisibility(0);
            n3Var.f160001d.setVisibility(0);
            n3Var.f160009l.setVisibility(0);
        } else {
            n3Var.f160014q.setVisibility(0);
            n3Var.f160009l.setVisibility(0);
            n3Var.f159998a.setVisibility(8);
            n3Var.f160004g.setVisibility(8);
            n3Var.f160003f.setVisibility(8);
            n3Var.f160001d.setVisibility(8);
        }
        SnsObject snsObjectE = com.tencent.mm.plugin.sns.model.s5.e(this.f160074f);
        if (snsObjectE != null) {
            if (this.f160074f.isExtFlag()) {
                int i16 = snsObjectE.CommentCount;
                if (i16 > 0) {
                    n3Var.f160007j.setText(i16 + "");
                    n3Var.f160007j.setVisibility(0);
                } else {
                    n3Var.f160007j.setVisibility(8);
                }
                int i17 = snsObjectE.LikeCount;
                if (i17 > 0) {
                    n3Var.f160006i.setText(i17 + "");
                    n3Var.f160006i.setVisibility(0);
                } else {
                    n3Var.f160006i.setVisibility(8);
                }
                n3Var.f160004g.setContentDescription(getResources().getString(R.string.jak, Integer.valueOf(i17), Integer.valueOf(i16)));
                n3Var.f160005h.setText(this.f160074f.getLikeFlag() == 1 ? getResources().getString(R.string.jah) : getResources().getString(R.string.jaj));
                n3Var.f160002e.setImageResource(R.raw.friendactivity_comment_likeicon_normal);
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.X().f57538p = i16;
                l0Var.X().f57539q = i17;
            }
            if (this.f160081p.equals(this.f160074f.getUserName()) || !z16) {
                n3Var.f160010m.setVisibility(8);
            } else {
                n3Var.f160010m.setVisibility(0);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n3Var.f160010m, this.f160074f.getUserName());
            }
        }
        if (this.f160074f.getTimeLine() == null) {
            n3Var.f160008k.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        String str = this.f160074f.getTimeLine().ContentDesc;
        if (str == null || str.equals("")) {
            n3Var.f160008k.setText("");
            n3Var.f160008k.setVisibility(8);
        } else {
            TextView textView = n3Var.f160008k;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            String strConcat = str.concat(" ");
            float textSize = n3Var.f160008k.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strConcat, textSize));
            n3Var.f160008k.setVisibility(0);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57530h = 1L;
        }
        if (com.tencent.mm.plugin.sns.model.s5.i(this.f160074f.getLocalPrivate(), z16)) {
            n3Var.f160011n.setVisibility(0);
            n3Var.f160008k.setVisibility(0);
        } else {
            n3Var.f160011n.setVisibility(8);
        }
        if (z16 && this.f160074f.isDieItem()) {
            n3Var.f160004g.setVisibility(0);
            n3Var.f160008k.setVisibility(0);
            n3Var.f160012o.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void setCallBack(m3 m3Var) {
        SnsMethodCalculate.markStartTimeMs("setCallBack", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160075g = m3Var;
        SnsMethodCalculate.markEndTimeMs("setCallBack", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void setFooter(String str) {
        SnsMethodCalculate.markStartTimeMs("setFooter", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160077i = str;
        f();
        SnsMethodCalculate.markEndTimeMs("setFooter", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void setIsFromStarList(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsFromStarList", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160082q = z16;
        SnsMethodCalculate.markEndTimeMs("setIsFromStarList", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void setSnsSource(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsSource", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160078m = i16;
        SnsMethodCalculate.markEndTimeMs("setSnsSource", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    public void setType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setType", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        this.f160076h = i16;
        e(this.f160073e);
        SnsMethodCalculate.markEndTimeMs("setType", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
        int i17 = this.f160076h;
        if (i17 == 2 || i17 == 3) {
            super.setVisibility(i16);
            this.f160083r = i16 != 8;
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        SnsInfo snsInfo = this.f160074f;
        if (snsInfo != null && !snsInfo.isExtFlag()) {
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
            return;
        }
        n3 n3Var = this.f160072d;
        if (i16 == 8) {
            n3Var.f159998a.setVisibility(8);
            this.f160083r = false;
        } else if (i16 == 0) {
            n3Var.f159998a.setVisibility(0);
            this.f160083r = true;
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooter");
    }
}
