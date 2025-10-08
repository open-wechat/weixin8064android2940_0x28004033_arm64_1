package ck2;

import ah0.v;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bk2.u1;
import bk2.y1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.shopping.FinderLiveShoppingReplayPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dk2.j;
import g32.i4;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import qd2.k0;
import qd2.m0;
import qd2.t;
import uk2.i3;
import wq4.cu2;
import wq4.cw2;
import wq4.j15;
import wq4.jp1;
import wq4.mn2;
import wq4.nj3;
import wq4.uz1;
import wq4.xn1;
import wq4.ym2;
import xd2.m;
import xj2.k1;
import yc2.p0;
import yc2.u3;
import zd2.c6;
import zd2.x0;

/* loaded from: classes3.dex */
public final class h extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public mn2 f24596d;

    /* renamed from: e, reason: collision with root package name */
    public FinderLiveShoppingReplayPluginLayout f24597e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }

    public static final void B3(m mVar, String str, mn2 mn2Var) {
        p0 p0Var = (p0) n0.c(p0.class);
        u3 u3Var = u3.f434625v;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1008);
        jSONObject.put("sessionid", mn2Var.getString(7));
        jSONObject.put("productid", str);
        cu2 cu2Var = (cu2) mn2Var.getCustom(4);
        if (cu2Var != null) {
            nj3 nj3Var = (nj3) cu2Var.getCustom(62);
            String string = nj3Var != null ? nj3Var.getString(1) : null;
            int i16 = (string == null || string.length() == 0) ? 1 : 0;
            jSONObject.put("seckill", i3.f373753a.B(cu2Var) ? 1 : 0);
            jSONObject.put("is_gift_show", i16 ^ 1);
            cw2 cw2VarG = qd2.a.f335566a.g(cu2Var);
            if (cw2VarG != null) {
                jSONObject.put("buyer", cw2VarG.getInteger(1));
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("entrance", mn2Var.getString(6));
        cu2 cu2Var2 = (cu2) mn2Var.getCustom(4);
        p0Var.ic(u3Var, jSONObject, jSONObject2, cu2Var2 != null ? cu2Var2.getString(17) : null);
        ((j) mVar.f422691e.a(j.class)).f212121g = SystemClock.elapsedRealtime();
        dk2.g gVarE3 = ((j) mVar.f422691e.a(j.class)).E3();
        String string2 = mn2Var.getString(7);
        if (string2 == null) {
            string2 = "";
        }
        gVarE3.getClass();
        gVarE3.f212110a = string2;
        String string3 = mn2Var.getString(6);
        gVarE3.f212112c = string3 != null ? string3 : "";
        o.g(str, "<set-?>");
        gVarE3.f212111b = str;
        m2.j(d05.o.TAG, "shoppingReport:" + gVarE3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.azl;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws JSONException {
        k1.f424159r.b();
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        mn2 mn2Var;
        m mVar;
        t k0Var;
        boolean z16;
        tb2.e buContext;
        int i16;
        int integer;
        int i17;
        Long lValueOf;
        String string;
        jp1 liveInfo;
        j15 j15Var;
        jp1 liveInfo2;
        uz1 uz1Var;
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setSelfNavigationBarVisible(8);
        }
        getActivity().getWindow().addFlags(2097280);
        getActivity().getWindow().addFlags(67108864);
        getActivity().getWindow().clearFlags(1024);
        getActivity().getWindow().clearFlags(512);
        getActivity().getWindow().clearFlags(67108864);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            getActivity().getWindow().getDecorView().setSystemUiVisibility(7942);
            getActivity().getWindow().addFlags(1024);
        } else {
            getActivity().getWindow().getDecorView().setSystemUiVisibility(1792);
        }
        getActivity().getWindow().addFlags(Integer.MIN_VALUE);
        getActivity().getWindow().setStatusBarColor(0);
        getActivity().getWindow().setNavigationBarColor(0);
        getActivity().getWindow().setFormat(-3);
        getActivity().getWindow().setSoftInputMode(51);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_PARAMS_KEY_VALUE");
        if (byteArrayExtra != null) {
            mn2Var = new mn2();
            mn2Var.parseFrom(byteArrayExtra);
        } else {
            mn2Var = null;
        }
        this.f24596d = mn2Var;
        if (!(mn2Var != null && mn2Var.getInteger(1) == 1)) {
            k4 k4Var = k4.f304092a;
            AppCompatActivity activity2 = getActivity();
            StringBuilder sb6 = new StringBuilder("(Debug)\u56de\u653e\u72b6\u6001(");
            mn2 mn2Var2 = this.f24596d;
            sb6.append(mn2Var2 != null ? Integer.valueOf(mn2Var2.getInteger(1)) : null);
            sb6.append(")\u9519\u8bef\uff01");
            k4Var.e3(activity2, sb6.toString());
            getActivity().finish();
            return;
        }
        mn2 mn2Var3 = this.f24596d;
        String string2 = mn2Var3 != null ? mn2Var3.getString(2) : null;
        if (string2 == null || string2.length() == 0) {
            k4 k4Var2 = k4.f304092a;
            AppCompatActivity activity3 = getActivity();
            StringBuilder sb7 = new StringBuilder("(Debug)\u56de\u653eurl: ");
            mn2 mn2Var4 = this.f24596d;
            sb7.append(mn2Var4 != null ? mn2Var4.getString(2) : null);
            k4Var2.e3(activity3, sb7.toString());
        }
        this.f24597e = new FinderLiveShoppingReplayPluginLayout(getActivity(), null);
        ((ViewGroup) findViewById(R.id.f43147mv1)).addView(this.f24597e);
        mn2 mn2Var5 = this.f24596d;
        if (mn2Var5 != null) {
            FinderObject finderObject = (FinderObject) mn2Var5.getCustom(0);
            if (finderObject == null) {
                mVar = null;
            } else {
                mVar = new m(finderObject);
                qd2.a.f335566a.v(mVar, finderObject, 2);
            }
            if (mVar != null) {
                j jVar = (j) mVar.f422691e.a(j.class);
                FinderObject finderObject2 = (FinderObject) mn2Var5.getCustom(0);
                jVar.O3((finderObject2 == null || (liveInfo2 = finderObject2.getLiveInfo()) == null || (uz1Var = (uz1) liveInfo2.getCustom(44)) == null) ? 0 : uz1Var.getInteger(2), Boolean.TRUE);
                h0 h0Var = new h0();
                h0Var.f292782d = "";
                tb2.e eVar = mVar.f422691e;
                ((c6) eVar.a(c6.class)).f443650m = true;
                c6 c6Var = (c6) eVar.a(c6.class);
                if (((cu2) mn2Var5.getCustom(4)) != null) {
                    x0 x0Var = (x0) eVar.a(x0.class);
                    xn1 xn1Var = new xn1();
                    xn1Var.set(1, i4.f235504a.a(6211));
                    xn1Var.set(2, Long.valueOf(x0Var.f444313m));
                    xn1Var.set(3, Long.valueOf(x0Var.f444317q.getLong(0)));
                    xn1Var.set(4, x0Var.f444321u);
                    cu2 cu2Var = (cu2) mn2Var5.getCustom(4);
                    xn1Var.set(5, Long.valueOf(cu2Var != null ? cu2Var.getLong(0) : 0L));
                    xn1Var.set(10, 1177);
                    xn1Var.d().j().K(new g(mn2Var5, mVar, h0Var));
                    cu2 cu2Var2 = (cu2) mn2Var5.getCustom(4);
                    if (cu2Var2 == null || (j15Var = (j15) cu2Var2.getCustom(24)) == null) {
                        i16 = 0;
                        integer = 0;
                    } else {
                        integer = j15Var.getInteger(2);
                        i16 = 0;
                    }
                    FinderObject finderObject3 = (FinderObject) mn2Var5.getCustom(i16);
                    int integer2 = (finderObject3 == null || (liveInfo = finderObject3.getLiveInfo()) == null) ? 0 : liveInfo.getInteger(4);
                    if (integer > integer2) {
                        ((j) mVar.f422691e.a(j.class)).Q3(integer - integer2);
                    }
                    StringBuilder sb8 = new StringBuilder("initReplayStartOffset replayBeginTime:");
                    sb8.append(integer);
                    sb8.append(",liveStartTime:");
                    sb8.append(integer2);
                    sb8.append(",replayStartOffset");
                    sb8.append(((j) mVar.f422691e.a(j.class)).f212123i);
                    sb8.append(",replayId:");
                    sb8.append(v.t(mn2Var5.getLong(3)));
                    sb8.append(",product_id:");
                    cu2 cu2Var3 = (cu2) mn2Var5.getCustom(4);
                    if (cu2Var3 != null) {
                        i17 = 0;
                        lValueOf = Long.valueOf(cu2Var3.getLong(0));
                    } else {
                        i17 = 0;
                        lValueOf = null;
                    }
                    sb8.append(lValueOf);
                    m2.j(d05.o.TAG, sb8.toString(), null);
                    cu2 cu2Var4 = (cu2) mn2Var5.getCustom(4);
                    if (cu2Var4 == null || (string = Long.valueOf(cu2Var4.getLong(i17)).toString()) == null) {
                        string = "";
                    }
                    h0Var.f292782d = string;
                    cu2 cu2Var5 = (cu2) mn2Var5.getCustom(4);
                    o.d(cu2Var5);
                    k0Var = new m0(cu2Var5);
                    String string3 = mn2Var5.getString(8);
                    if (string3 == null) {
                        string3 = "";
                    }
                    k0Var.f335625f = string3;
                } else if (((ym2) mn2Var5.getCustom(5)) != null) {
                    ym2 ym2Var = (ym2) mn2Var5.getCustom(5);
                    String string4 = ym2Var != null ? ym2Var.getString(0) : null;
                    if (string4 == null) {
                        string4 = "";
                    }
                    h0Var.f292782d = string4;
                    ym2 ym2Var2 = (ym2) mn2Var5.getCustom(5);
                    o.d(ym2Var2);
                    k0Var = new k0(ym2Var2);
                } else {
                    k0Var = null;
                }
                c6Var.Q3(k0Var);
                jp1 jp1Var = ((x0) mVar.f422691e.a(x0.class)).f444317q;
                String string5 = mn2Var5.getString(2);
                jp1Var.set(29, string5 != null ? string5 : "");
                FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout = this.f24597e;
                if (finderLiveShoppingReplayPluginLayout != null) {
                    finderLiveShoppingReplayPluginLayout.bindData(mVar);
                }
                FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout2 = this.f24597e;
                if (finderLiveShoppingReplayPluginLayout2 == null || (buContext = finderLiveShoppingReplayPluginLayout2.getBuContext()) == null) {
                    z16 = false;
                } else {
                    k1 k1VarA = k1.f424159r.a();
                    ak2.a aVar = new ak2.a();
                    z16 = false;
                    aVar.f4084a = false;
                    aVar.f4085b = false;
                    k1VarA.o(buContext, aVar);
                }
                FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout3 = this.f24597e;
                if (finderLiveShoppingReplayPluginLayout3 != null) {
                    finderLiveShoppingReplayPluginLayout3.q(z16);
                }
                FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout4 = this.f24597e;
                if (finderLiveShoppingReplayPluginLayout4 != null) {
                    finderLiveShoppingReplayPluginLayout4.mount();
                }
                k1.f424159r.a().p(this.f24597e, xb5.o.f422300i);
                if (((cu2) mn2Var5.getCustom(4)) == null) {
                    B3(mVar, (String) h0Var.f292782d, mn2Var5);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        m data;
        tb2.e eVar;
        cu2 cu2Var;
        cu2 cu2Var2;
        FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout = this.f24597e;
        if (finderLiveShoppingReplayPluginLayout != null && (data = finderLiveShoppingReplayPluginLayout.getData()) != null && (eVar = data.f422691e) != null) {
            j jVar = (j) eVar.a(j.class);
            p0 p0Var = (p0) n0.c(p0.class);
            u3 u3Var = u3.f434626w;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1009);
            jSONObject.put("sessionid", jVar.E3().f212110a);
            jSONObject.put("productid", jVar.E3().f212111b);
            mn2 mn2Var = this.f24596d;
            if (mn2Var != null && (cu2Var2 = (cu2) mn2Var.getCustom(4)) != null) {
                jSONObject.put("seckill", i3.f373753a.B(cu2Var2) ? 1 : 0);
                cw2 cw2VarG = qd2.a.f335566a.g(cu2Var2);
                if (cw2VarG != null) {
                    jSONObject.put("buyer", cw2VarG.getInteger(1));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("during", SystemClock.elapsedRealtime() - jVar.f212121g);
            mn2 mn2Var2 = this.f24596d;
            p0Var.ic(u3Var, jSONObject, jSONObject2, (mn2Var2 == null || (cu2Var = (cu2) mn2Var2.getCustom(4)) == null) ? null : cu2Var.getString(17));
        }
        FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout2 = this.f24597e;
        if (finderLiveShoppingReplayPluginLayout2 != null) {
            finderLiveShoppingReplayPluginLayout2.r();
        }
        FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout3 = this.f24597e;
        if (finderLiveShoppingReplayPluginLayout3 != null) {
            finderLiveShoppingReplayPluginLayout3.unMount();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        WeImageView weImageView;
        FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout = this.f24597e;
        if (finderLiveShoppingReplayPluginLayout != null) {
            xj2.o shoppingReplayBaseUIC = finderLiveShoppingReplayPluginLayout.getShoppingReplayBaseUIC();
            if (shoppingReplayBaseUIC.f424205h) {
                m2.j("FinderLiveReplayBaseUIC", "resume", null);
                u1 u1Var = shoppingReplayBaseUIC.f424202e;
                if (u1Var != null) {
                    u1Var.u1(null, false);
                }
                y1 y1Var = shoppingReplayBaseUIC.f424204g;
                AppCompatActivity appCompatActivity = shoppingReplayBaseUIC.f424185b;
                if (y1Var != null && (weImageView = y1Var.f16815r) != null) {
                    Drawable drawable = appCompatActivity.getDrawable(R.raw.icons_filled_pause);
                    gk.f(drawable, -1);
                    weImageView.setImageDrawable(drawable);
                }
                y1 y1Var2 = shoppingReplayBaseUIC.f424204g;
                WeImageView weImageView2 = y1Var2 != null ? y1Var2.f16815r : null;
                if (weImageView2 == null) {
                    return;
                }
                weImageView2.setContentDescription(appCompatActivity.getString(R.string.eaz));
            }
        }
    }
}
