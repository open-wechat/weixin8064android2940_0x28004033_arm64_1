package com.tencent.mm.plugin.remittance.mobile.ui;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecord$HisRcvrParcel;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wq4.cc6;
import wq4.fl4;
import wq4.kt3;
import wq4.wb6;
import wq4.xm3;
import wq4.yb6;

/* loaded from: classes10.dex */
public class MobileRemitNumberInputUI extends MobileRemitBaseUI {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f147266w = 0;

    /* renamed from: e, reason: collision with root package name */
    public InputPanelFrameLayout f147267e;

    /* renamed from: f, reason: collision with root package name */
    public RelativeLayout f147268f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f147269g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f147270h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f147271i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f147272m;

    /* renamed from: n, reason: collision with root package name */
    public WalletFormView f147273n;

    /* renamed from: o, reason: collision with root package name */
    public Button f147274o;

    /* renamed from: p, reason: collision with root package name */
    public View f147275p;

    /* renamed from: q, reason: collision with root package name */
    public View f147276q;

    /* renamed from: r, reason: collision with root package name */
    public WcPayBannerView f147277r;

    /* renamed from: s, reason: collision with root package name */
    public cc6 f147278s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f147279t;

    /* renamed from: u, reason: collision with root package name */
    public int f147280u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f147281v;

    public final void M6(boolean z16) {
        int height = ((WindowManager) getSystemService("window")).getDefaultDisplay().getHeight();
        int iB = is4.a.b(getContext(), 96);
        int iB2 = is4.a.b(getContext(), 64);
        int iB3 = is4.a.b(getContext(), 48);
        int iB4 = is4.a.b(getContext(), 40);
        int iJ = (height - nk.j(getContext())) - qo4.l1.a(getContext());
        if (z16) {
            iB = iB2;
        }
        int i16 = iJ - iB4;
        int i17 = this.f147280u;
        int bottom = (i16 - i17) - iB;
        if ((i16 - i17) - iB < this.f147275p.getBottom() + iB3) {
            bottom = this.f147275p.getBottom() + iB3;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f147276q.getTop(), bottom);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new r4.b());
        valueAnimatorOfFloat.setDuration(175L);
        final WeakReference weakReference = new WeakReference(this.f147276q);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitNumberInputUI$$a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i18 = MobileRemitNumberInputUI.f147266w;
                int iIntValue = ((Float) valueAnimator.getAnimatedValue()).intValue();
                View view = (View) weakReference.get();
                if (view != null) {
                    view.layout(left, iIntValue, view.getWidth() + left, view.getHeight() + iIntValue);
                }
            }
        });
        valueAnimatorOfFloat.addListener(new a0(this, weakReference, bottom));
        valueAnimatorOfFloat.start();
    }

    public final void N6() {
        String string;
        String string2;
        Object[] objArr = new Object[1];
        cc6 cc6Var = this.f147278s;
        int i16 = zk3.d.f445909u;
        if (cc6Var == null) {
            string2 = "TransferPhoneHomePageResp{null}";
        } else {
            StringBuilder sb6 = new StringBuilder("TransferPhoneHomePageResp{ret_code=");
            sb6.append(cc6Var.f396315d);
            sb6.append(", ret_msg='");
            sb6.append(cc6Var.f396316e);
            sb6.append("', title='");
            sb6.append(cc6Var.f396317f);
            sb6.append("', subtitle='");
            sb6.append(cc6Var.f396318g);
            sb6.append("', has_his_rcvr=");
            sb6.append(cc6Var.f396319h);
            sb6.append(", menu=");
            LinkedList linkedList = cc6Var.f396320i;
            if (linkedList == null) {
                string = "LinkedList<JumpItem>{null}";
            } else {
                StringBuilder sb7 = new StringBuilder("LinkedList<JumpItem>{");
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    sb7.append(com.tencent.mm.wallet_core.model.f0.e((kt3) it.next()));
                    sb7.append(", ");
                }
                sb7.append("}");
                string = sb7.toString();
            }
            sb6.append(string);
            sb6.append(", announcement=");
            sb6.append(com.tencent.mm.wallet_core.model.f0.e(cc6Var.f396321m));
            sb6.append(", homepage_ext='");
            sb6.append(cc6Var.f396322n);
            sb6.append("'}");
            string2 = sb6.toString();
        }
        objArr[0] = string2;
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "updateView() mResponse:%s", objArr);
        if (this.f147278s == null) {
            this.f147268f.setVisibility(4);
            return;
        }
        this.f147268f.setVisibility(0);
        cc6 cc6Var2 = this.f147278s;
        fl4 fl4Var = cc6Var2.f396323o;
        if (fl4Var != null && fl4Var.f399148d == 1) {
            this.f147277r.setBannerData(fl4Var);
        } else if (cc6Var2.f396321m != null) {
            this.f147269g.setVisibility(0);
            this.f147270h.setText(this.f147278s.f396321m.f403433d);
            this.f147269g.setOnClickListener(new i0(this));
        } else {
            this.f147269g.setVisibility(8);
        }
        this.f147271i.setText(this.f147278s.f396317f);
        this.f147272m.setText(this.f147278s.f396318g);
        int i17 = this.f147278s.f396319h;
        if (i17 == 0) {
            this.f147273n.getInfoIv().setVisibility(8);
        } else if (i17 == 1) {
            this.f147273n.getInfoIv().setVisibility(0);
        }
        if (this.f147278s.f396320i.size() > 0) {
            addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new m0(this));
        } else {
            removeOptionMenu(0);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        try {
            hideVKB();
        } catch (Exception e16) {
            m2.e("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c27;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new b0(this));
        this.f147267e = (InputPanelFrameLayout) findViewById(R.id.m7j);
        this.f147268f = (RelativeLayout) findViewById(R.id.jnx);
        this.f147269g = (LinearLayout) findViewById(R.id.jnw);
        this.f147270h = (TextView) findViewById(R.id.af7);
        this.f147271i = (TextView) findViewById(R.id.jny);
        this.f147272m = (TextView) findViewById(R.id.jns);
        this.f147273n = (WalletFormView) findViewById(R.id.jnz);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f147277r = wcPayBannerView;
        wcPayBannerView.a();
        TextView titleTv = this.f147273n.getTitleTv();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) titleTv.getLayoutParams();
        layoutParams.width = -2;
        titleTv.setLayoutParams(layoutParams);
        TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) this.f147273n.getContentEt();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) tenpaySecureEditText.getLayoutParams();
        layoutParams2.leftMargin = is4.a.b(getContext(), 24);
        tenpaySecureEditText.setLayoutParams(layoutParams2);
        tenpaySecureEditText.setFocusable(true);
        WalletIconImageView infoIv = this.f147273n.getInfoIv();
        int color = getResources().getColor(R.color.FG_2);
        infoIv.f181579u = R.raw.icons_filled_close2;
        infoIv.f181580v = color;
        this.f147273n.getInfoIv().setIconContentDescription(getString(R.string.hhv));
        this.f147274o = (Button) findViewById(R.id.jnt);
        this.f147275p = findViewById(R.id.jnv);
        this.f147276q = findViewById(R.id.auj);
        this.f147267e.setExternalListener(new c0(this));
        this.f147274o.setEnabled(false);
        this.f147274o.setOnClickListener(new d0(this));
        this.f147273n.getInfoIv().setOnClickListener(new e0(this));
        this.f147273n.b(new f0(this));
        this.f147273n.getContentEt().requestFocus();
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        kt3 kt3VarA;
        super.onCreate(bundle);
        this.f147281v = getIntent().getStringExtra("key_content");
        overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        initView();
        if (!x8.K0(this.f147281v)) {
            this.f147273n.setText(this.f147281v);
            this.f147274o.setEnabled(true);
        }
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_MOBILE_REMITTANCE_HOME_PAGE_INFO_STRING_SYNC, "");
        x8.K0(str);
        if (!x8.K0(str)) {
            int i16 = zk3.d.f445909u;
            cc6 cc6Var = new cc6();
            try {
                JSONObject jSONObject = new JSONObject(str);
                cc6Var.f396315d = jSONObject.optInt("ret_code");
                cc6Var.f396316e = jSONObject.optString("ret_msg");
                cc6Var.f396317f = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                cc6Var.f396318g = jSONObject.optString("subtitle");
                cc6Var.f396319h = jSONObject.optInt("has_his_rcvr");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("menu");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i17 = 0; i17 < length; i17++) {
                        cc6Var.f396320i.add(com.tencent.mm.wallet_core.model.f0.a(jSONArrayOptJSONArray.getJSONObject(i17)));
                    }
                }
                try {
                    kt3VarA = com.tencent.mm.wallet_core.model.f0.a(new JSONObject(jSONObject.optString("announcement")));
                } catch (JSONException e16) {
                    m2.e("MicroMsg.JumpItemUtil", "createFromJSONObject() Exception:%s", e16.getMessage());
                    kt3VarA = null;
                }
                cc6Var.f396321m = kt3VarA;
                cc6Var.f396322n = jSONObject.optString("homepage_ext");
            } catch (JSONException e17) {
                m2.e("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "createFromJson() Exception:%s", e17.getMessage());
                cc6Var = null;
            }
            this.f147278s = cc6Var;
        }
        N6();
        boolean zK0 = x8.K0(str);
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "doNetSceneMobileRemitGetHomePage() isShowProgress:%s", Boolean.valueOf(zK0));
        this.f147279t = zK0;
        doSceneProgress(new zk3.d(true), zK0);
        addSceneEndListener(2952);
        addSceneEndListener(2993);
        addSceneEndListener(1495);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2952);
        removeSceneEndListener(2993);
        removeSceneEndListener(1495);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f147273n.getContentEt().clearFocus();
        hideVKB();
        this.f147267e.getInputPanelHelper().f429947j = false;
        this.f147280u = 0;
        M6(false);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f147267e.postDelayed(new g0(this, new WeakReference(this.f147273n)), 500L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        ArrayList arrayList;
        String string;
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof zk3.d) {
                if (this.f147279t) {
                    AppCompatActivity context = getContext();
                    if (x8.K0(str)) {
                        str = getString(R.string.kkk);
                    }
                    u7.makeText(context, str, 0).show();
                }
                return true;
            }
            if (!(n1Var instanceof zk3.f)) {
                boolean z16 = n1Var instanceof zk3.h;
            }
            if (i17 == 0) {
                AppCompatActivity context2 = getContext();
                if (x8.K0(str)) {
                    str = getString(R.string.gwx);
                }
                u7.makeText(context2, str, 0).show();
            }
            return true;
        }
        if (n1Var instanceof zk3.d) {
            cc6 cc6Var = ((zk3.d) n1Var).f445910t;
            cc6 cc6Var2 = cc6Var != null ? cc6Var : null;
            this.f147278s = cc6Var2;
            if (cc6Var2 != null && cc6Var2.f396315d == 0) {
                N6();
                r2 r2VarD = rg0.j1.u().d();
                y2 y2Var = y2.USERINFO_MOBILE_REMITTANCE_HOME_PAGE_INFO_STRING_SYNC;
                cc6 cc6Var3 = this.f147278s;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ret_code", cc6Var3.f396315d);
                    jSONObject.put("ret_msg", cc6Var3.f396316e);
                    jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, cc6Var3.f396317f);
                    jSONObject.put("subtitle", cc6Var3.f396318g);
                    jSONObject.put("has_his_rcvr", cc6Var3.f396319h);
                    LinkedList linkedList = cc6Var3.f396320i;
                    if (linkedList != null) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(com.tencent.mm.wallet_core.model.f0.b((kt3) it.next()));
                        }
                        jSONObject.put("menu", jSONArray);
                    }
                    jSONObject.put("announcement", cc6Var3.f396321m);
                    jSONObject.put("homepage_ext", cc6Var3.f396322n);
                    string = jSONObject.toString();
                } catch (JSONException e16) {
                    m2.e("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "getJsonStrFromHomePageInfo() Exception: %s", e16.getMessage());
                    string = "";
                }
                r2VarD.x(y2Var, string);
            } else if (this.f147279t) {
                AppCompatActivity context3 = getContext();
                cc6 cc6Var4 = this.f147278s;
                u7.makeText(context3, (cc6Var4 == null || x8.K0(cc6Var4.f396316e)) ? getString(R.string.kkk) : this.f147278s.f396316e, 0).show();
            }
        } else if (n1Var instanceof zk3.f) {
            wb6 wb6Var = ((zk3.f) n1Var).f445912t;
            if (wb6Var == null) {
                wb6Var = null;
            }
            if (wb6Var == null || wb6Var.f413274d != 0) {
                u7.makeText(getContext(), (wb6Var == null || x8.K0(wb6Var.f413275e)) ? getString(R.string.kkk) : wb6Var.f413275e, 0).show();
            } else {
                Intent intent = new Intent();
                intent.putExtra("key_homepage_ext", this.f147278s.f396322n);
                intent.putExtra("key_finish", wb6Var.f413277g);
                intent.putExtra("key_last_id", wb6Var.f413278h);
                LinkedList linkedList2 = wb6Var.f413276f;
                if (linkedList2 == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    Iterator it5 = linkedList2.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(new NetSceneMobileRemitGetRecord$HisRcvrParcel((xm3) it5.next()));
                    }
                }
                intent.putExtra("key_history_record", arrayList);
                oq4.l.j(getContext(), "remittance", ".mobile.ui.MobileRemitHistoryRecodUI", intent, null);
                m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "TransferPhoneGetHisRcvrsResp finish:%s lastId:%s hisRecord.size:%s", Boolean.valueOf(wb6Var.f413277g), wb6Var.f413278h, Integer.valueOf(linkedList2.size()));
            }
        } else if (n1Var instanceof zk3.h) {
            zk3.h hVar = (zk3.h) n1Var;
            yb6 yb6Var = hVar.f445916v;
            if (yb6Var == null) {
                yb6Var = null;
            }
            if (yb6Var == null) {
                m2.e("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "NetSceneMobileRemitGetRecvInfo rcvrResp is null", null);
                return true;
            }
            m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "NetSceneMobileRemitGetRecvInfo phone:%s ret_code:%s ret_msg:%s", hVar.f445915u, Integer.valueOf(yb6Var.f415086d), yb6Var.f415087e);
            if (yb6Var.f415086d == 0) {
                if (yb6Var.f415089g != null) {
                    m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "show remark or nickname change dialog!", null);
                    com.tencent.mm.wallet_core.model.f0.d(this, yb6Var.f415089g, null, new n0(this, yb6Var));
                } else if (yb6Var.f415102w != null) {
                    m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "show free oneself from dialog!", null);
                    com.tencent.mm.wallet_core.model.f0.d(this, yb6Var.f415102w, null, new z(this, yb6Var));
                } else {
                    al3.b.a(getContext(), yb6Var);
                }
                return true;
            }
            if (yb6Var.f415088f == 1) {
                m2.s("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "why here???", null);
            }
            tw4.e1.D(getContext(), x8.K0(yb6Var.f415087e) ? getString(R.string.kkk) : yb6Var.f415087e, "", getResources().getString(R.string.gww), false, null).show();
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(o0.class);
    }
}
