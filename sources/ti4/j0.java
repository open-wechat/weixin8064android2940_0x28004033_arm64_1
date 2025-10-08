package ti4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import f74.b6;
import f74.k8;
import f74.w4;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import org.json.JSONObject;
import tb0.r0;
import tw4.g3;
import vj.g9;
import vj.h9;
import vj.i9;
import x61.a1;

/* loaded from: classes9.dex */
public final class j0 {
    public j0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(JSONObject paramsObj, boolean z16) {
        fz fzVar;
        kotlin.jvm.internal.o.g(paramsObj, "paramsObj");
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "playSearchMusic " + paramsObj + " openMv:" + z16, null);
        String strOptString = paramsObj.optString("musicId", "");
        String strOptString2 = paramsObj.optString("songName", "");
        String strOptString3 = paramsObj.optString("singerName", "");
        String strOptString4 = paramsObj.optString("musicWebUrl", "");
        String strOptString5 = paramsObj.optString("albumUrl", "");
        String strOptString6 = paramsObj.optString("musicDataUrl", "");
        String strOptString7 = paramsObj.optString("musicAppId", "");
        String strOptString8 = paramsObj.optString("songLyric", "");
        String strOptString9 = paramsObj.optString("albumName", "");
        String strOptString10 = paramsObj.optString(FFmpegMetadataRetriever.METADATA_KEY_GENRE, "");
        String strOptString11 = paramsObj.optString("identification", "");
        String strValueOf = strOptString;
        paramsObj.optLong("issueDate", 0L);
        long jOptLong = paramsObj.optLong("duration", 0L);
        paramsObj.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "");
        paramsObj.optInt(FFmpegMetadataRetriever.METADATA_KEY_COPYRIGHT, 0);
        paramsObj.optString("mvObjectId", "");
        paramsObj.optString("mvNonceId", "");
        String strOptString12 = paramsObj.optString("mvCoverUrl", "");
        paramsObj.optString("mvMakerFinderNickname", "");
        paramsObj.optString("musicOperationUrl", "");
        String strOptString13 = paramsObj.optString("mid", "");
        String strOptString14 = paramsObj.optString("listenItem", "");
        paramsObj.optString("sceneNote", "");
        i9 i9Var = (i9) n0.c(i9.class);
        if (strOptString14 == null || wk5.n0.K(strOptString14)) {
            fzVar = new fz();
            fzVar.A(1);
            d10 d10Var = new d10();
            d10Var.D(strOptString2);
            d10Var.C(strOptString3);
            d10Var.B(strOptString4);
            d10Var.z(strOptString6);
            d10Var.y(strOptString7);
            if (strOptString5 == null || wk5.n0.K(strOptString5)) {
                strOptString5 = strOptString12;
            }
            d10Var.t(strOptString5);
            d10Var.x(strOptString8);
            d10Var.A(strOptString13);
            d10Var.w(strOptString11);
            d10Var.s(strOptString9);
            d10Var.u((int) jOptLong);
            d10Var.f239161p = strOptString10;
            d10Var.f239162p0[10] = true;
            fzVar.y(d10Var);
            fzVar.r(fzVar.j().p());
            fzVar.z(fzVar.j().m());
            fzVar.s(fzVar.j().c());
            fzVar.w(true);
        } else {
            fzVar = w4.b(strOptString14);
            if (fzVar == null) {
                m2.e("MicroMsg.WebSearch.WebSearchUtils", "playSearchMusic listenItem parse failed", null);
                return;
            }
        }
        if (strValueOf.length() == 0) {
            strValueOf = fzVar.getListenId();
        }
        if (strValueOf.length() == 0) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        kb0 kb0Var = new kb0();
        kb0Var.j(fzVar);
        kb0Var.g(strValueOf);
        vc0 vc0Var = vc0.TingScene_WXSearch;
        x74.e eVar = new x74.e(null, 0, 2000, !z16, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null);
        if (z16) {
            h9 h9VarKa = ((k8) i9Var).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h9.d(h9VarKa, context, true, kb0Var, eVar, null, null, vc0Var, null, 176, null);
            ((b6) ((g9) n0.c(g9.class))).ma(kb0Var, vc0Var);
            return;
        }
        k8 k8Var = (k8) i9Var;
        k8Var.getClass();
        String strB = kb0Var.b();
        kotlin.jvm.internal.o.d(strB);
        if (k8Var.hb(strB)) {
            k8Var.lb();
        } else if (k8Var.Ta(strB)) {
            k8Var.Mb();
        } else {
            k8Var.ob(strB, kb0Var, eVar);
        }
    }

    public final void b(Context context, r0 r0Var, String str, String str2, boolean z16, String str3) {
        o3 o3Var = new o3(context);
        o3Var.i(R.layout.ed3);
        TextView textView = (TextView) o3Var.f198538g.findViewById(R.id.ob2);
        TextView textView2 = (TextView) o3Var.f198538g.findViewById(R.id.oad);
        Button button = (Button) o3Var.f198538g.findViewById(R.id.kao);
        Button button2 = (Button) o3Var.f198538g.findViewById(R.id.b5i);
        ImageView imageView = (ImageView) o3Var.f198538g.findViewById(R.id.d9m);
        xa0.g0 g0Var = (xa0.g0) n0.c(xa0.g0.class);
        int textSize = (int) textView.getTextSize();
        wa0.h0 h0Var = (wa0.h0) g0Var;
        CharSequence charSequenceAa = h0Var.aa(context, str, "#", textSize, xa0.f0.Medium, context.getColor(R.color.BW_0_Alpha_0_5));
        textView.setText(h0Var.aa(context, str2, "#", textSize, xa0.f0.Heavy, context.getColor(R.color.FG_0)));
        textView2.setText(charSequenceAa);
        if (z16) {
            imageView.setImageDrawable(context.getDrawable(R.drawable.cgo));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        button.setOnClickListener(new a0(c0Var, o3Var, str3, r0Var));
        button.setText(context.getResources().getString(R.string.i9));
        button2.setOnClickListener(new b0(c0Var2, o3Var, str3, r0Var, c0Var));
        o3Var.l(new c0(c0Var, c0Var2, str3, r0Var));
        o3Var.A();
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "show education pop window", null);
    }

    public final void c(Context context, r0 callback, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        g3 g3Var = new g3(context);
        if (((wa0.h0) ((xa0.g0) n0.c(xa0.g0.class))).da()) {
            String string2 = context.getString(R.string.oap);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (z16) {
                string = context.getString(R.string.oao);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                string = context.getString(R.string.oaq);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            b(context, callback, string, string2, false, "tophitory_show_comment_dialog");
            return;
        }
        String string3 = context.getString(z16 ? R.string.k1a : R.string.k1b);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        Drawable drawableE = gk.e(context, R.raw.icons_outlined_news, context.getResources().getColor(R.color.ao));
        ImageView imageView = g3Var.S;
        imageView.setImageDrawable(drawableE);
        imageView.setVisibility(0);
        TextView textView = g3Var.M;
        textView.setText(string3);
        textView.setVisibility(0);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        d0 d0Var = new d0(g3Var, callback);
        Button button = g3Var.N;
        button.setOnClickListener(d0Var);
        g3Var.P.setOnClickListener(new e0(c0Var, g3Var, callback));
        button.setText(context.getResources().getString(R.string.i9));
        g3Var.l(new f0(g3Var, c0Var, callback));
        g3Var.A();
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "show education pop window", null);
    }

    public final void d(Context context, r0 callback, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        g3 g3Var = new g3(context);
        Drawable drawableE = gk.e(context, R.raw.icons_outlined_news, context.getResources().getColor(R.color.ao));
        ImageView imageView = g3Var.S;
        imageView.setImageDrawable(drawableE);
        imageView.setVisibility(0);
        Drawable drawable = context.getDrawable(R.drawable.cgo);
        ImageView imageView2 = g3Var.R;
        imageView2.setImageDrawable(drawable);
        imageView2.setVisibility(0);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        TextView textView = g3Var.M;
        textView.setText(str);
        textView.setVisibility(0);
        g0 g0Var = new g0(g3Var, callback);
        Button button = g3Var.N;
        button.setOnClickListener(g0Var);
        g3Var.P.setOnClickListener(new h0(c0Var, g3Var, callback));
        button.setText(context.getResources().getString(R.string.i9));
        g3Var.l(new i0(g3Var, c0Var, callback));
        g3Var.A();
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "show education pop window", null);
    }

    public final boolean e(String str) {
        int i16;
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "vibrateShort , type = " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object systemService = a3.f181960a.getSystemService("vibrator");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator vibrator = (Vibrator) systemService;
            Object obj = jSONObject.get("style");
            char c16 = kotlin.jvm.internal.o.b(obj, "light") ? (char) 1 : kotlin.jvm.internal.o.b(obj, oa.b.MEDIUM) ? (char) 2 : kotlin.jvm.internal.o.b(obj, "heavy") ? (char) 3 : '\uffff';
            long j16 = 50;
            if ('\ufffe' == c16) {
                vibrator.vibrate(50L);
                return true;
            }
            if ('\uffff' == c16) {
                vibrator.vibrate(50L);
                return true;
            }
            if (Build.VERSION.SDK_INT < 26 || !vibrator.hasAmplitudeControl()) {
                vibrator.vibrate(50L);
            } else {
                if (c16 == 1) {
                    i16 = 128;
                    j16 = 15;
                } else if (c16 == 2) {
                    i16 = 192;
                } else if (c16 == 3) {
                    i16 = 255;
                    j16 = 85;
                } else {
                    i16 = -1;
                }
                if (-1 == i16) {
                    vibrator.vibrate(j16);
                } else {
                    vibrator.vibrate(VibrationEffect.createOneShot(j16, i16));
                }
            }
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchUtils", e16, a1.NAME, new Object[0]);
            return false;
        }
    }
}
