package com.tencent.mm.plugin.profile.ui;

import a45.f;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.q;
import androidx.lifecycle.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kq1.a;
import lq1.v;
import lq3.d;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.c1;
import rg0.j1;
import w90.e;
import wq4.dp3;
import x90.x;
import yf3.ac;
import yf3.bc;
import yf3.cc;
import yf3.dc;
import yf3.sc;
import yf3.ud;
import yf3.wb;
import yf3.xb;
import yf3.yb;
import yf3.zb;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/SayHiPictureUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SayHiPictureUI extends VASActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f145043i = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f145044e = h.a(new ac(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f145045f = h.a(new cc(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f145046g = h.a(new bc(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f145047h = h.a(new dc(this));

    public final MMLimitedClearEditTextWithPhoto L6() {
        return (MMLimitedClearEditTextWithPhoto) ((n) this.f145044e).getValue();
    }

    public final TextView M6() {
        return (TextView) ((n) this.f145046g).getValue();
    }

    public final TextView N6() {
        return (TextView) ((n) this.f145045f).getValue();
    }

    public final String O6() {
        return (String) ((n) this.f145047h).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45433eb1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        dp3 dp3Var;
        super.onCreate(bundle);
        setMMTitle(R.string.o2t);
        setActionbarColor(getResources().getColor(R.color.f35335f));
        setBackBtn(new xb(this), R.raw.xmark_regular);
        L6().b(new yb(this));
        TextView textView = (TextView) L6().findViewById(R.id.d6q);
        a aVar = (a) ((v) n0.c(v.class));
        aVar.Wc(textView);
        aVar.pe(textView, "greet_text_float");
        aVar.Wd(textView, "add_username", O6());
        aVar.ae(textView, 8, 33926);
        a aVar2 = (a) ((v) n0.c(v.class));
        aVar2.Wc(L6().getAddPhotoLayout());
        aVar2.pe(L6().getAddPhotoLayout(), "greet_photo_float");
        aVar2.Wd(L6().getAddPhotoLayout(), "add_username", O6());
        aVar2.ae(L6().getAddPhotoLayout(), 8, 33926);
        a aVar3 = (a) ((v) n0.c(v.class));
        aVar3.Wc(N6());
        aVar3.pe(N6(), "greet_context_set_float");
        aVar3.Wd(N6(), "add_username", O6());
        aVar3.ae(N6(), 8, 33926);
        M6().setOnClickListener(new zb(this));
        a aVar4 = (a) ((v) n0.c(v.class));
        aVar4.Wc(M6());
        aVar4.pe(M6(), "greet_send_float");
        aVar4.Wd(M6(), "add_username", O6());
        aVar4.ae(M6(), 8, 33926);
        ud udVar = (ud) component(ud.class);
        udVar.getClass();
        String strV = j1.u().d().v(y2.USERINFO_COMMON_SAY_HI_STRING_SYNC, "");
        o.d(strV);
        udVar.f436005r = strV;
        String strV2 = j1.u().d().v(y2.USERINFO_COMMON_SAY_HI_IMG_INFO_STRING_SYNC, "");
        if (TextUtils.isEmpty(strV2)) {
            dp3Var = null;
        } else {
            dp3Var = new dp3();
            try {
                dp3Var.parseFrom(d.a(strV2, 0));
            } catch (Throwable th6) {
                m2.n("MicroMsg.SayHiPictureUIC", th6, "parseImgInfo() err", new Object[0]);
            }
        }
        boolean zI3 = udVar.I3(dp3Var);
        m2.j("MicroMsg.SayHiPictureUIC", "initCommonSayHiDirectly() called commonSayHiContent:" + Integer.valueOf(strV.length()) + " hasPic:" + zI3, null);
        if (!x8.K0(strV) || zI3) {
            String strE = f.e(strV, 100);
            String str = strE != null ? strE : "";
            MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhotoF3 = udVar.F3();
            x xVar = (x) n0.c(x.class);
            AppCompatActivity activity = udVar.getActivity();
            float textSize = udVar.F3().getTextSize();
            ((e) xVar).getClass();
            SpannableString spannableStringJ = a0.j(activity, str, textSize);
            o.f(spannableStringJ, "spanForSmiley(...)");
            mMLimitedClearEditTextWithPhotoF3.setText(spannableStringJ);
            udVar.F3().setSelection(str.length());
            m2.j("MicroMsg.SayHiPictureUIC", "[initCommonSayHiDirectly] input:".concat(str), null);
            q qVarA = z.a(udVar.getActivity());
            o0 o0Var = p1.f293214a;
            l.d(qVarA, b0.f293133a, null, new sc(udVar, dp3Var, null), 2, null);
        }
        if (wk5.n0.K(strV) && !zI3) {
            ((Button) ((n) udVar.f435998h).getValue()).setEnabled(false);
        }
        ((a) ((v) n0.c(v.class))).hc("view_exp", null, c1.j(new oh5.l("view_id", "greet_context_setting_float"), new oh5.l("add_username", O6())), 33926);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(ud.class);
        set.add(wb.class);
    }
}
