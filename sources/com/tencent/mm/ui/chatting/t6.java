package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class t6 {

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f190177a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f190178b;

    /* renamed from: c, reason: collision with root package name */
    public final ChatFooterCustom f190179c;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f190181e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f190182f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f190183g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f190184h;

    /* renamed from: k, reason: collision with root package name */
    public boolean f190187k;

    /* renamed from: l, reason: collision with root package name */
    public String f190188l;

    /* renamed from: m, reason: collision with root package name */
    public String f190189m;

    /* renamed from: n, reason: collision with root package name */
    public String f190190n;

    /* renamed from: q, reason: collision with root package name */
    public String f190193q;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f190180d = null;

    /* renamed from: i, reason: collision with root package name */
    public s6 f190185i = s6.DEFAULT;

    /* renamed from: j, reason: collision with root package name */
    public int f190186j = -1;

    /* renamed from: o, reason: collision with root package name */
    public String f190191o = null;

    /* renamed from: p, reason: collision with root package name */
    public long f190192p = -1;

    /* renamed from: r, reason: collision with root package name */
    public final View.OnClickListener f190194r = new j6(this);

    /* renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f190195s = new k6(this);

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.tools.o6 f190196t = new r6(this);

    public t6(ChatFooterCustom chatFooterCustom) {
        this.f190178b = chatFooterCustom.getContext();
        this.f190179c = chatFooterCustom;
    }

    public static void a(t6 t6Var) {
        t6Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "dz[handleNoUrl]", null);
        Context context = t6Var.f190178b;
        tw4.e1.x(context, is4.a.r(context, R.string.azm), "", is4.a.r(context, R.string.azi), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r9 = this;
            java.lang.String r0 = "com.tencent.androidqqmail"
            android.content.Context r1 = r9.f190178b
            boolean r0 = com.tencent.mm.pluginsdk.model.app.k1.f(r1, r0)
            com.tencent.mm.ui.chatting.s6 r2 = com.tencent.mm.ui.chatting.s6.INSTALLED
            r3 = 3
            r4 = 1
            r5 = 4
            if (r0 == 0) goto L11
            r1 = r2
            goto L76
        L11:
            java.lang.String r0 = "QQMAIL"
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r0, r5)
            r9.f190177a = r0
            java.lang.String r1 = "qqmail_downloadid"
            r6 = -1
            long r0 = r0.getLong(r1, r6)
            r9.f190192p = r0
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            com.tencent.mm.ui.chatting.s6 r1 = com.tencent.mm.ui.chatting.s6.NO_URL
            com.tencent.mm.ui.chatting.s6 r6 = com.tencent.mm.ui.chatting.s6.NEED_DOWNLOAD
            if (r0 >= 0) goto L36
            java.lang.String r0 = r9.f190188l
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L72
            goto L76
        L36:
            java.lang.Class<hx.v1> r0 = hx.v1.class
            bv4.m r0 = bv4.n0.c(r0)
            hx.v1 r0 = (hx.v1) r0
            gx.v1 r0 = (gx.v1) r0
            r0.getClass()
            com.tencent.mm.plugin.downloader.model.r0 r0 = com.tencent.mm.plugin.downloader.model.r0.i()
            long r7 = r9.f190192p
            com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r0 = r0.p(r7)
            int r7 = r0.f91602f
            java.lang.String r0 = r0.f91603g
            r9.f190191o = r0
            if (r7 == r4) goto L74
            if (r7 == r3) goto L60
            java.lang.String r0 = r9.f190188l
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L72
            goto L76
        L60:
            boolean r0 = com.tencent.mm.vfs.w6.k(r0)
            if (r0 == 0) goto L69
            com.tencent.mm.ui.chatting.s6 r1 = com.tencent.mm.ui.chatting.s6.NEED_INSTALL
            goto L76
        L69:
            java.lang.String r0 = r9.f190188l
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L72
            goto L76
        L72:
            r1 = r6
            goto L76
        L74:
            com.tencent.mm.ui.chatting.s6 r1 = com.tencent.mm.ui.chatting.s6.DOWNLOADING
        L76:
            r9.f190185i = r1
            if (r1 != r2) goto L83
            android.widget.ImageView r0 = r9.f190184h
            r1 = 2131691920(0x7f0f0990, float:1.9012925E38)
            r0.setImageResource(r1)
            goto L8b
        L83:
            android.widget.ImageView r0 = r9.f190184h
            r1 = 2131691921(0x7f0f0991, float:1.9012928E38)
            r0.setImageResource(r1)
        L8b:
            com.tencent.mm.ui.chatting.s6 r0 = r9.f190185i
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.ChattingQQMailFooterHandler"
            java.lang.String r2 = "dz[initRightBtnTv: status:%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.ui.chatting.s6 r0 = r9.f190185i
            int r0 = r0.ordinal()
            com.tencent.mm.pluginsdk.ui.tools.o6 r1 = r9.f190196t
            java.lang.String r2 = "QQMailUnreadHelper"
            if (r0 == r4) goto Lcf
            r4 = 2
            if (r0 == r4) goto Lc6
            if (r0 == r3) goto Lbd
            if (r0 == r5) goto Lcf
            r3 = 5
            if (r0 == r3) goto Lcf
            java.lang.String r0 = com.tencent.mm.pluginsdk.ui.tools.p6.f181385a
            com.tencent.mm.pluginsdk.ui.tools.j6 r0 = new com.tencent.mm.pluginsdk.ui.tools.j6
            r0.<init>(r1)
            ot4.d.b(r0, r2)
            goto Ld9
        Lbd:
            android.widget.TextView r0 = r9.f190183g
            r1 = 2131758236(0x7f100c9c, float:1.914743E38)
            r0.setText(r1)
            goto Ld9
        Lc6:
            android.widget.TextView r0 = r9.f190183g
            r1 = 2131758234(0x7f100c9a, float:1.9147426E38)
            r0.setText(r1)
            goto Ld9
        Lcf:
            java.lang.String r0 = com.tencent.mm.pluginsdk.ui.tools.p6.f181385a
            com.tencent.mm.pluginsdk.ui.tools.j6 r0 = new com.tencent.mm.pluginsdk.ui.tools.j6
            r0.<init>(r1)
            ot4.d.b(r0, r2)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.t6.b():void");
    }

    public final void c() {
        int i16 = this.f190186j;
        if (i16 == 0) {
            this.f190183g.setText(R.string.azq);
        } else if (i16 > 99) {
            this.f190183g.setText(R.string.azp);
        } else {
            this.f190183g.setText(String.format(is4.a.r(this.f190178b, R.string.azo), Integer.valueOf(this.f190186j)));
        }
    }
}
