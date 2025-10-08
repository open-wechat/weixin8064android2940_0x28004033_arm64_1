package com.tencent.mm.ui.contact;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FMsgGetNameEvent;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MaskLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class z3 extends RelativeLayout {

    /* renamed from: n, reason: collision with root package name */
    public static Boolean f194319n = Boolean.TRUE;

    /* renamed from: d, reason: collision with root package name */
    public final Context f194320d;

    /* renamed from: e, reason: collision with root package name */
    public View f194321e;

    /* renamed from: f, reason: collision with root package name */
    public View f194322f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f194323g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f194324h;

    /* renamed from: i, reason: collision with root package name */
    public final ht4.o0 f194325i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f194326m;

    public z3(Context context) {
        super(context);
        this.f194320d = null;
        this.f194321e = null;
        this.f194322f = null;
        this.f194323g = true;
        this.f194324h = new com.tencent.mm.sdk.platformtools.e4(new t3(this), true);
        u3 u3Var = new u3(this);
        this.f194325i = u3Var;
        this.f194326m = false;
        this.f194320d = context;
        yv0.w.aa().add(u3Var);
        c();
        a();
    }

    public final void a() {
        Bitmap bitmapDecodeResource;
        com.tencent.mm.storage.s6 s6VarAa = yv0.w.aa();
        s6VarAa.getClass();
        ArrayList arrayList = new ArrayList();
        String string = null;
        Cursor cursorA = s6VarAa.f183776d.a("select * from fmessage_conversation  where isNew = 1 ORDER BY lastModifiedTime DESC limit 4", null, 2);
        while (cursorA.moveToNext()) {
            com.tencent.mm.storage.q6 q6Var = new com.tencent.mm.storage.q6();
            q6Var.convertFrom(cursorA);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q6Var.field_talker)) {
                arrayList.add(q6Var);
            }
        }
        cursorA.close();
        int size = arrayList.size();
        removeAllViews();
        Context context = this.f194320d;
        if (size <= 0) {
            if (context == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageContactView", "initNoNew failed. context is null.", null);
            } else {
                View viewInflate = ad.b(context).inflate(R.layout.baw, this);
                this.f194321e = viewInflate;
                View viewFindViewById = viewInflate.findViewById(R.id.g_9);
                this.f194322f = viewFindViewById;
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                layoutParams.height = (int) (is4.a.f(context, R.dimen.f36428ao) * is4.a.A(context));
                this.f194322f.setLayoutParams(layoutParams);
                this.f194321e.setOnClickListener(new w3(this));
                MaskLayout maskLayout = (MaskLayout) this.f194321e.findViewById(R.id.g9q);
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.da().getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) com.tencent.mm.modelavatar.y.f66466c;
                int iIntValue = concurrentHashMap.containsKey("fmessage") ? ((Integer) concurrentHashMap.get("fmessage")).intValue() : 0;
                if (iIntValue != 0) {
                    com.tencent.mm.modelavatar.b1.fa().getClass();
                    bitmapDecodeResource = ao.b.decodeResource(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), iIntValue, null);
                } else {
                    bitmapDecodeResource = null;
                }
                ((ImageView) maskLayout.getContentView()).setImageBitmap(com.tencent.mm.sdk.platformtools.x.p0(bitmapDecodeResource, true, 1.0f, true, null));
            }
        } else if (size == 1) {
            com.tencent.mm.storage.q6 q6Var2 = (com.tencent.mm.storage.q6) arrayList.get(0);
            if (context == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageContactView", "initSingleNew failed. context is null.", null);
            } else {
                if (is4.a.D(context)) {
                    this.f194321e = ad.b(context).inflate(R.layout.baz, this);
                } else {
                    this.f194321e = ad.b(context).inflate(R.layout.bay, this);
                }
                TextView textView = (TextView) this.f194321e.findViewById(R.id.g_d);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = q6Var2.field_displayName;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
                TextView textView2 = (TextView) this.f194321e.findViewById(R.id.g_c);
                com.tencent.mm.storage.t6 t6VarS0 = yv0.w.da().S0(q6Var2.field_talker);
                int i16 = t6VarS0.field_type;
                String str2 = t6VarS0.field_msgContent;
                boolean z16 = !t6VarS0.D0();
                if (i16 == 0) {
                    if (str2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FMessageProvider", "setDigest fail, fmsgContent is null", null);
                    } else {
                        com.tencent.mm.storage.b8 b8VarI = com.tencent.mm.storage.b8.i(str2);
                        int i17 = b8VarI.f183265g;
                        if (i17 == 4) {
                            string = context.getString(R.string.b1s);
                        } else if (i17 == 10 || i17 == 11) {
                            FMsgGetNameEvent fMsgGetNameEvent = new FMsgGetNameEvent();
                            String str3 = b8VarI.f183266h;
                            dl.n9 n9Var = fMsgGetNameEvent.f51577g;
                            n9Var.f213653a = str3;
                            n9Var.f213654b = b8VarI.f183267i;
                            fMsgGetNameEvent.e();
                            Object[] objArr = new Object[1];
                            String str4 = fMsgGetNameEvent.f51578h.f213752a;
                            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            if (str4 == null) {
                                str4 = "";
                            }
                            objArr[0] = str4;
                            string = context.getString(R.string.b1v, objArr);
                        } else if (i17 == 31) {
                            string = context.getString(R.string.f46832b24);
                        } else if (i17 != 32) {
                            switch (i17) {
                                case 58:
                                case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                                case 60:
                                    string = context.getString(R.string.b1t);
                                    break;
                                default:
                                    string = context.getString(R.string.b1x);
                                    break;
                            }
                        } else {
                            string = context.getString(R.string.b1y);
                        }
                    }
                } else if (z16) {
                    string = str2;
                } else {
                    com.tencent.mm.storage.h8 h8VarF = com.tencent.mm.storage.h8.f(str2);
                    String str5 = h8VarF.f183440f;
                    string = (str5 == null || str5.trim().equals("")) ? context.getString(R.string.fbh) : h8VarF.f183440f;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(string);
                }
                this.f194322f = this.f194321e.findViewById(R.id.g9v);
                this.f194321e.setOnClickListener(new x3(this));
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) ((MaskLayout) this.f194321e.findViewById(R.id.g9q)).getContentView(), q6Var2.field_talker);
            }
        } else if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageContactView", "initMultiNew failed. context is null.", null);
        } else {
            this.f194321e = View.inflate(context, R.layout.bax, this);
            int size2 = arrayList.size();
            com.tencent.mm.storage.q6 q6Var3 = (com.tencent.mm.storage.q6) arrayList.get(0);
            MaskLayout maskLayout2 = (MaskLayout) this.f194321e.findViewById(R.id.g9q);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) maskLayout2.getContentView(), q6Var3.field_talker);
            maskLayout2.setVisibility(0);
            com.tencent.mm.storage.q6 q6Var4 = (com.tencent.mm.storage.q6) arrayList.get(1);
            MaskLayout maskLayout3 = (MaskLayout) this.f194321e.findViewById(R.id.g9r);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) maskLayout3.getContentView(), q6Var4.field_talker);
            maskLayout3.setVisibility(0);
            if (size2 > 2) {
                com.tencent.mm.storage.q6 q6Var5 = (com.tencent.mm.storage.q6) arrayList.get(2);
                MaskLayout maskLayout4 = (MaskLayout) this.f194321e.findViewById(R.id.g9s);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) maskLayout4.getContentView(), q6Var5.field_talker);
                maskLayout4.setVisibility(0);
            }
            if (size2 > 3) {
                com.tencent.mm.storage.q6 q6Var6 = (com.tencent.mm.storage.q6) arrayList.get(3);
                MaskLayout maskLayout5 = (MaskLayout) this.f194321e.findViewById(R.id.g9t);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) maskLayout5.getContentView(), q6Var6.field_talker);
                maskLayout5.setVisibility(0);
            }
            View viewFindViewById2 = this.f194321e.findViewById(R.id.g9v);
            this.f194322f = viewFindViewById2;
            viewFindViewById2.setOnClickListener(new y3(this));
        }
        View viewFindViewById3 = this.f194321e.findViewById(R.id.g9v);
        if (viewFindViewById3 != null) {
            int i18 = this.f194323g ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/ui/contact/FMessageContactView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/contact/FMessageContactView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f194322f.setOnTouchListener(new v3(this));
        int iR0 = yv0.w.aa().R0();
        TextView textView3 = (TextView) this.f194321e.findViewById(R.id.g_7);
        textView3.setBackgroundResource(com.tencent.mm.ui.tools.tb.a(context));
        if (iR0 <= 0) {
            textView3.setVisibility(8);
            f194319n = Boolean.FALSE;
            return;
        }
        textView3.setVisibility(0);
        f194319n = Boolean.TRUE;
        if (iR0 > 99) {
            textView3.setText("");
            textView3.setBackgroundResource(R.raw.badge_count_more);
        } else {
            textView3.setText("" + iR0);
            textView3.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(context, iR0));
        }
    }

    public void b() {
        if (nt0.n8.b().q().q(143618, 0) > 0) {
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.M("fmessage", 2);
        }
        nt0.n8.b().q().w(143618, 0);
    }

    public final void c() {
        int iR0 = yv0.w.aa().R0();
        if (iR0 > 0) {
            nt0.n8.b().q().w(143618, Integer.valueOf(iR0));
        }
    }

    public void setFrontGround(boolean z16) {
        this.f194326m = z16;
    }

    public void setVisible(boolean z16) {
        View viewFindViewById = this.f194321e.findViewById(R.id.g9v);
        if (viewFindViewById != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/FMessageContactView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/FMessageContactView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f194323g = z16;
    }
}
