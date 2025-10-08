package ia0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusPublishLuckyMoneyIconId;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusShowLuckyMoneyIconId;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Objects;
import org.json.JSONException;

@cv4.b
/* loaded from: classes9.dex */
public final class f1 extends bv4.w implements ja0.k0 {

    /* renamed from: d */
    public WeakReference f268621d;

    public boolean Ba(String str) {
        if (s44.r1.f()) {
            return (str == null || wk5.n0.K(str) ? null : r44.f0.f341985a.M(str)) != null;
        }
        return false;
    }

    public final boolean Ca(s44.c cVar, String str) {
        boolean z16 = false;
        switch (cVar.ordinal()) {
            case 0:
                return s44.r1.f();
            case 1:
                return s44.r1.f();
            case 2:
                return s44.r1.f();
            case 3:
                return s44.r1.f();
            case 4:
                if (s44.r1.f()) {
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_icon_timeline_feed_fu_and, v55.y.RepairerConfig_TextStatus_SnsFeedFuIcon_Int, 0) == 1) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    return s44.r1.f();
                }
                b64.f fVarM = r44.f0.f341985a.M(str);
                return kotlin.jvm.internal.o.b(fVarM != null ? fVarM.field_IconID : null, "2021");
            case 5:
                return s44.r1.g();
            case 6:
                return s44.r1.f();
            case 7:
                SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
                return false;
            case 8:
            case 9:
            case 10:
            case 14:
                break;
            case 11:
            case 12:
                SimpleDateFormat simpleDateFormat2 = s44.r1.f351856a;
                break;
            case 13:
            default:
                return false;
        }
        return true;
    }

    public void Fa(Context context, PullDownListView pullDownListView) {
        oh5.f0 f0Var;
        Objects.toString(context);
        Objects.toString(pullDownListView);
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context).e(j64.e.class);
            if (eVar != null) {
                eVar.f277661f = new WeakReference(pullDownListView);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.TextStatus.TextStatusFeatureService", "putPullDownListView: context is null", null);
        }
    }

    public void Ia(long j16, String str) {
        f64.o oVar = f64.o.f226133a;
        if (str == null) {
            str = "";
        }
        f64.o.f(oVar, j16, str, null, 0L, null, 0L, 60, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ka(java.lang.String r12, long r13) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia0.f1.Ka(java.lang.String, long):void");
    }

    public void Ma(Context context, long j16, String actionResult, String userName) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        kotlin.jvm.internal.o.g(userName, "userName");
        f64.o.g(f64.o.f226133a, context, j16, actionResult, null, 0L, 0L, 0L, 0L, null, userName, 0L, 1528, null);
    }

    public void Na(ImageView imageView, String str, s44.d dVar, s44.b bVar) {
        if (dVar == null || bVar == null) {
            return;
        }
        p64.f.U(p64.i.a(), imageView, str, dVar, bVar, null, false, false, 112, null);
    }

    public void Pa(TextView textView, String str, s44.c iconScene, s44.d iconType) {
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        kotlin.jvm.internal.o.g(iconType, "iconType");
        if (textView != null) {
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "setTextWithStatus: " + str, null);
            if (Ca(iconScene, str)) {
                new t54.v(str, textView, iconType, iconScene);
            }
        }
    }

    public void Ra(NoMeasuredTextView noMeasuredTextView, String str, s44.c iconScene) {
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        if (noMeasuredTextView != null) {
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "setTextWithStatus: NoMeasure " + str, null);
            if (Ca(iconScene, str)) {
                new t54.x(str, noMeasuredTextView, iconScene);
            }
        }
    }

    public void Sa(View view, CharSequence charSequence) {
        if (charSequence == null || wk5.n0.K(charSequence)) {
            return;
        }
        p64.u0[] u0VarArr = (p64.u0[]) new SpannableStringBuilder(charSequence).getSpans(0, charSequence != null ? charSequence.length() : 0, p64.u0.class);
        if (view != null) {
            view.setTag(R.id.nwm, null);
        }
        kotlin.jvm.internal.o.d(u0VarArr);
        for (p64.u0 u0Var : u0VarArr) {
            u0Var.a(view);
        }
    }

    public void Ta(String str, String str2, Boolean bool, Boolean bool2) {
        int i16;
        String str3;
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        StringBuilder sb6 = new StringBuilder("updateSelfTextStatus: ");
        sb6.append(str);
        sb6.append(", ");
        sb6.append(str2 != null ? Integer.valueOf(str2.length()) : null);
        m2.j("MicroMsg.TextStatus.TextStatusFeatureService", sb6.toString(), null);
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                try {
                    e64.b0 b0Var = new e64.b0();
                    b0Var.parseFrom(Base64.decode(str2, 0));
                    r44.f0 f0Var = r44.f0.f341985a;
                    str3 = "MicroMsg.TextStatus.TextStatusFeatureService";
                    try {
                        r44.b.p(f0Var, p64.f1.a(), str, b0Var, 0, null, 0L, 0.0f, null, null, false, 1016, null);
                        if (zBooleanValue) {
                            i16 = 0;
                            try {
                                r44.b.o(f0Var, false, 1, null);
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                m2.n(str3, th, "NetSceneGetProfile parse extfail id:" + str, new Object[i16]);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th7) {
                        th = th7;
                        i16 = 0;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i16 = 0;
                    str3 = "MicroMsg.TextStatus.TextStatusFeatureService";
                }
            }
        }
        if (!zBooleanValue2) {
            m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "updateSelfTextStatus: not checkDeleteSelf", null);
        } else if (u44.c.f369894a.a()) {
            m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "enableMultipleStatusBrowse do nothing", null);
        } else {
            m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "del self", null);
            r44.f0.f341985a.H().l(p64.f1.a());
        }
    }

    public void aa(TextView textView, String str, float f16) {
        Drawable drawable;
        if (textView != null) {
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            if (!wk5.n0.A(str, "@", false, 2, null)) {
                ImageSpan imageSpanYa = ((f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).ya(null, str, s44.c.DEFAULT, f16);
                if (imageSpanYa != null && (drawable = imageSpanYa.getDrawable()) != null) {
                    textView.setCompoundDrawables(null, null, drawable, null);
                    return;
                }
            }
            textView.setCompoundDrawables(null, null, null, null);
        }
    }

    public CharSequence da(TextView textView, String str, CharSequence displayName, s44.c iconScene, float f16) {
        ImageSpan imageSpanYa;
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        if (!(str == null || str.length() == 0)) {
            if (!(displayName.length() == 0) && Ca(iconScene, str) && (imageSpanYa = ya(textView, str, iconScene, f16)) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(displayName);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(imageSpanYa, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
                return spannableStringBuilder;
            }
        }
        return displayName;
    }

    public String fa() {
        String strE = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().e(new RepairerConfigTextStatusPublishLuckyMoneyIconId());
        kotlin.jvm.internal.o.f(strE, "getValue(...)");
        return strE;
    }

    public String ga() {
        String strE = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().e(new RepairerConfigTextStatusShowLuckyMoneyIconId());
        kotlin.jvm.internal.o.f(strE, "getValue(...)");
        return strE;
    }

    public String ma(String str) {
        b64.f fVarM = r44.f0.f341985a.M(str);
        String str2 = fVarM != null ? fVarM.field_IconID : null;
        return str2 == null ? "" : str2;
    }

    public String sa(String str) {
        b64.f fVarM = str == null || wk5.n0.K(str) ? null : r44.f0.f341985a.M(str);
        String str2 = fVarM != null ? fVarM.field_StatusID : null;
        return str2 == null ? "" : str2;
    }

    public ImageSpan ya(TextView textView, String str, s44.c iconScene, float f16) {
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        if ((str == null || wk5.n0.K(str)) || !Ca(iconScene, str)) {
            return null;
        }
        p64.f fVarA = p64.i.a();
        int i16 = (int) f16;
        b64.f fVarM = r44.f0.f341985a.M(str);
        if (fVarM == null) {
            return null;
        }
        int i17 = p64.e.f325325b[iconScene.ordinal()];
        return fVarA.k(textView, fVarM.field_IconID, s44.d.OUTLINED, i17 != 1 ? i17 != 2 ? i17 != 3 ? fVarM.P0() ? s44.b.GREY : s44.b.DEFAULT : s44.b.FG_2 : s44.b.FG_0 : s44.b.WHITE, iconScene, i16, fVarM);
    }
}
