package ox0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.span.MMTextAppearanceSpan;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.EllipsizeTextView;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pp4;
import wq4.qp4;

@cv4.b
/* loaded from: classes4.dex */
public class i2 extends bv4.w implements mx0.b0 {

    /* renamed from: d */
    public final HashMap f322897d = new HashMap();

    /* renamed from: e */
    public final tw4.n f322898e = new d2(this);

    /* renamed from: f */
    public final tw4.n f322899f = new e2(this);

    public i2() {
        w6.v("wcf://openim/");
        wx0.c cVar = new wx0.c();
        cVar.field_appid = "3552365301";
        cVar.field_language = com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a);
        cVar.field_subType = 0;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "subType");
        if (cVar.systemRowid == -1) {
            aa("3552365301", com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), "", 0);
        }
    }

    public String Ba(String str, String str2, mx0.a0 a0Var, int i16) {
        String strCa = Ca(str, str2, a0Var, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), i16);
        return strCa == null ? Ca(str, str2, a0Var, "en", i16) : strCa;
    }

    public final String Ca(String str, String str2, mx0.a0 a0Var, String str3, int i16) {
        wx0.c cVar = new wx0.c();
        cVar.field_appid = str;
        cVar.field_language = str3;
        cVar.field_subType = i16;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "subType");
        if (cVar.systemRowid == -1) {
            aa(str, str3, "", i16);
            return null;
        }
        if (a0Var == mx0.a0.TYPE_WORDING) {
            Iterator it = cVar.field_appRec.f396219e.iterator();
            while (it.hasNext()) {
                qp4 qp4Var = (qp4) it.next();
                if (str2.equals(qp4Var.f408428d)) {
                    return qp4Var.f408429e;
                }
            }
            return null;
        }
        Iterator it5 = cVar.field_appRec.f396220f.iterator();
        while (it5.hasNext()) {
            pp4 pp4Var = (pp4) it5.next();
            if (str2.equals(pp4Var.f407555d)) {
                return pp4Var.f407556e;
            }
        }
        return null;
    }

    public CharSequence Fa(Context context, CharSequence charSequence) throws Resources.NotFoundException {
        if (x8.J0(charSequence)) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        spannableStringBuilder.setSpan(new ImageSpan(drawable), charSequence.length(), charSequence.length() + 1, 33);
        return spannableStringBuilder;
    }

    public int Ia(String str, int i16) {
        wx0.c cVar = new wx0.c();
        cVar.field_appid = str;
        cVar.field_subType = i16;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", "subType");
        if (cVar.systemRowid != -1) {
            return cVar.field_appRec.f396218d;
        }
        aa(str, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), "", i16);
        return 0;
    }

    public TextAppearanceSpan Ka(Context context, String str, int i16, int i17) {
        if (!"3552365301".equals(str)) {
            return null;
        }
        ColorStateList colorStateListE = is4.a.e(context, i17);
        return new MMTextAppearanceSpan(null, 0, i16, colorStateListE, colorStateListE);
    }

    public Bitmap Ma(String str) {
        g2 g2Var = new g2(this, null);
        if (x8.K0(str)) {
            return null;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = "wcf://openim/" + rj.k.g(str.getBytes());
        com.tencent.mm.modelimage.c2.ma().i(str, null, fVar.a(), new f2(this, g2Var));
        return g2Var.f322880a;
    }

    public String Na(String str, String str2) {
        String strPa = Pa(str, str2, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a));
        return strPa == null ? Pa(str, str2, "en") : strPa;
    }

    public final String Pa(String str, String str2, String str3) {
        wx0.k kVar = new wx0.k();
        kVar.field_appid = str;
        kVar.field_language = str3;
        kVar.field_wordingId = str2;
        ((lx0.l) bv4.n0.c(lx0.l.class)).ya().get(kVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "wordingId");
        if (kVar.systemRowid != -1) {
            return kVar.field_wording;
        }
        aa(str, str3, str2, 0);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Ra(Context context, TextView textView, CharSequence charSequence, String str, String str2, int i16) {
        SpannableString spannableStringI;
        if (textView instanceof EllipsizeTextView) {
            EllipsizeTextView ellipsizeTextView = (EllipsizeTextView) textView;
            String strNa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(str, str2);
            if (x8.K0(strNa)) {
                strNa = "";
            } else if ("3552365301".equals(str)) {
                strNa = "@" + strNa;
            }
            ellipsizeTextView.setLayoutCallback(this.f322898e);
            ellipsizeTextView.a(charSequence, strNa, R.color.a0j, i16);
            return;
        }
        String strNa2 = Na(str, str2);
        if (x8.K0(strNa2)) {
            spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence);
        } else {
            if ("3552365301".equals(str)) {
                strNa2 = " @" + strNa2;
            }
            SpannableString spannableStringI2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) spannableStringI2);
            SpannableString spannableString = new SpannableString(strNa2);
            ColorStateList colorStateListE = is4.a.e(context, R.color.a0j);
            spannableString.setSpan(new TextAppearanceSpan(null, 0, i16, colorStateListE, colorStateListE), 0, strNa2.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringI = spannableStringBuilder;
        }
        textView.setText(spannableStringI);
    }

    public CharSequence Sa(Context context, String str, String str2, float f16) {
        Bitmap bitmapMa = Ma(str);
        if (bitmapMa == null) {
            return str2;
        }
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, "  " + str2);
        int iB = (int) (f16 + ((float) is4.a.b(context, 2)));
        ImageSpan imageSpan = new ImageSpan(a3.f181960a, bitmapMa);
        imageSpan.getDrawable().setBounds(0, 0, iB, iB);
        spannableStringI.setSpan(imageSpan, 0, 1, 33);
        return spannableStringI;
    }

    public final void aa(String str, String str2, String str3, int i16) {
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.Openim.OpenImResourceMgr", "try checkDoSceneGetRec openimAppId %s language %s wordingid %s, subType: %s", str, str2, str3, Integer.valueOf(i16));
        String str4 = str + str2 + i16;
        HashMap map = this.f322897d;
        if (!map.containsKey(str4)) {
            h2 h2Var = new h2(this, null);
            boolean zK0 = x8.K0(str3);
            LinkedList linkedList = h2Var.f322890b;
            if (!zK0) {
                linkedList.add(str3);
            }
            map.put(str + str2 + i16, h2Var);
            rg0.j1.n().f345592b.g(new z(str, str2, linkedList, i16));
        }
        if (x8.K0(str3)) {
            return;
        }
        h2 h2Var2 = (h2) map.get(str + str2 + i16);
        if (h2Var2.f322889a.contains(str3) || h2Var2.f322890b.contains(str3)) {
            return;
        }
        h2Var2.f322889a.add(str3);
    }

    public String da(ht4.u0 u0Var, String str, String str2) {
        if (u0Var == null) {
            return "";
        }
        Object obj = u0Var.f264845d;
        if (!(obj instanceof wx0.k)) {
            return "";
        }
        wx0.k kVar = (wx0.k) obj;
        m2.j("MicroMsg.Openim.OpenImResourceMgr", "checkMatchOpenIMDescWording, openImAppId: %s, input openImAppId: %s, wordingId: %s, input wordingId: %s, wording: %s", kVar.field_appid, str, kVar.field_wordingId, str2, kVar.field_wording);
        return (x8.D0(kVar.field_appid, str) && x8.D0(kVar.field_wordingId, str2)) ? kVar.field_wording : "";
    }

    public void fa(String str, String str2, int i16) {
        if (x8.K0(str)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        wx0.c cVar = new wx0.c();
        cVar.field_appid = str;
        cVar.field_language = com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a);
        cVar.field_subType = i16;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "subType");
        stringBuffer.append(String.format("openIMAppIdinfo.field_updateTime %s | ", Long.valueOf(cVar.field_updateTime)));
        boolean z16 = true;
        boolean z17 = cVar.systemRowid == -1 || x8.H1(cVar.field_updateTime) > 172800;
        if (!z17 && !x8.K0(str2)) {
            wx0.k kVar = new wx0.k();
            kVar.field_appid = str;
            kVar.field_language = com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a);
            kVar.field_wordingId = str2;
            ((lx0.l) bv4.n0.c(lx0.l.class)).ya().get(kVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "wordingId");
            if (kVar.systemRowid != -1 && x8.H1(kVar.field_updateTime) <= 172800) {
                z16 = z17;
            }
            stringBuffer.append(String.format("wordingInfo.field_updateTime %s | ", Long.valueOf(kVar.field_updateTime)));
            z17 = z16;
        }
        m2.j("MicroMsg.Openim.OpenImResourceMgr", "checkRecUpdate openimAppId %s wordingId %s needUpdate %s subType: %s, logBuffer: %s", str, str2, Boolean.valueOf(z17), Integer.valueOf(i16), stringBuffer.toString());
        if (z17) {
            aa(str, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), str2, i16);
        }
    }

    public void ga() {
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().f417826d.delete("OpenIMAppIdInfo", null, null);
        ((lx0.l) bv4.n0.c(lx0.l.class)).aa().f417823d.delete("OpenIMAccTypeInfo", null, null);
        ((lx0.l) bv4.n0.c(lx0.l.class)).ya().f417838d.delete("OpenIMWordingInfo", null, null);
    }

    public String ma(String str, String str2, mx0.a0 a0Var) {
        wx0.c cVar = new wx0.c();
        cVar.field_appid = str;
        cVar.field_subType = 0;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", "subType");
        if (cVar.systemRowid == -1) {
            aa(str, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), "", 0);
            return null;
        }
        String strYa = ya(cVar.field_acctTypeId, str2, a0Var, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a));
        return strYa == null ? ya(cVar.field_acctTypeId, str2, a0Var, "en") : strYa;
    }

    public String sa(String str, String str2, mx0.a0 a0Var) {
        String strYa = ya(str, str2, a0Var, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a));
        return strYa == null ? ya(str, str2, a0Var, "en") : strYa;
    }

    public final String ya(String str, String str2, mx0.a0 a0Var, String str3) {
        wx0.a aVar = new wx0.a();
        aVar.field_acctTypeId = str;
        aVar.field_language = str3;
        ((lx0.l) bv4.n0.c(lx0.l.class)).aa().get(aVar, "acctTypeId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
        if (aVar.systemRowid == -1) {
            return null;
        }
        if (a0Var == mx0.a0.TYPE_WORDING) {
            Iterator it = aVar.field_accTypeRec.f402026e.iterator();
            while (it.hasNext()) {
                qp4 qp4Var = (qp4) it.next();
                if (str2.equals(qp4Var.f408428d)) {
                    return qp4Var.f408429e;
                }
            }
            return null;
        }
        Iterator it5 = aVar.field_accTypeRec.f402027f.iterator();
        while (it5.hasNext()) {
            pp4 pp4Var = (pp4) it5.next();
            if (str2.equals(pp4Var.f407555d)) {
                return pp4Var.f407556e;
            }
        }
        return null;
    }
}
