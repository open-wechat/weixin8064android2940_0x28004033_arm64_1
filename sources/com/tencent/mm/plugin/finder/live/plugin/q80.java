package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Message;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import wq4.al2;

/* loaded from: classes3.dex */
public final class q80 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f107950p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f107951q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f107952r;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f107953s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f107954t;

    /* renamed from: u, reason: collision with root package name */
    public xd2.r f107955u;

    /* renamed from: v, reason: collision with root package name */
    public xd2.r f107956v;

    /* renamed from: w, reason: collision with root package name */
    public int f107957w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f107958x;

    /* renamed from: y, reason: collision with root package name */
    public kotlinx.coroutines.q2 f107959y;

    /* renamed from: z, reason: collision with root package name */
    public final j80 f107960z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q80(ViewGroup root, aj0.c statusMonitor, al2 al2Var) {
        super(root, statusMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107950p = oh5.h.a(new h80(root));
        this.f107951q = oh5.h.a(new i80(root));
        this.f107952r = true;
        this.f107953s = new LinkedHashMap();
        this.f107954t = new LinkedHashMap();
        this.f107960z = new j80(this);
        ((zd2.f6) P0(zd2.f6.class)).f443778g.setValue(Boolean.valueOf(md2.k4.f304092a.L0().getInt(x1(), 1) == 1));
    }

    public static final void s1(q80 q80Var) {
        q80Var.f107955u = null;
        q80Var.f107956v = null;
        q80Var.w1().setText("");
        Object value = ((oh5.n) q80Var.f107951q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText("");
        q80Var.f107953s.clear();
        q80Var.f107954t.clear();
        q80Var.f107952r = true;
        kotlinx.coroutines.q2 q2Var = q80Var.f107958x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        j80 j80Var = q80Var.f107960z;
        j80Var.removeMessages(1);
        j80Var.removeMessages(2);
    }

    public static final void t1(q80 q80Var, String str, int i16, int i17, int i18) {
        q80Var.getClass();
        boolean z16 = false;
        if (str.length() > 0) {
            xd2.r rVar = i18 == 1 ? q80Var.f107955u : q80Var.f107956v;
            if (rVar != null && i16 == rVar.f422767c) {
                z16 = true;
            }
            if (z16) {
                if (rVar != null) {
                    rVar.f422766b = str;
                    rVar.f422768d = i17;
                    q80Var.C1(rVar);
                    return;
                }
                return;
            }
            if (rVar != null) {
                String strB1 = rVar.f422766b;
                if (strB1 == null) {
                    strB1 = "";
                }
                int i19 = rVar.f422769e;
                if (i19 > 0) {
                    strB1 = q80Var.B1(strB1, i19, strB1.length());
                }
                (rVar.f422765a == 1 ? q80Var.f107953s : q80Var.f107954t).put(Integer.valueOf(rVar.f422767c), strB1);
            }
            xd2.r rVar2 = new xd2.r(i18, str, i16, i17, 0, 16, null);
            if (i18 == 2) {
                q80Var.f107956v = rVar2;
            } else {
                q80Var.f107955u = rVar2;
            }
            q80Var.C1(rVar2);
        }
    }

    public final void A1(int i16, int i17, int i18) {
        int iB;
        if (i18 == 0) {
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        int i19 = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y;
        if (v0()) {
            iB = is4.a.b(viewGroup.getContext(), 16);
        } else {
            iB = (((zd2.v0) P0(zd2.v0.class)).N4() ? is4.a.b(viewGroup.getContext(), 4) : is4.a.b(viewGroup.getContext(), 16)) + (i19 - (i17 + i18));
        }
        if (v0()) {
            this.f107957w = y1();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "requestLayout bottomMargin: " + iB + " maxWidth: " + this.f107957w, null);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = iB;
                marginLayoutParams.width = this.f107957w;
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = iB;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "requestLayout bottomMargin: " + iB, null);
    }

    public final String B1(String str, int i16, int i17) {
        if (i16 >= str.length() || i17 > str.length()) {
            return "";
        }
        String strSubstring = str.substring(i16, i17);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void C1(xd2.r rVar) {
        TextView textViewW1;
        j80 j80Var;
        oh5.l lVar;
        String strE0;
        boolean z16;
        String str;
        if (rVar.f422765a == 2) {
            Object value = ((oh5.n) this.f107951q).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            textViewW1 = (TextView) value;
        } else {
            textViewW1 = w1();
        }
        int i16 = rVar.f422765a;
        LinkedHashMap linkedHashMap = i16 == 1 ? this.f107953s : this.f107954t;
        String str2 = rVar.f422766b;
        String str3 = str2 == null ? "" : str2;
        int i17 = rVar.f422769e;
        String strB1 = i17 > 0 ? B1(str3, i17, str3.length()) : str3;
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            sb6.append((String) ((Map.Entry) it.next()).getValue());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strConcat = string.concat(strB1);
        int maxLines = textViewW1.getMaxLines();
        j80 j80Var2 = this.f107960z;
        j80Var2.removeMessages(i16);
        if (z1(strConcat, maxLines)) {
            textViewW1.setText(v1(strConcat));
            return;
        }
        try {
            int length = strConcat.length();
            List listE = new wk5.t("(?<=\\u002e)|(?<=\\u002c)|(?<=\\u0020)|(?<=\\uff0c)|(?<=\\uff1f)|(?<=\\u3002)|(?<=\\uff1b)|(\n)|(\r)").e(strConcat, 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i18 = size - 1;
            String str4 = strConcat;
            while (true) {
                if (i18 <= 0) {
                    j80Var = j80Var2;
                    strE0 = "";
                    z16 = false;
                    break;
                }
                j80Var = j80Var2;
                try {
                    String strE02 = ph5.n0.e0(arrayList.subList(0, i18), "", null, null, 0, "", null, 46, null);
                    if (z1(strE02, maxLines)) {
                        strE0 = ph5.n0.e0(arrayList.subList(i18, size), "", null, null, 0, "", null, 46, null);
                        str4 = strE02;
                        z16 = true;
                        break;
                    } else {
                        i18--;
                        str4 = strE02;
                        j80Var2 = j80Var;
                    }
                } catch (Exception unused) {
                    lVar = new oh5.l("", "");
                    String str5 = (String) lVar.f319907d;
                    textViewW1.setText(v1(str5));
                    rVar.f422769e = (wk5.n0.M(str3, str5, 0, false, 6, null) + str5.length()) - string.length();
                    linkedHashMap.clear();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i16;
                    messageObtain.obj = lVar.f319908e;
                    j80Var.sendMessageDelayed(messageObtain, 1000L);
                }
            }
            if (z16) {
                str = str4;
            } else {
                int lineEnd = new StaticLayout(strConcat, 0, strConcat.length(), w1().getPaint(), this.f107957w, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineEnd(0);
                int i19 = lineEnd - 1;
                if (i19 > 0) {
                    lineEnd = i19;
                }
                String strSubstring = strConcat.substring(0, lineEnd);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                String strSubstring2 = strConcat.substring(lineEnd, length);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                strE0 = strSubstring2;
                str = strSubstring;
            }
            lVar = new oh5.l(str, strE0);
        } catch (Exception unused2) {
            j80Var = j80Var2;
        }
        String str52 = (String) lVar.f319907d;
        textViewW1.setText(v1(str52));
        rVar.f422769e = (wk5.n0.M(str3, str52, 0, false, 6, null) + str52.length()) - string.length();
        linkedHashMap.clear();
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = i16;
        messageObtain2.obj = lVar.f319908e;
        j80Var.sendMessageDelayed(messageObtain2, 1000L);
    }

    public final void D1(String str) {
        if (((zd2.f6) P0(zd2.f6.class)).f443777f && str != null && !kotlin.jvm.internal.o.b(((zd2.f6) P0(zd2.f6.class)).f443778g.getValue(), Boolean.FALSE) && !((zd2.v0) P0(zd2.v0.class)).Q) {
            try {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                this.f107958x = ld2.u.n(this, kotlinx.coroutines.internal.b0.f293133a, null, new p80(this, str, null), 2, null);
                return;
            } catch (Exception e16) {
                j42.c.a(e16, "FinderLiveSubtitlePlugin, exception updateSubtitle msg: ".concat(str));
                return;
            }
        }
        if (!this.f107952r || str == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "updateSubtitle msg:" + str + ", disable subtitle!", null);
        this.f107952r = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107960z.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        ((zd2.x6) P0(zd2.x6.class)).f444333g.observe(this, new k80(this));
        ((zd2.x6) P0(zd2.x6.class)).f444340q.observe(this, new l80(this));
        ((zd2.f6) P0(zd2.f6.class)).f443778g.observe(this, new m80(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void u1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "checkVisible enableSubtitle:" + ((zd2.f6) P0(zd2.f6.class)).f443777f, null);
        if (!((zd2.f6) P0(zd2.f6.class)).f443777f || ((zd2.v0) P0(zd2.v0.class)).Q) {
            return;
        }
        K0(0);
        if (!v0()) {
            ViewGroup viewGroup = this.f3734d;
            this.f107957w = (int) (com.tencent.mm.ui.nk.b(viewGroup.getContext()).x - (viewGroup.getContext().getResources().getDimensionPixelOffset(R.dimen.f36506cn) * 2));
        } else if (((zd2.v0) P0(zd2.v0.class)).a7()) {
            this.f107957w = y1();
        }
    }

    public final String v1(String str) {
        int i16 = 0;
        for (int i17 = 0; i17 < str.length(); i17++) {
            if (!Pattern.compile("(?<=\\u002e)|(?<=\\u002c)|(?<=\\u0020)|(?<=\\uff0c)|(?<=\\uff1f)|(?<=\\u3002)|(?<=\\uff1b)|(\n)|(\r)").matcher(String.valueOf(str.charAt(i17))).find()) {
                break;
            }
            i16++;
        }
        return B1(str, i16, str.length());
    }

    public final TextView w1() {
        Object value = ((oh5.n) this.f107950p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final String x1() {
        return "Subtitle_" + ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.f107952r = true;
        ((zd2.f6) P0(zd2.f6.class)).f443779h = false;
    }

    public final int y1() {
        return ((int) (com.tencent.mm.ui.nk.b(r0.getContext()).y * (((zd2.v0) P0(zd2.v0.class)).f444162i2 / ((zd2.v0) P0(zd2.v0.class)).f444167j2))) - is4.a.b(this.f3734d.getContext(), 32);
    }

    public final boolean z1(String str, int i16) {
        return new StaticLayout(str, 0, str.length(), w1().getPaint(), this.f107957w, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= i16;
    }
}
