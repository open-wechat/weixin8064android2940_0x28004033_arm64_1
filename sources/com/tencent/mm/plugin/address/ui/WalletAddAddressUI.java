package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.InputPanelRelativeLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import tw4.d5;
import wq4.oh5;
import wq4.y65;

@tw4.a(1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/address/ui/WalletAddAddressUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ly45/v;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public final class WalletAddAddressUI extends MMActivity implements y45.v {
    public static final /* synthetic */ int G = 0;
    public AddrItemView A;
    public AddrItemView B;
    public AddrItemView C;
    public WeButton D;
    public d5 E;

    /* renamed from: e, reason: collision with root package name */
    public int f70095e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f70096f;

    /* renamed from: g, reason: collision with root package name */
    public m1 f70097g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f70098h;

    /* renamed from: i, reason: collision with root package name */
    public int f70099i;

    /* renamed from: n, reason: collision with root package name */
    public InputPanelRelativeLayout f70101n;

    /* renamed from: o, reason: collision with root package name */
    public MMScrollView f70102o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f70103p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f70104q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f70105r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f70106s;

    /* renamed from: t, reason: collision with root package name */
    public MMEditText f70107t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f70108u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f70109v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f70110w;

    /* renamed from: x, reason: collision with root package name */
    public View f70111x;

    /* renamed from: y, reason: collision with root package name */
    public View f70112y;

    /* renamed from: z, reason: collision with root package name */
    public AddrItemView f70113z;

    /* renamed from: m, reason: collision with root package name */
    public final Map f70100m = new HashMap();
    public final n2 F = new n2(this);

    public static final void K6(WalletAddAddressUI walletAddAddressUI, int i16, int i17, String str) {
        walletAddAddressUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "doCgiCallback, errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        if (i16 != 0 || i17 != 0) {
            switch (i17) {
                case -3104:
                case -3103:
                case -3102:
                    tw4.e1.s(walletAddAddressUI, str, "", p1.f70240d);
                    break;
                case -3101:
                default:
                    tw4.e1.o(walletAddAddressUI, R.string.do_res_0x7f1000fe, 0, false, q1.f70244d);
                    break;
                case -3100:
                    tw4.e1.o(walletAddAddressUI, R.string.f45832dq, 0, false, new o1(walletAddAddressUI));
                    break;
            }
            return;
        }
        q01.a aVar = m01.l.fa().f315816a;
        if (aVar.f332027d.isEmpty()) {
            walletAddAddressUI.setResult(0);
            walletAddAddressUI.finish();
        }
        q01.b bVar = (q01.b) aVar.f332027d.getFirst();
        if (bVar == null) {
            walletAddAddressUI.setResult(0);
            walletAddAddressUI.finish();
        }
        walletAddAddressUI.setResult(-1, r01.a.a(bVar));
        walletAddAddressUI.finish();
    }

    public static final y65 L6(WalletAddAddressUI walletAddAddressUI, q01.b bVar) {
        walletAddAddressUI.getClass();
        y65 y65Var = new y65();
        y65Var.f414954d = bVar.f332028d;
        oh5 oh5Var = new oh5();
        String str = bVar.f332031g;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        y65Var.f414957g = oh5Var;
        oh5 oh5Var2 = new oh5();
        String str2 = bVar.f332029e;
        if (str2 == null) {
            str2 = "";
        }
        oh5Var2.f406577d = str2;
        oh5Var2.f406578e = true;
        y65Var.f414955e = oh5Var2;
        oh5 oh5Var3 = new oh5();
        String str3 = bVar.f332034m;
        if (str3 == null) {
            str3 = "";
        }
        oh5Var3.f406577d = str3;
        oh5Var3.f406578e = true;
        y65Var.f414960m = oh5Var3;
        oh5 oh5Var4 = new oh5();
        String str4 = bVar.f332032h;
        if (str4 == null) {
            str4 = "";
        }
        oh5Var4.f406577d = str4;
        oh5Var4.f406578e = true;
        y65Var.f414958h = oh5Var4;
        oh5 oh5Var5 = new oh5();
        String str5 = bVar.f332038q;
        if (str5 == null) {
            str5 = "";
        }
        oh5Var5.f406577d = str5;
        oh5Var5.f406578e = true;
        y65Var.f414964q = oh5Var5;
        oh5 oh5Var6 = new oh5();
        String str6 = bVar.f332035n;
        if (str6 == null) {
            str6 = "";
        }
        oh5Var6.f406577d = str6;
        oh5Var6.f406578e = true;
        y65Var.f414961n = oh5Var6;
        oh5 oh5Var7 = new oh5();
        String str7 = bVar.f332036o;
        if (str7 == null) {
            str7 = "";
        }
        oh5Var7.f406577d = str7;
        oh5Var7.f406578e = true;
        y65Var.f414962o = oh5Var7;
        oh5 oh5Var8 = new oh5();
        String str8 = bVar.f332030f;
        if (str8 == null) {
            str8 = "";
        }
        oh5Var8.f406577d = str8;
        oh5Var8.f406578e = true;
        y65Var.f414956f = oh5Var8;
        oh5 oh5Var9 = new oh5();
        String str9 = bVar.f332033i;
        if (str9 == null) {
            str9 = "";
        }
        oh5Var9.f406577d = str9;
        oh5Var9.f406578e = true;
        y65Var.f414959i = oh5Var9;
        oh5 oh5Var10 = new oh5();
        String str10 = bVar.f332037p;
        if (str10 == null) {
            str10 = "";
        }
        oh5Var10.f406577d = str10;
        oh5Var10.f406578e = true;
        y65Var.f414963p = oh5Var10;
        oh5 oh5Var11 = new oh5();
        String str11 = bVar.f332039r;
        oh5Var11.f406577d = str11 != null ? str11 : "";
        oh5Var11.f406578e = true;
        y65Var.f414965r = oh5Var11;
        return y65Var;
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        this.f70098h = z16;
        this.f70099i = i16;
        P6(z16, i16);
    }

    public final void M6() {
        q01.b bVarA = this.f70095e != 0 ? m01.l.fa().a(this.f70095e) : new q01.b();
        q01.b bVarN6 = N6();
        String str = bVarA.f332039r;
        if (str == null || str.length() == 0) {
            bVarN6.f332039r = "86";
        }
        if (bVarN6.compareContent(bVarA) || !O6()) {
            setResult(0);
            finish();
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
        r1Var.g(getString(R.string.f45836du));
        r1Var.n(getString(R.string.mcv));
        r1Var.j(getString(R.string.mcu));
        r1Var.b(new n1(this));
        r1Var.o();
    }

    public final q01.b N6() {
        q01.b bVar = new q01.b();
        if (this.f70095e != 0) {
            bVar.parseFrom(m01.l.fa().a(this.f70095e).toByteArrayOrNull());
        }
        AddrItemView addrItemView = this.f70113z;
        if (addrItemView == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        List listB0 = wk5.n0.b0(addrItemView.getText(), new String[]{" "}, false, 0, 6, null);
        String str = (String) ph5.n0.Y(listB0, 0);
        if (str == null) {
            str = "";
        }
        bVar.f332030f = str;
        String str2 = (String) ph5.n0.Y(listB0, 1);
        if (str2 == null) {
            str2 = "";
        }
        bVar.f332031g = str2;
        String str3 = (String) ph5.n0.Y(listB0, 2);
        if (str3 == null) {
            str3 = "";
        }
        bVar.f332032h = str3;
        String str4 = (String) ph5.n0.Y(listB0, 3);
        bVar.f332038q = str4 != null ? str4 : "";
        AddrItemView addrItemView2 = this.A;
        if (addrItemView2 == null) {
            kotlin.jvm.internal.o.o("addrDetailed");
            throw null;
        }
        bVar.f332034m = addrItemView2.getText();
        AddrItemView addrItemView3 = this.B;
        if (addrItemView3 == null) {
            kotlin.jvm.internal.o.o("addrName");
            throw null;
        }
        bVar.f332035n = addrItemView3.getText();
        AddrItemView addrItemView4 = this.C;
        if (addrItemView4 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        bVar.f332036o = addrItemView4.getText();
        AddrItemView addrItemView5 = this.C;
        if (addrItemView5 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        bVar.f332039r = addrItemView5.getCode();
        while (true) {
            String tCountryCode = bVar.f332039r;
            kotlin.jvm.internal.o.f(tCountryCode, "tCountryCode");
            if (!wk5.i0.w(tCountryCode, "+", false)) {
                return bVar;
            }
            String tCountryCode2 = bVar.f332039r;
            kotlin.jvm.internal.o.f(tCountryCode2, "tCountryCode");
            String strSubstring = tCountryCode2.substring(1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            bVar.f332039r = strSubstring;
        }
    }

    public final boolean O6() {
        AddrItemView[] addrItemViewArr = new AddrItemView[4];
        AddrItemView addrItemView = this.f70113z;
        if (addrItemView == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        addrItemViewArr[0] = addrItemView;
        AddrItemView addrItemView2 = this.A;
        if (addrItemView2 == null) {
            kotlin.jvm.internal.o.o("addrDetailed");
            throw null;
        }
        addrItemViewArr[1] = addrItemView2;
        AddrItemView addrItemView3 = this.B;
        if (addrItemView3 == null) {
            kotlin.jvm.internal.o.o("addrName");
            throw null;
        }
        addrItemViewArr[2] = addrItemView3;
        AddrItemView addrItemView4 = this.C;
        if (addrItemView4 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        addrItemViewArr[3] = addrItemView4;
        Iterator it = ph5.c0.i(addrItemViewArr).iterator();
        while (it.hasNext()) {
            if (((AddrItemView) it.next()).a() != 0) {
                return false;
            }
        }
        return true;
    }

    public final void P6(boolean z16, int i16) {
        AddrItemView addrItemView;
        int bottom;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f39468s64);
        int dimensionPixelSize = z16 ? i16 + getResources().getDimensionPixelSize(R.dimen.f36518cz) : getResources().getDimensionPixelSize(R.dimen.f36547ds);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), dimensionPixelSize);
        AddrItemView addrItemView2 = this.C;
        if (addrItemView2 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        if (addrItemView2.hasFocus()) {
            addrItemView = this.C;
            if (addrItemView == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
        } else {
            AddrItemView addrItemView3 = this.B;
            if (addrItemView3 == null) {
                kotlin.jvm.internal.o.o("addrName");
                throw null;
            }
            if (addrItemView3.hasFocus()) {
                addrItemView = this.B;
                if (addrItemView == null) {
                    kotlin.jvm.internal.o.o("addrName");
                    throw null;
                }
            } else {
                AddrItemView addrItemView4 = this.A;
                if (addrItemView4 == null) {
                    kotlin.jvm.internal.o.o("addrDetailed");
                    throw null;
                }
                if (addrItemView4.hasFocus()) {
                    addrItemView = this.A;
                    if (addrItemView == null) {
                        kotlin.jvm.internal.o.o("addrDetailed");
                        throw null;
                    }
                } else {
                    AddrItemView addrItemView5 = this.f70113z;
                    if (addrItemView5 == null) {
                        kotlin.jvm.internal.o.o("addrRegion");
                        throw null;
                    }
                    if (addrItemView5.hasFocus()) {
                        addrItemView = this.f70113z;
                        if (addrItemView == null) {
                            kotlin.jvm.internal.o.o("addrRegion");
                            throw null;
                        }
                    } else {
                        addrItemView = null;
                    }
                }
            }
        }
        int height = 0;
        if (addrItemView != null) {
            AddrItemView addrItemView6 = this.C;
            if (addrItemView6 == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
            bottom = addrItemView6.getBottom() - addrItemView.getBottom();
        } else {
            AddrItemView addrItemView7 = this.C;
            if (addrItemView7 == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
            int bottom2 = addrItemView7.getBottom();
            MMEditText mMEditText = this.f70107t;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("addrCaptureET");
                throw null;
            }
            bottom = bottom2 - mMEditText.getBottom();
        }
        View viewFindViewById = findViewById(R.id.s8d);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (z16) {
            WeButton weButton = this.D;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("addrFinish");
                throw null;
            }
            height = ((dimensionPixelSize + weButton.getHeight()) + getResources().getDimensionPixelSize(R.dimen.f36474bu)) - bottom;
        }
        layoutParams.height = height;
        viewFindViewById.setLayoutParams(layoutParams);
        MMScrollView mMScrollView = this.f70102o;
        if (mMScrollView != null) {
            mMScrollView.post(new k2(this));
        } else {
            kotlin.jvm.internal.o.o("addrContainerSV");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceUIMode() {
        if ((getIntent() != null) && getIntent().getBooleanExtra("force_light_mode", false)) {
            return 2;
        }
        return super.getForceUIMode();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isHideVKBWhenScroll() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17, null);
        if (i17 != -1) {
            if (i17 != 100) {
                return;
            }
            kotlin.jvm.internal.o.d(intent);
            String stringExtra = intent.getStringExtra("couttry_code");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "86";
            }
            AddrItemView addrItemView = this.C;
            if (addrItemView == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
            addrItemView.setCode("+".concat(stringExtra));
        }
        if (i16 == 1) {
            String stringExtra2 = intent != null ? intent.getStringExtra("karea_result") : null;
            if (stringExtra2 == null || stringExtra2.length() == 0) {
                return;
            }
            AddrItemView addrItemView2 = this.f70113z;
            if (addrItemView2 != null) {
                addrItemView2.setText(stringExtra2);
                return;
            } else {
                kotlin.jvm.internal.o.o("addrRegion");
                throw null;
            }
        }
        if (i16 != 2) {
            return;
        }
        Addr addr = intent != null ? (Addr) intent.getParcelableExtra("key_pick_addr") : null;
        if (addr != null) {
            String str = addr.f66777h;
            if (str == null || str.length() == 0) {
                str = addr.f66776g;
            }
            RcptItem rcptItemH = m01.l.fa().h(addr.f66775f, str, addr.f66778i, addr.f66782p);
            if (rcptItemH != null) {
                String strE0 = ph5.n0.e0(new ph5.l1(vk5.d0.v(vk5.d0.n(vk5.v.e(rcptItemH, o2.f70233d), p2.f70241d))), " ", null, null, 0, null, null, 62, null);
                AddrItemView addrItemView3 = this.f70113z;
                if (addrItemView3 == null) {
                    kotlin.jvm.internal.o.o("addrRegion");
                    throw null;
                }
                addrItemView3.setText(strE0);
            } else {
                AddrItemView addrItemView4 = this.f70113z;
                if (addrItemView4 == null) {
                    kotlin.jvm.internal.o.o("addrRegion");
                    throw null;
                }
                addrItemView4.setText("");
            }
            String strC = addr.c();
            kotlin.jvm.internal.o.f(strC, "getPoiName(...)");
            if (strC.length() == 0) {
                String str2 = addr.f66773d;
                if (!(str2 == null || str2.length() == 0)) {
                    AddrItemView addrItemView5 = this.A;
                    if (addrItemView5 == null) {
                        kotlin.jvm.internal.o.o("addrDetailed");
                        throw null;
                    }
                    String address = addr.f66773d;
                    kotlin.jvm.internal.o.f(address, "address");
                    addrItemView5.setText(address);
                    return;
                }
            }
            AddrItemView addrItemView6 = this.A;
            if (addrItemView6 == null) {
                kotlin.jvm.internal.o.o("addrDetailed");
                throw null;
            }
            String[] strArr = new String[4];
            String str3 = addr.f66779m;
            if (!(!(str3 == null || str3.length() == 0))) {
                str3 = null;
            }
            strArr[0] = str3;
            String str4 = addr.f66780n;
            if (!(!(str4 == null || str4.length() == 0))) {
                str4 = null;
            }
            strArr[1] = str4;
            String str5 = addr.f66781o;
            if (!(!(str5 == null || str5.length() == 0))) {
                str5 = null;
            }
            strArr[2] = str5;
            String strC2 = addr.c();
            strArr[3] = (strC2 == null || strC2.length() == 0) ^ true ? strC2 : null;
            addrItemView6.setText(ph5.n0.e0(ph5.z.G(strArr), " ", null, null, 0, null, null, 62, null));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.f70095e = getIntent().getIntExtra("address_id", 0);
        this.f70096f = getIntent().getBooleanExtra("force_light_mode", false);
        HashMap map = (HashMap) this.f70100m;
        map.put("address_edit_status", Integer.valueOf(this.f70095e == 0 ? 2 : 1));
        map.put("enter_scene_address", Integer.valueOf(getIntent().getIntExtra("enter_scene_address", 0)));
        map.put("page_state", Integer.valueOf(getIntent().getIntExtra("page_state", 1)));
        if (this.f70096f) {
            androidx.appcompat.app.o.f5052d = 1;
        }
        super.onCreate(bundle);
        m01.l.fa().f();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.u5s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        InputPanelRelativeLayout inputPanelRelativeLayout = (InputPanelRelativeLayout) viewFindViewById;
        this.f70101n = inputPanelRelativeLayout;
        LinkedList linkedList = (LinkedList) inputPanelRelativeLayout.f197877e;
        if (linkedList.contains(this)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelRelativeLayout", "listener already added", null);
        } else {
            linkedList.add(this);
        }
        View viewFindViewById2 = findViewById(R.id.s2m);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f70102o = (MMScrollView) viewFindViewById2;
        getController().t0(new f2(this), this.f70095e == 0 ? R.raw.actionbar_icon_dark_close : 0);
        View viewFindViewById3 = findViewById(R.id.s_y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f70103p = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rup);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f70104q = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rqk);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f70105r = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f39465rt2);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f70106s = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.rt9);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f70107t = (MMEditText) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.rme);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f70108u = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.s2k);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f70109v = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.rvu);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f70110w = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.rtm);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f70111x = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.rt_);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f70112y = viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.s_3);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f70113z = (AddrItemView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.f39466s61);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.A = (AddrItemView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.f39470m9);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.B = (AddrItemView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.s6e);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.C = (AddrItemView) viewFindViewById16;
        MMEditText mMEditText = this.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText.setHint(getString(R.string.cux));
        View viewFindViewById17 = findViewById(R.id.f39467s63);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.D = (WeButton) viewFindViewById17;
        if (this.f70095e != 0) {
            q01.b bVarA = m01.l.fa().a(this.f70095e);
            if (bVarA == null) {
                finish();
                return;
            }
            bVarA.toByteArrayOrNull();
            AddrItemView addrItemView = this.f70113z;
            if (addrItemView == null) {
                kotlin.jvm.internal.o.o("addrRegion");
                throw null;
            }
            String[] strArr = new String[4];
            String str = bVarA.f332030f;
            if (!(!(str == null || str.length() == 0))) {
                str = null;
            }
            strArr[0] = str;
            String str2 = bVarA.f332031g;
            if (!(!(str2 == null || str2.length() == 0))) {
                str2 = null;
            }
            strArr[1] = str2;
            String str3 = bVarA.f332032h;
            if (!(!(str3 == null || str3.length() == 0))) {
                str3 = null;
            }
            strArr[2] = str3;
            String str4 = bVarA.f332038q;
            if (!(!(str4 == null || str4.length() == 0))) {
                str4 = null;
            }
            strArr[3] = str4;
            addrItemView.setText(ph5.n0.e0(ph5.z.G(strArr), " ", null, null, 0, null, null, 62, null));
            AddrItemView addrItemView2 = this.A;
            if (addrItemView2 == null) {
                kotlin.jvm.internal.o.o("addrDetailed");
                throw null;
            }
            String tDetail = bVarA.f332034m;
            kotlin.jvm.internal.o.f(tDetail, "tDetail");
            addrItemView2.setText(tDetail);
            AddrItemView addrItemView3 = this.B;
            if (addrItemView3 == null) {
                kotlin.jvm.internal.o.o("addrName");
                throw null;
            }
            String tName = bVarA.f332035n;
            kotlin.jvm.internal.o.f(tName, "tName");
            addrItemView3.setText(tName);
            AddrItemView addrItemView4 = this.C;
            if (addrItemView4 == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
            addrItemView4.setCode(bVarA.f332039r);
            AddrItemView addrItemView5 = this.C;
            if (addrItemView5 == null) {
                kotlin.jvm.internal.o.o("addrPhone");
                throw null;
            }
            String tPhone = bVarA.f332036o;
            kotlin.jvm.internal.o.f(tPhone, "tPhone");
            addrItemView5.setText(tPhone);
        }
        TextView textView = this.f70103p;
        if (textView == null) {
            kotlin.jvm.internal.o.o("addrTitleTV");
            throw null;
        }
        textView.setText(getString(this.f70095e == 0 ? R.string.cuj : R.string.g0y));
        LinearLayout linearLayout = this.f70104q;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("addrCaptureMapLL");
            throw null;
        }
        linearLayout.setOnClickListener(new g2(this));
        LinearLayout linearLayout2 = this.f70105r;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureClipboardLL");
            throw null;
        }
        linearLayout2.setOnClickListener(new h2(this));
        MMEditText mMEditText2 = this.f70107t;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText2.addTextChangedListener(new i2(this));
        MMEditText mMEditText3 = this.f70107t;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText3.setOnTouchListener(new j2(this));
        MMEditText mMEditText4 = this.f70107t;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText4.getViewTreeObserver().addOnScrollChangedListener(new r1(this));
        TextView textView2 = this.f70108u;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureClearTV");
            throw null;
        }
        textView2.setOnClickListener(new s1(this));
        TextView textView3 = this.f70109v;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("addrCaptureRecognizeTV");
            throw null;
        }
        textView3.setOnClickListener(new u1(this));
        TextView textView4 = this.f70110w;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("addrCapturePasteRecognizeTV");
            throw null;
        }
        textView4.setOnClickListener(new v1(this));
        AddrItemView[] addrItemViewArr = new AddrItemView[4];
        AddrItemView addrItemView6 = this.f70113z;
        if (addrItemView6 == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        addrItemViewArr[0] = addrItemView6;
        AddrItemView addrItemView7 = this.A;
        if (addrItemView7 == null) {
            kotlin.jvm.internal.o.o("addrDetailed");
            throw null;
        }
        addrItemViewArr[1] = addrItemView7;
        AddrItemView addrItemView8 = this.B;
        if (addrItemView8 == null) {
            kotlin.jvm.internal.o.o("addrName");
            throw null;
        }
        addrItemViewArr[2] = addrItemView8;
        AddrItemView addrItemView9 = this.C;
        if (addrItemView9 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        addrItemViewArr[3] = addrItemView9;
        Iterator it = ph5.c0.i(addrItemViewArr).iterator();
        while (it.hasNext()) {
            ((AddrItemView) it.next()).setStateCallback(this.F);
        }
        AddrItemView addrItemView10 = this.f70113z;
        if (addrItemView10 == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        addrItemView10.setOnClickListener(new a2(this));
        AddrItemView addrItemView11 = this.C;
        if (addrItemView11 == null) {
            kotlin.jvm.internal.o.o("addrPhone");
            throw null;
        }
        addrItemView11.setItemCodeLLOnClickListener(new b2(this));
        WeButton weButton = this.D;
        if (weButton == null) {
            kotlin.jvm.internal.o.o("addrFinish");
            throw null;
        }
        weButton.setEnabled(O6());
        WeButton weButton2 = this.D;
        if (weButton2 == null) {
            kotlin.jvm.internal.o.o("addrFinish");
            throw null;
        }
        weButton2.setOnClickListener(new e2(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "onCreate, addressID = " + this.f70095e, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o01.f0 f0VarFa = m01.l.fa();
        f0VarFa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddrMgr", "clean data", null);
        ((ArrayList) f0VarFa.f315819d).clear();
        f0VarFa.f315818c.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4) {
            return super.onKeyDown(i16, event);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "onRequestPermissionsResult, requestCode = " + i16 + ", grantResults = " + grantResults[0] + ", tid = " + Thread.currentThread().getId(), null);
        if (i16 == 64) {
            if (grantResults[0] != 0) {
                tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new l2(this), m2.f70218d);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "onRequestPermissionsResult, PERMISSION_GRANTED", null);
            LinearLayout linearLayout = this.f70104q;
            if (linearLayout != null) {
                linearLayout.performClick();
            } else {
                kotlin.jvm.internal.o.o("addrCaptureMapLL");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            InputPanelRelativeLayout inputPanelRelativeLayout = this.f70101n;
            if (inputPanelRelativeLayout == null) {
                kotlin.jvm.internal.o.o("addrRoot");
                throw null;
            }
            LinkedList linkedList = (LinkedList) inputPanelRelativeLayout.f197877e;
            if (linkedList.contains(this)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelRelativeLayout", "listener already added", null);
            } else {
                linkedList.add(this);
            }
        }
    }
}
