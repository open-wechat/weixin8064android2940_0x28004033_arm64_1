package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class v1 extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f349167b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(x1 x1Var, int i16) {
        super(x1Var);
        this.f349167b = x1Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        View viewInflate;
        int i16;
        x1 x1Var = (x1) gVar;
        w1 w1Var = (w1) eVar;
        x1 x1Var2 = this.f349167b;
        mq4.u uVar = x1Var2.f349185t;
        if (uVar == null) {
            m2.e("MicroMsg.FTSWXPayNotifyMsgContentDataItem", "template is not init", null);
        } else {
            if (x8.K0(uVar.f306273d)) {
                w1Var.f349170a.setVisibility(8);
            } else {
                w1Var.f349170a.setVisibility(0);
                w1Var.f349171b.setUrl(x1Var2.f349185t.f306277h);
                e3.a(e(w1Var.f349172c, x1Var2.f349185t.f306273d, x1Var2.f283907e), w1Var.f349172c);
                e3.a(x1Var.f349184s, w1Var.f349173d);
            }
            mq4.u uVar2 = x1Var2.f349185t;
            if (uVar2.f306276g || x8.K0(uVar2.f306274e)) {
                w1Var.f349174e.setVisibility(8);
            } else {
                w1Var.f349174e.setVisibility(0);
                e3.a(e(w1Var.f349175f, x1Var2.f349185t.f306274e, x1Var2.f283907e), w1Var.f349175f);
                String str = x1Var2.f349185t.f306275f;
                if (str == null) {
                    str = "";
                }
                String lowerCase = str.toLowerCase();
                String strG = x1Var.g();
                if (strG == null) {
                    strG = "";
                }
                boolean zContains = lowerCase.contains(strG.toLowerCase());
                if (x8.K0(x1Var2.f349185t.f306275f) || !zContains) {
                    w1Var.f349176g.setVisibility(8);
                } else {
                    w1Var.f349176g.setVisibility(0);
                    e3.a(e(w1Var.f349176g, x1Var2.f349185t.f306275f, x1Var2.f283907e), w1Var.f349176g);
                }
            }
        }
        String strG2 = x1Var.g();
        List list = x1Var2.f349185t.f306281l;
        if (list == null || ((ArrayList) list).isEmpty() || x8.K0(strG2)) {
            w1Var.f349177h.removeAllViews();
            w1Var.f349177h.setVisibility(8);
            return;
        }
        Iterator it = ((ArrayList) x1Var2.f349185t.f306281l).iterator();
        int iMax = 0;
        while (it.hasNext()) {
            String str2 = ((mq4.t) it.next()).f306267a;
            if (x8.K0(str2)) {
                i16 = 0;
            } else {
                int i17 = 0;
                i16 = 0;
                while (i17 < str2.length()) {
                    int i18 = i17 + 1;
                    i16 = str2.substring(i17, i18).matches("[\u0391-\uffe5]") ? i16 + 2 : i16 + 1;
                    i17 = i18;
                }
            }
            iMax = Math.max((i16 + 1) / 2, iMax);
        }
        int iMin = Math.min(iMax, 8);
        Iterator it5 = ((ArrayList) x1Var2.f349185t.f306281l).iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            mq4.t tVar = (mq4.t) it5.next();
            boolean z16 = tVar.f306269c;
            String str3 = tVar.f306268b;
            if (str3 == null) {
                str3 = "";
            }
            boolean zContains2 = str3.toLowerCase().contains((strG2 == null ? "" : strG2).toLowerCase());
            if (z16 || zContains2) {
                if (i19 < w1Var.f349177h.getChildCount()) {
                    viewInflate = w1Var.f349177h.getChildAt(i19);
                } else {
                    viewInflate = LayoutInflater.from(context).inflate(R.layout.dfa, (ViewGroup) null);
                    w1Var.f349177h.addView(viewInflate);
                }
                TextView textView = (TextView) viewInflate.findViewById(R.id.q86);
                textView.setText(e(textView, tVar.f306267a + "\uff1a" + tVar.f306268b, x1Var2.f283907e));
                textView.setEms(iMin);
                i19++;
            }
        }
        if (i19 < w1Var.f349177h.getChildCount()) {
            LinearLayout linearLayout = w1Var.f349177h;
            linearLayout.removeViews(i19, linearLayout.getChildCount() - i19);
        }
        w1Var.f349177h.setVisibility(0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.df_, viewGroup, false);
        w1 w1Var = this.f349167b.f349187v;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.q7m);
        float fB = is4.a.b(context, 8);
        if (linearLayout != null) {
            linearLayout.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (linearLayout != null) {
            linearLayout.setClipToOutline(true);
        }
        w1Var.f349170a = (ViewGroup) viewInflate.findViewById(R.id.hhp);
        CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.a_4);
        w1Var.f349171b = cdnImageView;
        float fB2 = is4.a.b(context, 20);
        if (cdnImageView != null) {
            cdnImageView.setOutlineProvider(new t55.a(true, true, fB2));
        }
        if (cdnImageView != null) {
            cdnImageView.setClipToOutline(true);
        }
        w1Var.f349172c = (TextView) viewInflate.findViewById(R.id.kbq);
        w1Var.f349173d = (TextView) viewInflate.findViewById(R.id.gxw);
        w1Var.f349174e = (ViewGroup) viewInflate.findViewById(R.id.hjo);
        w1Var.f349175f = (TextView) viewInflate.findViewById(R.id.odf);
        w1Var.f349176g = (TextView) viewInflate.findViewById(R.id.nrm);
        w1Var.f349177h = (LinearLayout) viewInflate.findViewById(R.id.i2b);
        viewInflate.setTag(w1Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        x1 x1Var = (x1) gVar;
        Intent intent = new Intent();
        boolean z16 = x8.f182599a;
        intent.putExtra("Chat_User", "gh_3dfda90e39d6");
        intent.putExtra("finish_direct", true);
        intent.putExtra("from_service_notify_content_search", true);
        intent.putExtra("need_hight_item", true);
        intent.putExtra("chat_from_scene", 8);
        intent.putExtra("msg_local_id", x1Var.f349183r);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27229, 1, 7, this.f349167b.g(), 0, 0, Long.valueOf(x1Var.f349182q.f233146f / 1000));
        return true;
    }

    public final CharSequence e(TextView textView, CharSequence charSequence, fs2.q qVar) {
        fs2.i iVarA = fs2.i.a(charSequence, qVar);
        iVarA.f233073h = textView.getPaint();
        return es2.q.d(iVarA).f233078a;
    }
}
