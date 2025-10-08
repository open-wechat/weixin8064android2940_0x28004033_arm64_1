package com.tencent.mm.plugin.kidswatch.ui.reg;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.feature.avatar.k0;
import com.tencent.mm.modelavatar.p0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.r3;
import cr.b1;
import cr.d1;
import dr.j0;
import iz2.c;
import iz2.d;
import iz2.e;
import iz2.f;
import iz2.j;
import iz2.k;
import iz2.l;
import iz2.m;
import iz2.n;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import rd5.t0;
import rg0.j1;
import rt.i0;
import tw4.a;
import tw4.e1;
import vj0.b;
import vr.v1;
import y45.v;
import yy0.c1;
import yy0.i1;

@a(35)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Ly45/v;", "Lrt/i0;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchRegGetInfoUI extends MMActivity implements u0, v, i0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f134664u = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f134665e;

    /* renamed from: f, reason: collision with root package name */
    public String f134666f;

    /* renamed from: g, reason: collision with root package name */
    public String f134667g;

    /* renamed from: h, reason: collision with root package name */
    public String f134668h;

    /* renamed from: i, reason: collision with root package name */
    public String f134669i;

    /* renamed from: m, reason: collision with root package name */
    public int f134670m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f134672o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f134673p;

    /* renamed from: r, reason: collision with root package name */
    public r3 f134675r;

    /* renamed from: t, reason: collision with root package name */
    public final dr.i0 f134677t;

    /* renamed from: n, reason: collision with root package name */
    public final String f134671n = "+86";

    /* renamed from: q, reason: collision with root package name */
    public boolean f134674q = true;

    /* renamed from: s, reason: collision with root package name */
    public final g f134676s = h.a(new n(this));

    public KidsWatchRegGetInfoUI() {
        ((b1) ((j0) n0.c(j0.class))).getClass();
        this.f134677t = new c1();
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            M6();
            return;
        }
        K6().f234342i.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = K6().f234337d.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36518cz);
        marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.f36526d7);
        K6().f234337d.setLayoutParams(marginLayoutParams);
        K6().f234343j.setPadding(K6().f234343j.getPaddingLeft(), K6().f234343j.getPaddingTop(), K6().f234343j.getPaddingRight(), i16);
        int height = K6().f234349p.getHeight();
        K6().f234343j.requestLayout();
        K6().f234343j.post(new l(this, height));
    }

    public final fz2.h K6() {
        return (fz2.h) ((oh5.n) this.f134676s).getValue();
    }

    public final void L6(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) KidsWatchRegMobileVerifyUI.class);
        String str3 = this.f134665e;
        if (str3 == null) {
            o.o("loginUrl");
            throw null;
        }
        intent.putExtra("intent.key.login.url", str3);
        intent.putExtra("intent.key.reg.nickname", K6().f234347n.getText().toString());
        intent.putExtra("intent.key.reg.mobile", K6().f234346m.getText().toString());
        intent.putExtra("intent.key.reg.session.id", this.f134666f);
        intent.putExtra("intent.key.hasSetAvatar", this.f134672o);
        intent.putExtra("intent.key.reg.head_img.file.id", str);
        intent.putExtra("intent.key.reg.head_img.aes.key", str2);
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "get info page:(fileId:" + str + ") , (aesKey:" + str2 + ')', null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI", "gotoMobileVerifyCodePage", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegGetInfoUI", "gotoMobileVerifyCodePage", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6() {
        K6().f234342i.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = K6().f234337d.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
        marginLayoutParams.topMargin = 0;
        K6().f234337d.setLayoutParams(marginLayoutParams);
        K6().f234343j.setPadding(K6().f234343j.getPaddingLeft(), K6().f234343j.getPaddingTop(), K6().f234343j.getPaddingRight(), 0);
        K6().f234349p.scrollBy(0, 0);
    }

    public final void N6() {
        if (!this.f134672o) {
            m2.j("MicroMsg.KidsWatchRegGetInfoUI", "uploadHeadImg, gotoMobileVerifyCodePage, " + this.f134672o, null);
            L6("", "");
            return;
        }
        this.f134675r = e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, null);
        String str = b.j() + "temp.avatar";
        ((k0) ((rt.k0) n0.c(rt.k0.class))).getClass();
        new p0(str, this).a();
    }

    @Override // rt.i0
    public void X(String fileID, String aesKey) {
        o.g(fileID, "fileID");
        o.g(aesKey, "aesKey");
        ((t0) t0.f344539d).B(new m(this));
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "IImgUploadCallback, ok, fileId:" + fileID + ", aesKey:" + aesKey, null);
        L6(fileID, aesKey);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45236bn0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234341h;
        String string = getString(R.string.g7n);
        o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234341h.f134635e.f234305c.setVisibility(0);
        K6().f234341h.setCloseBtnCallBack(new iz2.b(this));
        K6().f234343j.a(this);
        K6().f234340g.setOnClickListener(new c(this));
        K6().f234335b.setVisibility(0);
        K6().f234336c.setVisibility(8);
        RoundCornerImageView roundCornerImageView = K6().f234336c;
        int iB = is4.a.b(getContext(), 22);
        int iB2 = is4.a.b(getContext(), 22);
        roundCornerImageView.f198010f = iB;
        roundCornerImageView.f198011g = iB2;
        K6().f234347n.addTextChangedListener(new d(this));
        K6().f234346m.addTextChangedListener(new e(this));
        j1.e().g(new f(this));
        x8.q(K6().f234344k, 250, 250, 250, 250);
        K6().f234348o.setEnabled(false);
        K6().f234344k.setOnCheckedChangeListener(new iz2.g(this));
        String string2 = getString(R.string.g87);
        o.f(string2, "getString(...)");
        String string3 = getString(R.string.g88);
        o.f(string3, "getString(...)");
        int iM = wk5.n0.M(string2, string3, 0, false, 6, null);
        if (iM < 0) {
            return;
        }
        int length = string3.length() + iM;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        spannableStringBuilder.setSpan(new iz2.h(this), iM, length, 18);
        K6().f234345l.setOnTouchListener(new w0(this));
        K6().f234345l.setClickable(true);
        K6().f234345l.setText(spannableStringBuilder);
        String stringExtra = getIntent().getStringExtra("intent.key.login.url");
        o.d(stringExtra);
        this.f134665e = stringExtra;
        K6().f234348o.setOnClickListener(new j(this));
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        aVar.c(context, K6().f234339f, K6().f234337d);
    }

    @Override // rt.i0
    public void j(int i16, int i17, String str) {
        ((t0) t0.f344539d).B(new k(this));
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        if (str == null) {
            str = "";
        }
        objArr[2] = str;
        m2.e("MicroMsg.KidsWatchRegGetInfoUI", "upload head fail, errType:%s, errCode:%s, errMsg:%s", objArr);
        L6("", "");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "onActivityResult, requestCode:" + i16 + ", resultCode: " + i17, null);
        if (i16 == 30846) {
            if (i17 == -1) {
                bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
                if (bundleExtra == null || !o.b(bundleExtra.getString("go_next", ""), "get_reg_verify_code")) {
                    return;
                }
                N6();
                return;
            }
            return;
        }
        if (i16 != 30847) {
            Bitmap bitmapBa = ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).Ba(this, i16, i17, intent);
            this.f134673p = bitmapBa;
            if (bitmapBa != null) {
                K6().f234336c.setImageBitmap(this.f134673p);
                this.f134672o = true;
                K6().f234336c.setVisibility(0);
                K6().f234335b.setVisibility(8);
                return;
            }
            return;
        }
        bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
        if (bundleExtra == null || !o.b(bundleExtra.getString("go_next", ""), "agree_privacy")) {
            return;
        }
        this.f134674q = false;
        ((c1) this.f134677t).a(this, new iz2.a(this, this.f134671n + this.f134669i));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        setSelfNavigationBarVisible(8);
        setActionbarColor(getContext().getResources().getColor(R.color.YellowK));
        setNavigationbarColor(getContext().getResources().getColor(R.color.YellowK));
        initView();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        K6().f234343j.a(null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        K6().f234343j.a(this);
        M6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        r3 r3Var = this.f134675r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i17 == -75) {
            e1.i(this, R.string.f45972i0, R.string.hv6);
            return;
        }
        if (n1Var instanceof ot.f) {
            m2.j("MicroMsg.KidsWatchRegGetInfoUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
            j1.d().s(145, this);
            qu0.g gVar = (qu0.g) ((ot.f) n1Var);
            int iP = gVar.P();
            v0 v0Var = gVar.f340166d;
            this.f134666f = ((qu0.f) v0Var).f340164b.f366672a.A;
            if (iP == 22) {
                if (i16 == 0 && i17 == 0) {
                    N6();
                    return;
                }
                if (i17 == -59 || i17 == -41) {
                    tl.a aVarB = tl.a.b(str);
                    if (aVarB != null) {
                        aVarB.c(this, null, null);
                        return;
                    } else {
                        e1.i(this, R.string.hwi, R.string.hwj);
                        return;
                    }
                }
                this.f134669i = g5.h(this.f134669i);
                this.f134668h = this.f134671n + this.f134669i;
                this.f134666f = ((qu0.f) v0Var).f340164b.f366672a.A;
                if (i17 != -36 && i17 != -35 && i17 != -3) {
                    if (i17 == -355) {
                        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "showBlockBySpam", null);
                        ((d1) ((dr.k0) n0.c(dr.k0.class))).getClass();
                        i1.c(this, str, 30846);
                        return;
                    } else if (i17 == -34) {
                        e1.r(this, getString(R.string.ag7), "");
                        return;
                    } else {
                        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
                        ic.a(this, i16, i17, str, 4);
                        return;
                    }
                }
                String str2 = ((qu0.f) v0Var).f340164b.f366672a.f413350t;
                if (!x8.K0(str2)) {
                    o.d(str2);
                    int length = str2.length() - 1;
                    int i18 = 0;
                    boolean z16 = false;
                    while (i18 <= length) {
                        boolean z17 = o.i(str2.charAt(!z16 ? i18 : length), 32) <= 0;
                        if (z16) {
                            if (!z17) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z17) {
                            i18++;
                        } else {
                            z16 = true;
                        }
                    }
                    this.f134669i = str2.subSequence(i18, length + 1).toString();
                }
                if (i17 == -36) {
                    N6();
                    return;
                }
                tl.a aVarB2 = tl.a.b(str);
                if (aVarB2 != null) {
                    aVarB2.c(getContext(), null, null);
                } else {
                    e1.r(this, getString(R.string.ahh, Integer.valueOf(i16), Integer.valueOf(i17)), "");
                }
            }
        }
    }
}
