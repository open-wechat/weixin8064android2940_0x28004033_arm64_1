package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.jx;
import fl5.a;
import fl5.c;
import fl5.g;
import fl5.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import jf4.m;
import jf4.o;
import jf4.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rj.k;
import vj0.b;
import w51.d;
import wq4.cc0;
import wq4.fi0;
import wq4.x83;
import wu0.f;
import xf4.a2;
import xf4.b2;
import xf4.e2;
import xf4.h2;
import xf4.i2;
import xf4.k2;
import xf4.r1;
import xf4.u;
import xf4.v;
import xf4.w1;
import xf4.x1;
import xf4.z1;

/* loaded from: classes10.dex */
public class WalletSuccPageAwardWidget extends FrameLayout {
    public boolean A;

    /* renamed from: d */
    public CdnImageView f170698d;

    /* renamed from: e */
    public TextView f170699e;

    /* renamed from: f */
    public TextView f170700f;

    /* renamed from: g */
    public Button f170701g;

    /* renamed from: h */
    public ViewGroup f170702h;

    /* renamed from: i */
    public ImageView f170703i;

    /* renamed from: m */
    public ImageView f170704m;

    /* renamed from: n */
    public WalletScratchShakeView f170705n;

    /* renamed from: o */
    public WalletAwardShakeAnimView f170706o;

    /* renamed from: p */
    public c f170707p;

    /* renamed from: q */
    public i f170708q;

    /* renamed from: r */
    public String f170709r;

    /* renamed from: s */
    public WalletBaseUI f170710s;

    /* renamed from: t */
    public boolean f170711t;

    /* renamed from: u */
    public boolean f170712u;

    /* renamed from: v */
    public boolean f170713v;

    /* renamed from: w */
    public boolean f170714w;

    /* renamed from: x */
    public boolean f170715x;

    /* renamed from: y */
    public a f170716y;

    /* renamed from: z */
    public final q3 f170717z;

    public WalletSuccPageAwardWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170712u = false;
        this.f170713v = false;
        this.f170714w = true;
        this.f170715x = false;
        this.f170716y = null;
        this.f170717z = new q3(Looper.getMainLooper());
        this.A = false;
        h(context);
    }

    public static void a(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        walletSuccPageAwardWidget.f170710s.doSceneProgress(new o(walletSuccPageAwardWidget.f170707p.f231573h.f231561i, walletSuccPageAwardWidget.f170711t));
    }

    public static void b(WalletSuccPageAwardWidget walletSuccPageAwardWidget, int i16, boolean z16) {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "doDrawLottery, is_query_other: %s", Integer.valueOf(walletSuccPageAwardWidget.f170707p.f231570e));
        c cVar = walletSuccPageAwardWidget.f170707p;
        if (cVar.f231570e != 0) {
            walletSuccPageAwardWidget.f170710s.doSceneProgress(new m(cVar.f231571f, i16, walletSuccPageAwardWidget.f170711t), z16);
        }
    }

    public static void c(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "delayCheckStartMiniApp, isMiniAppReturn: %s", Boolean.valueOf(walletSuccPageAwardWidget.A));
        if (walletSuccPageAwardWidget.A) {
            return;
        }
        walletSuccPageAwardWidget.p();
        walletSuccPageAwardWidget.A = true;
    }

    public static boolean e(c cVar) {
        LinkedList linkedList;
        return cVar != null && (((linkedList = cVar.f231569d) != null && linkedList.size() > 0) || cVar.f231579q != null);
    }

    private String getAccImagesPath() {
        return b.D() + "wallet/images/";
    }

    public final String d(String str) {
        if (x8.N0(new String[0])) {
            return null;
        }
        w6.v(getAccImagesPath());
        String str2 = getAccImagesPath() + k.g(str.getBytes());
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "buildImagePathByUrl, url: %s, path: %s", str, str2);
        return str2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        WalletScratchShakeView walletScratchShakeView = this.f170705n;
        if (walletScratchShakeView != null && walletScratchShakeView.getVisibility() == 0) {
            WalletScratchShakeView walletScratchShakeView2 = this.f170705n;
            boolean zDispatchTouchEvent = false;
            if (walletScratchShakeView2 != null) {
                r1 r1Var = walletScratchShakeView2.f170693d;
                if (r1Var != null) {
                    r1Var.a(motionEvent);
                }
                WalletScratchShakeView walletScratchShakeView3 = this.f170705n;
                r1 r1Var2 = walletScratchShakeView3.f170693d;
                if (!(r1Var2 != null ? r1Var2.A : true)) {
                    zDispatchTouchEvent = walletScratchShakeView3.dispatchTouchEvent(motionEvent);
                }
            }
            ViewGroup viewGroup = this.f170702h;
            if (viewGroup != null && !zDispatchTouchEvent) {
                return viewGroup.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final String f(c cVar) throws JSONException {
        if (cVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                LinkedList linkedList = cVar.f231569d;
                if (linkedList != null && linkedList.size() > 0) {
                    Iterator it = cVar.f231569d.iterator();
                    while (it.hasNext()) {
                        i iVar = (i) it.next();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("logo", iVar.f231614d);
                        jSONObject2.put("award_name", iVar.f231615e);
                        jSONObject2.put("award_description", iVar.f231616f);
                        jSONObject2.put("background_img", iVar.f231617g);
                        jSONObject2.put("award_name_color", iVar.f231618h);
                        jSONObject2.put("award_description_color", iVar.f231619i);
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("single_exposure_info_list", jSONArray);
                jSONObject.put("is_query_others", cVar.f231570e);
                jSONObject.put("draw_lottery_params", cVar.f231571f);
                jSONObject.put("is_show_btn", cVar.f231572g);
                JSONObject jSONObject3 = new JSONObject();
                a aVar = cVar.f231573h;
                if (aVar != null) {
                    jSONObject3.put("btn_words", aVar.f231556d);
                    jSONObject3.put("btn_color", cVar.f231573h.f231557e);
                    jSONObject3.put("btn_op_type", cVar.f231573h.f231558f);
                    jSONObject3.put("url", cVar.f231573h.f231559g);
                    JSONObject jSONObject4 = new JSONObject();
                    g gVar = cVar.f231573h.f231560h;
                    if (gVar != null) {
                        jSONObject4.put("activity_tinyapp_username", gVar.f231607d);
                        jSONObject4.put("activity_tinyapp_path", cVar.f231573h.f231560h.f231608e);
                        jSONObject4.put("activity_tinyapp_version", cVar.f231573h.f231560h.f231609f);
                    }
                    jSONObject3.put("mini_app_info", jSONObject4);
                    jSONObject3.put("get_lottery_params", cVar.f231573h.f231561i);
                }
                jSONObject.put("btn_info", jSONObject3);
                jSONObject.put("exposure_info_modify_params", cVar.f231574i);
                jSONObject.put("user_opertaion_type", cVar.f231575m);
                jSONObject.put("is_show_layer", cVar.f231576n);
                jSONObject.put("background_img_whole", cVar.f231578p);
                if (cVar.f231579q != null) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("animation_wording", cVar.f231579q.f231564f);
                    jSONObject5.put("animation_wording_color", cVar.f231579q.f231565g);
                    jSONObject5.put("url", cVar.f231579q.f231563e);
                    jSONObject5.put("op_type", cVar.f231579q.f231566h);
                    jSONObject5.put("after_animation_wording", cVar.f231579q.f231567i);
                    jSONObject5.put("after_animation_wording_color", cVar.f231579q.f231568m);
                    JSONObject jSONObject6 = new JSONObject();
                    g gVar2 = cVar.f231579q.f231562d;
                    if (gVar2 != null) {
                        jSONObject6.put("activity_tinyapp_username", gVar2.f231607d);
                        jSONObject6.put("activity_tinyapp_path", cVar.f231579q.f231562d.f231608e);
                        jSONObject6.put("activity_tinyapp_version", cVar.f231579q.f231562d.f231609f);
                    }
                    jSONObject5.put("mini_app_info", jSONObject6);
                    jSONObject.put("draw_lottery_info", jSONObject5);
                }
                return jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public void g() {
        if (this.f170710s != null) {
            m2.j("MicroMsg.WalletSuccPageAwardWidget", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            this.f170710s.addSceneEndListener(1859);
            this.f170710s.addSceneEndListener(2547);
            this.f170710s.addSceneEndListener(2803);
            this.f170710s.addSceneEndListener(2508);
            this.f170710s.addSceneEndListener(2529);
            this.f170710s.addSceneEndListener(2888);
        }
    }

    public final void h(Context context) {
        ad.b(context).inflate(R.layout.d8e, (ViewGroup) this, true);
        this.f170702h = (ViewGroup) findViewById(R.id.che);
        this.f170698d = (CdnImageView) findViewById(R.id.ipk);
        this.f170699e = (TextView) findViewById(R.id.k3s);
        this.f170700f = (TextView) findViewById(R.id.cut);
        this.f170701g = (Button) findViewById(R.id.b2z);
        this.f170705n = (WalletScratchShakeView) findViewById(R.id.mb2);
        this.f170703i = (ImageView) findViewById(R.id.aai);
        this.f170706o = (WalletAwardShakeAnimView) findViewById(R.id.msb);
        this.f170699e.setTextSize(1, 17.0f);
        this.f170700f.setTextSize(1, 14.0f);
        this.f170701g.setTextSize(1, 16.0f);
        this.f170698d.setRoundCorner(true);
        this.f170698d.setUseSdcardCache(true);
    }

    public final void i() throws Resources.NotFoundException {
        a aVar;
        boolean z16;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "initBaseLotteryView", null);
        LinkedList linkedList = this.f170707p.f231569d;
        Object[] objArr = new Object[2];
        objArr[0] = linkedList;
        objArr[1] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "singleExposureInfoList %s, size: %s", objArr);
        if (linkedList != null && linkedList.size() > 0) {
            this.f170708q = (i) linkedList.get(0);
            i iVar = this.f170708q;
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "singleExposureInfo %s, award_name: %s, award_description: %s, logo: %s", 0, iVar.f231615e, iVar.f231616f, iVar.f231614d);
            this.f170698d.setUrl(this.f170708q.f231614d);
            if (!x8.K0(this.f170708q.f231614d)) {
                this.f170698d.setVisibility(0);
            }
            if (x8.K0(this.f170708q.f231615e)) {
                z16 = false;
            } else {
                this.f170699e.setText(this.f170708q.f231615e);
                this.f170699e.setVisibility(0);
                try {
                    if (!x8.K0(this.f170708q.f231618h)) {
                        this.f170699e.setTextColor(y1.b(this.f170708q.f231618h, true));
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.WalletSuccPageAwardWidget", e16, "parse award_name_color error: %s", e16.getMessage());
                }
                z16 = true;
            }
            if (!x8.K0(this.f170708q.f231616f)) {
                this.f170700f.setText(this.f170708q.f231616f);
                this.f170700f.setVisibility(0);
                try {
                    if (!x8.K0(this.f170708q.f231619i)) {
                        this.f170700f.setTextColor(y1.b(this.f170708q.f231619i, true));
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.WalletSuccPageAwardWidget", e17, "parse award_description_color error: %s", e17.getMessage());
                }
                z16 = true;
            }
            if (z16) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f170699e.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f170700f.getLayoutParams();
                if (!x8.K0(this.f170708q.f231615e) && x8.K0(this.f170708q.f231616f)) {
                    layoutParams.addRule(15, -1);
                    layoutParams2.addRule(15, 0);
                    this.f170699e.setLayoutParams(layoutParams);
                    this.f170700f.setLayoutParams(layoutParams2);
                    this.f170699e.setVisibility(0);
                    this.f170700f.setVisibility(8);
                } else if (!x8.K0(this.f170708q.f231615e) || x8.K0(this.f170708q.f231616f)) {
                    layoutParams.addRule(15, 0);
                    layoutParams2.addRule(15, 0);
                    this.f170699e.setLayoutParams(layoutParams);
                    this.f170700f.setLayoutParams(layoutParams2);
                    this.f170699e.setVisibility(0);
                    this.f170700f.setVisibility(0);
                } else {
                    layoutParams.addRule(15, 0);
                    layoutParams2.addRule(15, -1);
                    this.f170699e.setLayoutParams(layoutParams);
                    this.f170700f.setLayoutParams(layoutParams2);
                    this.f170699e.setVisibility(8);
                    this.f170700f.setVisibility(0);
                }
            }
            if (x8.K0(this.f170708q.f231617g)) {
                this.f170703i.setVisibility(8);
                View viewFindViewById = findViewById(R.id.kks);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "initBaseLotteryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "initBaseLotteryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = findViewById(R.id.kkt);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "initBaseLotteryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "initBaseLotteryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "background_img: %s", this.f170708q.f231617g);
                f fVar = new f();
                fVar.f417281b = true;
                fVar.f417282c = true;
                fVar.f417285f = d(this.f170708q.f231617g);
                vu0.a.b().j(this.f170708q.f231617g, null, fVar.a(), new e2(this));
            }
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = Integer.valueOf(this.f170707p.f231572g);
        a aVar2 = this.f170707p.f231573h;
        objArr2[1] = aVar2;
        objArr2[2] = aVar2 != null ? aVar2.f231556d : "";
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "is_show_btn: %s, btn_info: %s, btn_words: %s", objArr2);
        c cVar = this.f170707p;
        if (cVar.f231572g == 0 || (aVar = cVar.f231573h) == null || x8.K0(aVar.f231556d)) {
            this.f170701g.setVisibility(8);
        } else {
            a aVar3 = this.f170707p.f231573h;
            if (aVar3 != null) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "btn_words: %s, type: %s, color: %s, url: %s", aVar3.f231556d, Integer.valueOf(aVar3.f231558f), aVar3.f231557e, aVar3.f231559g);
                this.f170701g.setText(aVar3.f231556d);
                if (!x8.K0(aVar3.f231557e)) {
                    Drawable drawable = getContext().getResources().getDrawable(R.drawable.jk);
                    drawable.setColorFilter(y1.b(aVar3.f231557e, false), PorterDuff.Mode.SRC);
                    this.f170701g.setBackground(drawable);
                }
                this.f170701g.setOnClickListener(new h2(this));
                this.f170701g.setVisibility(0);
                if (this.f170714w || this.f170712u) {
                    g0 g0Var = g0.INSTANCE;
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = 1;
                    objArr3[1] = Integer.valueOf(this.f170712u ? 2 : 1);
                    g0Var.c(15225, objArr3);
                }
            }
        }
        if (this.f170699e.getVisibility() == 0) {
            this.f170699e.setSingleLine();
            this.f170699e.post(new i2(this));
        }
        if (this.f170701g.getVisibility() != 0) {
            this.f170699e.setEllipsize(TextUtils.TruncateAt.END);
        }
        int i16 = this.f170707p.f231576n;
        if (i16 != 0) {
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "exposureInfo.is_show_layer is true: %s, direct show layer", Integer.valueOf(i16));
        }
        if (x8.K0(this.f170707p.f231578p)) {
            return;
        }
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "background_img_whole: %s", this.f170707p.f231578p);
        ImageView imageView = this.f170704m;
        if (imageView != null) {
            imageView.setVisibility(0);
            f fVar2 = new f();
            fVar2.f417281b = true;
            fVar2.f417282c = true;
            fVar2.f417285f = d(this.f170707p.f231578p);
            vu0.a.b().j(this.f170707p.f231578p, null, fVar2.a(), new k2(this));
        }
    }

    public void j() {
        WalletBaseUI walletBaseUI = this.f170710s;
        if (walletBaseUI != null) {
            walletBaseUI.removeSceneEndListener(1859);
            this.f170710s.removeSceneEndListener(2547);
            this.f170710s.removeSceneEndListener(2803);
            this.f170710s.removeSceneEndListener(2508);
            this.f170710s.removeSceneEndListener(2529);
            this.f170710s.removeSceneEndListener(2888);
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "onDestroy, isShakeOrScratch: %s, isClickAwardButton: %s", Boolean.valueOf(this.f170713v), Boolean.valueOf(this.f170715x));
            if (!this.f170713v && !this.f170715x) {
                g0 g0Var = g0.INSTANCE;
                Object[] objArr = new Object[2];
                objArr[0] = 6;
                objArr[1] = Integer.valueOf(this.f170712u ? 2 : 1);
                g0Var.c(15225, objArr);
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "user do nothing and quit ui, call drawlottery", null);
                this.f170710s.doSceneProgress(new m(this.f170707p.f231571f, 4, this.f170711t), false);
            }
        }
        WalletScratchShakeView walletScratchShakeView = this.f170705n;
        if (walletScratchShakeView != null) {
            walletScratchShakeView.a();
        }
        WalletAwardShakeAnimView walletAwardShakeAnimView = this.f170706o;
        if (walletAwardShakeAnimView != null) {
            walletAwardShakeAnimView.a();
        }
    }

    public void k() {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "onResume, isClickH5OrTinyApp: %s, exposureInfo: %s, isMiniAppReturn: %s", Boolean.valueOf(this.f170712u), f(this.f170707p), Boolean.valueOf(this.A));
        if (this.A) {
            return;
        }
        this.A = true;
        p();
    }

    public boolean l(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        LinkedList linkedList;
        g gVar;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "onSceneEnd, errType: %s, errCode: %s, errMsg: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        String str2 = "";
        if (n1Var instanceof o) {
            o oVar = (o) n1Var;
            if (i16 == 0 && i17 == 0) {
                x83 x83Var = oVar.f279733d;
                if (x83Var == null) {
                    m2.e("MicroMsg.WalletSuccPageAwardWidget", "getLottery end, response is null!!", null);
                    return true;
                }
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "getLottery ret_code: %s, ret_msg: %s, alert_wording: %s, exposure_info: %s", Integer.valueOf(x83Var.f414092d), x83Var.f414093e, x83Var.f414095g, x83Var.f414094f);
                if (x83Var.f414092d != 0) {
                    m2.j("MicroMsg.WalletSuccPageAwardWidget", "getLotteryFailed", null);
                    o();
                } else {
                    if (!x8.K0(x83Var.f414095g)) {
                        co.a.makeText(getContext(), x83Var.f414095g, 1).show();
                        return true;
                    }
                    c cVar = x83Var.f414094f;
                    if (cVar != null) {
                        a aVar = this.f170707p.f231573h;
                        int i18 = aVar != null ? aVar.f231558f : 0;
                        this.f170707p = cVar;
                        a aVar2 = cVar.f231573h;
                        if (aVar2 != null && aVar2 != null) {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "getLottery end, btn_op_type: %s", Integer.valueOf(aVar2.f231558f));
                            if (x83Var.f414094f.f231573h.f231558f == 4) {
                                m2.j("MicroMsg.WalletSuccPageAwardWidget", "update exposureInfo, new btn_op_type is 4", null);
                                this.f170707p.f231573h.f231558f = i18;
                            }
                        }
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "update exposureInfo", null);
                        m();
                    }
                    a aVar3 = this.f170716y;
                    if (aVar3 != null && this.f170715x) {
                        int i19 = aVar3.f231558f;
                        if (i19 == 8) {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "on getLotteryEnd, btn_op_type==GET_LOTTERY_AND_JUMP_URL, goto h5", null);
                            com.tencent.mm.wallet_core.ui.r1.Y(this.f170710s, this.f170716y.f231559g, false);
                            this.f170712u = true;
                        } else if (i19 == 9 && (gVar = aVar3.f231560h) != null) {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "on getLotteryEnd, btn_op_type==GET_LOTTERY_AND_JUMP_MINI_APP, jump tiny app, userName: %s, path: %s, version: %s", gVar.f231607d, gVar.f231608e, Integer.valueOf(gVar.f231609f));
                            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                            String str3 = gVar.f231607d;
                            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                            jxVar.f213336a = str3;
                            String str4 = gVar.f231608e;
                            String str5 = str2;
                            if (str4 != null) {
                                str5 = str4;
                            }
                            jxVar.f213337b = str5;
                            jxVar.f213339d = d.CTRL_INDEX;
                            jxVar.f213340e = this.f170709r;
                            jxVar.f213338c = 0;
                            int i26 = gVar.f231609f;
                            if (i26 > 0) {
                                jxVar.f213344i = i26;
                            }
                            jxVar.f213341f = this.f170710s;
                            startAppBrandUIFromOuterEvent.e();
                            this.f170712u = true;
                            this.A = false;
                            this.f170717z.postDelayed(new w1(this), 3000L);
                        }
                    }
                    this.f170716y = null;
                }
            } else {
                o();
            }
            return true;
        }
        if (n1Var instanceof p) {
            p pVar = (p) n1Var;
            if (i16 == 0 && i17 == 0) {
                fi0 fi0Var = pVar.f279737d;
                if (fi0Var == null) {
                    m2.e("MicroMsg.WalletSuccPageAwardWidget", "modifyExposure end, response is null!!", null);
                    return true;
                }
                Object[] objArr = new Object[6];
                objArr[0] = Integer.valueOf(fi0Var.f399094d);
                objArr[1] = fi0Var.f399095e;
                LinkedList linkedList2 = fi0Var.f399096f;
                objArr[2] = linkedList2;
                objArr[3] = Integer.valueOf(fi0Var.f399097g);
                a aVar4 = fi0Var.f399098h;
                objArr[4] = aVar4;
                objArr[5] = Integer.valueOf(aVar4 != null ? aVar4.f231558f : 0);
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "modifyExposure, ret_code: %s, ret_msg: %s, single_exposure_info_list: %s, is_show_btn: %s, btn_info: %s, btn_op_type: %s", objArr);
                if (fi0Var.f399094d == 0) {
                    c cVar2 = this.f170707p;
                    cVar2.f231569d = linkedList2;
                    cVar2.f231572g = fi0Var.f399097g;
                    a aVar5 = cVar2.f231573h;
                    int i27 = aVar5 != null ? aVar5.f231558f : 0;
                    a aVar6 = fi0Var.f399098h;
                    if (aVar6 != null) {
                        cVar2.f231573h = aVar6;
                        if (aVar6 != null && aVar6.f231558f == 4) {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "update exposureInfo, new btn_op_type is 4", null);
                            this.f170707p.f231573h.f231558f = i27;
                        }
                    }
                    m2.j("MicroMsg.WalletSuccPageAwardWidget", "after modify, exposureInfo: %s", f(this.f170707p));
                    i();
                }
            }
            this.f170712u = false;
            return true;
        }
        if (!(n1Var instanceof m)) {
            return false;
        }
        m mVar = (m) n1Var;
        if (i16 == 0 && i17 == 0) {
            cc0 cc0Var = mVar.f279720d;
            if (cc0Var == null) {
                m2.e("MicroMsg.WalletSuccPageAwardWidget", "drawLottery end, response is null!!", null);
                return true;
            }
            Object[] objArr2 = new Object[4];
            objArr2[0] = Integer.valueOf(cc0Var.f396302d);
            objArr2[1] = cc0Var.f396303e;
            c cVar3 = cc0Var.f396304f;
            objArr2[2] = cVar3;
            Object obj = str2;
            if (cVar3 != null) {
                obj = cVar3.f231569d;
            }
            objArr2[3] = obj;
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "drawLottery end, retcode: %s, retmsg: %s, exposure_info: %s, single_exposure_info_list: %s", objArr2);
            c cVar4 = cc0Var.f396304f;
            if (cVar4 == null || (linkedList = cVar4.f231569d) == null || linkedList.size() <= 0) {
                o();
            } else {
                Object[] objArr3 = new Object[3];
                c cVar5 = cc0Var.f396304f;
                objArr3[0] = cVar5;
                a aVar7 = cVar5.f231573h;
                objArr3[1] = aVar7;
                objArr3[2] = Integer.valueOf(aVar7 != null ? aVar7.f231558f : 0);
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "drawLottery end, exposureInfo: %s, btninfo: %s, btn_op_type: %s", objArr3);
                a aVar8 = this.f170707p.f231573h;
                int i28 = aVar8 != null ? aVar8.f231558f : 0;
                c cVar6 = cc0Var.f396304f;
                this.f170707p = cVar6;
                a aVar9 = cVar6.f231573h;
                if (aVar9 != null && aVar9 != null && aVar9.f231558f == 4) {
                    m2.j("MicroMsg.WalletSuccPageAwardWidget", "update exposureInfo, new btn_op_type is 4", null);
                    this.f170707p.f231573h.f231558f = i28;
                }
                m();
            }
        } else {
            o();
        }
        return true;
    }

    public final void m() throws Resources.NotFoundException {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "setViewByData, exposureInfo: %s, isFirstShow: %s", f(this.f170707p), Boolean.valueOf(this.f170714w));
        c cVar = this.f170707p;
        if (cVar == null) {
            m2.e("MicroMsg.WalletSuccPageAwardWidget", "setViewByData, exposureInfo is null!", null);
            return;
        }
        m2.o("MicroMsg.WalletSuccPageAwardWidget", "setViewByData, user_operation_type: %s, single_exposure_info_list size: %s, isClickH5OrTinyApp: %s", Integer.valueOf(cVar.f231575m), Integer.valueOf(this.f170707p.f231569d.size()), Boolean.valueOf(this.f170712u));
        c cVar2 = this.f170707p;
        int i16 = cVar2.f231575m;
        if (i16 < 1 || i16 > 5 || !e(cVar2)) {
            return;
        }
        int i17 = this.f170707p.f231575m;
        if (i17 == 4) {
            i();
            if (this.f170705n.getVisibility() != 8) {
                this.f170705n.setVisibility(8);
                this.f170705n.a();
            }
            if (this.f170706o.getVisibility() != 8) {
                this.f170706o.setVisibility(8);
                this.f170706o.a();
            }
        } else if (i17 == 1 || i17 == 2 || i17 == 3) {
            i();
            if (this.f170706o.getVisibility() != 8) {
                this.f170706o.setVisibility(8);
                this.f170706o.a();
            }
            if (this.f170705n.getVisibility() != 0) {
                this.f170705n.setVisibility(0);
                this.f170705n.post(new x1(this));
            }
        } else if (i17 == 5) {
            i();
            if (this.f170705n.getVisibility() != 8) {
                this.f170705n.setVisibility(8);
                this.f170705n.a();
            }
            fl5.b bVar = this.f170707p.f231579q;
            if (bVar != null) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "setWithNewShakeView, op_type: %s", Integer.valueOf(bVar.f231566h));
                fl5.b bVar2 = this.f170707p.f231579q;
                int i18 = bVar2.f231566h;
                if (i18 != 1) {
                    q3 q3Var = this.f170717z;
                    if (i18 == 2) {
                        g gVar = bVar2.f231562d;
                        if (gVar != null) {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "setWithNewShakeView, jump tiny app, userName: %s, path: %s, version: %s", gVar.f231607d, gVar.f231608e, Integer.valueOf(gVar.f231609f));
                            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                            String str = gVar.f231607d;
                            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                            jxVar.f213336a = str;
                            String str2 = gVar.f231608e;
                            if (str2 == null) {
                                str2 = "";
                            }
                            jxVar.f213337b = str2;
                            jxVar.f213339d = d.CTRL_INDEX;
                            jxVar.f213340e = this.f170709r;
                            jxVar.f213338c = 0;
                            int i19 = gVar.f231609f;
                            if (i19 > 0) {
                                jxVar.f213344i = i19;
                            }
                            jxVar.f213341f = this.f170710s;
                            startAppBrandUIFromOuterEvent.e();
                            this.f170712u = true;
                            this.A = false;
                            q3Var.postDelayed(new a2(this), 3000L);
                        }
                    } else if (i18 == 3) {
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "setWithNewShakeView, goto h5, url: %s", bVar2.f231563e);
                        com.tencent.mm.wallet_core.ui.r1.Y(this.f170710s, this.f170707p.f231579q.f231563e, false);
                        this.f170712u = true;
                        this.A = false;
                        q3Var.postDelayed(new b2(this), 3000L);
                    } else if (i18 != 4) {
                        this.f170706o.setVisibility(8);
                        this.f170706o.a();
                    } else {
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "setWithNewShakeView, directly show info", null);
                        this.f170705n.setVisibility(8);
                        this.f170705n.a();
                        this.f170706o.setVisibility(8);
                        this.f170706o.a();
                    }
                } else {
                    if (this.f170706o.getVisibility() != 0) {
                        this.f170706o.setVisibility(0);
                        this.f170706o.post(new xf4.y1(this));
                    }
                    this.f170706o.a();
                    if (!x8.K0(this.f170707p.f231579q.f231564f)) {
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "animation_wording: %s", this.f170707p.f231579q.f231564f);
                        this.f170706o.setShakeHintWording(this.f170707p.f231579q.f231564f);
                    }
                    if (!x8.K0(this.f170707p.f231579q.f231565g)) {
                        try {
                            m2.j("MicroMsg.WalletSuccPageAwardWidget", "animation_wording_color: %s", this.f170707p.f231579q.f231565g);
                            this.f170706o.setShakeHintWordingColor(y1.b(this.f170707p.f231579q.f231565g, true));
                        } catch (Exception e16) {
                            m2.n("MicroMsg.WalletSuccPageAwardWidget", e16, "parse animation_wording_color %s error %s", this.f170707p.f231579q.f231565g, e16.getMessage());
                        }
                    }
                    if (!x8.K0(this.f170707p.f231579q.f231567i)) {
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "after_animation_wording: %s", this.f170707p.f231579q.f231567i);
                        this.f170706o.setAfterHintWording(this.f170707p.f231579q.f231567i);
                    }
                    if (!x8.K0(this.f170707p.f231579q.f231568m)) {
                        m2.j("MicroMsg.WalletSuccPageAwardWidget", "after_animation_wording_color: %s", this.f170707p.f231579q.f231568m);
                        try {
                            this.f170706o.setAfterHintWordingColor(y1.b(this.f170707p.f231579q.f231568m, true));
                        } catch (Exception e17) {
                            m2.n("MicroMsg.WalletSuccPageAwardWidget", e17, "parse after_animation_wording_color %s error %s", this.f170707p.f231579q.f231568m, e17.getMessage());
                        }
                    }
                    this.f170706o.setShakeOrClickCallback(new z1(this));
                    WalletAwardShakeAnimView walletAwardShakeAnimView = this.f170706o;
                    walletAwardShakeAnimView.getClass();
                    m2.j("MicroMsg.WalletAwardShakeAnimView", "startShake", null);
                    wp4.d dVar = new wp4.d(walletAwardShakeAnimView.getContext());
                    walletAwardShakeAnimView.f170670f = dVar;
                    dVar.b(new u(walletAwardShakeAnimView));
                    boolean z16 = x8.f182599a;
                    walletAwardShakeAnimView.f170671g = SystemClock.elapsedRealtime();
                    walletAwardShakeAnimView.setOnClickListener(new v(walletAwardShakeAnimView));
                    Runnable runnable = walletAwardShakeAnimView.f170680s;
                    x3.l(runnable);
                    x3.i(runnable, 3000L);
                }
            } else {
                this.f170706o.setVisibility(8);
                this.f170706o.a();
            }
        }
        if (this.f170714w || this.f170712u) {
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = 3;
            objArr[1] = Integer.valueOf(this.f170712u ? 2 : 1);
            g0Var.c(15225, objArr);
        }
        this.f170714w = false;
    }

    public void n(WalletBaseUI walletBaseUI, c cVar, String str, boolean z16, ImageView imageView) {
        Object[] objArr = new Object[5];
        objArr[0] = f(cVar);
        objArr[1] = Boolean.valueOf(cVar == null || cVar.f231577o == null);
        objArr[2] = Boolean.valueOf(imageView == null);
        objArr[3] = Boolean.valueOf(this.f170712u);
        objArr[4] = Boolean.valueOf(z16);
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "setWidgetData, exposureInfo: %s, layerInfo==null: %s, hostUIBackgroundView==null:%s, isClickH5OrTinyApp: %s, isF2F: %s", objArr);
        this.f170710s = walletBaseUI;
        this.f170707p = cVar;
        this.f170711t = z16;
        this.f170709r = str;
        this.f170704m = imageView;
        m();
    }

    public final void o() {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "showNetFailedView", null);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f170699e.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f170700f.getLayoutParams();
        layoutParams.addRule(15, -1);
        layoutParams2.addRule(15, 0);
        this.f170699e.setLayoutParams(layoutParams);
        this.f170700f.setLayoutParams(layoutParams2);
        this.f170699e.setVisibility(0);
        this.f170700f.setVisibility(8);
        this.f170699e.setText(R.string.kzx);
        this.f170699e.setTextColor(getResources().getColor(R.color.a0c));
        this.f170700f.setTextColor(getResources().getColor(R.color.tk));
        this.f170703i.setVisibility(8);
        View viewFindViewById = findViewById(R.id.kks);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "showNetFailedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "showNetFailedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.kkt);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "showNetFailedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget", "showNetFailedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f170701g.setVisibility(8);
        this.f170698d.setVisibility(0);
        this.f170698d.setImageResource(R.drawable.chx);
        this.f170705n.setVisibility(8);
        this.f170705n.a();
        this.f170706o.setVisibility(8);
        this.f170706o.a();
    }

    public final void p() {
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "updateViewAfterMiniAppReturn", null);
        fl5.b bVar = this.f170707p.f231579q;
        if (bVar != null && bVar.f231566h != 1) {
            this.f170705n.setVisibility(8);
            this.f170705n.a();
            this.f170706o.setVisibility(8);
            this.f170706o.a();
        }
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "tryDoModifyExposure, isClickH5OrTinyApp: %s", Boolean.valueOf(this.f170712u));
        if (this.f170712u) {
            this.f170710s.doSceneProgress(new p(this.f170707p.f231574i, this.f170711t), false);
        }
    }

    public WalletSuccPageAwardWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170712u = false;
        this.f170713v = false;
        this.f170714w = true;
        this.f170715x = false;
        this.f170716y = null;
        this.f170717z = new q3(Looper.getMainLooper());
        this.A = false;
        h(context);
    }
}
