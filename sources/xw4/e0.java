package xw4;

import android.content.Context;
import android.database.Cursor;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.BaseAdapter;
import android.widget.TextView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.bizchat.BizChatSearchUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import wq4.f65;
import wq4.im;
import wq4.oi;
import wq4.pi;
import wq4.qi;
import wq4.ri;

/* loaded from: classes7.dex */
public class e0 extends BaseAdapter implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int N = 0;
    public k0 A;
    public k0 C;

    /* renamed from: d */
    public final String f428029d;

    /* renamed from: e */
    public final int f428030e;

    /* renamed from: f */
    public String f428031f;

    /* renamed from: g */
    public wu0.g f428032g;

    /* renamed from: h */
    public final Context f428033h;

    /* renamed from: i */
    public int f428034i;

    /* renamed from: m */
    public boolean f428035m;

    /* renamed from: n */
    public boolean f428036n;

    /* renamed from: o */
    public boolean f428037o;

    /* renamed from: t */
    public List f428042t;

    /* renamed from: u */
    public k0 f428043u;

    /* renamed from: w */
    public k0 f428045w;

    /* renamed from: x */
    public k0 f428046x;

    /* renamed from: z */
    public k0 f428048z;

    /* renamed from: p */
    public final ArrayList f428038p = new ArrayList();

    /* renamed from: q */
    public final ArrayList f428039q = new ArrayList();

    /* renamed from: r */
    public final ArrayList f428040r = new ArrayList();

    /* renamed from: s */
    public final ArrayList f428041s = new ArrayList();

    /* renamed from: v */
    public final ArrayList f428044v = new ArrayList();

    /* renamed from: y */
    public final ArrayList f428047y = new ArrayList();
    public final ArrayList B = new ArrayList();
    public boolean D = true;
    public boolean E = false;
    public boolean F = false;
    public boolean G = true;
    public boolean H = true;
    public int I = 0;

    /* renamed from: J */
    public int f428028J = 0;
    public int K = 0;
    public boolean L = false;
    public int M = 0;

    public e0(Context context, String str, String str2, int i16) {
        boolean z16 = false;
        this.f428033h = context;
        this.f428029d = str;
        this.f428030e = i16;
        this.f428035m = i16 == 1 || i16 == 2;
        this.f428036n = i16 == 1 || i16 == 3;
        if (!x8.K0(str2) && (i16 == 1 || i16 == 4)) {
            z16 = true;
        }
        this.f428037o = z16;
        this.f428034i = i16 != 1 ? Integer.MAX_VALUE : 3;
        wu0.f fVar = new wu0.f();
        String str3 = cu0.r.f206087a;
        fVar.f417286g = vj.b.a(str);
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        this.f428032g = fVar.a();
        if (this.f428037o) {
            ArrayList arrayList = new ArrayList();
            Cursor cursorK1 = x2.Ka().K1(str2, true);
            while (cursorK1.moveToNext()) {
                im imVar = new im();
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorK1);
                vj.o oVar = new vj.o();
                oVar.convertFrom(cursorK1);
                imVar.f401714d = d3Var.h1();
                imVar.f401715e = d3Var;
                imVar.f401716f = oVar;
                vw4.n nVar = new vw4.n();
                nVar.f387048b = imVar;
                if (oVar.L0()) {
                    nVar.f387047a = "!1";
                } else if (imVar.f401715e.z2()) {
                    nVar.f387047a = "!2";
                } else {
                    int iH2 = imVar.f401715e.h2();
                    if (iH2 >= 97 && iH2 <= 122) {
                        iH2 -= 32;
                    }
                    if (iH2 < 65 || iH2 > 90) {
                        nVar.f387047a = "#";
                    } else {
                        nVar.f387047a = ((char) iH2) + "";
                    }
                }
                arrayList.add(nVar);
            }
            cursorK1.close();
            Collections.sort(arrayList, new d0(this, null));
            this.f428042t = arrayList;
        }
        if (this.f428035m) {
            n8.e().a(1364, this);
        }
    }

    public final void a() {
        this.M = 0;
        this.f428039q.clear();
        this.f428038p.clear();
        this.f428040r.clear();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public k0 getItem(int i16) {
        int i17 = this.I;
        if (i16 >= i17) {
            int i18 = this.f428028J;
            if (i16 < i18) {
                if (i16 == i17) {
                    if (this.f428046x == null) {
                        this.f428046x = new k0(5, 2);
                    }
                    return this.f428046x;
                }
                if (i16 == this.K - 1 && this.G && d()) {
                    if (this.f428048z == null) {
                        this.f428048z = new k0(3, 2);
                    }
                    return this.f428048z;
                }
                int i19 = (i16 - this.I) - 1;
                if (i19 >= 0) {
                    ArrayList arrayList = this.f428047y;
                    if (i19 < arrayList.size()) {
                        return (k0) arrayList.get(i19);
                    }
                }
            } else {
                if (i16 == i18) {
                    if (this.A == null) {
                        this.A = new k0(5, 3);
                    }
                    return this.A;
                }
                if (i16 == this.K - 1 && this.H && d()) {
                    if (this.C == null) {
                        this.C = new k0(3, 3);
                    }
                    return this.C;
                }
                int i26 = (i16 - this.f428028J) - 1;
                if (i26 >= 0) {
                    ArrayList arrayList2 = this.B;
                    if (i26 < arrayList2.size()) {
                        return (k0) arrayList2.get(i26);
                    }
                }
            }
        } else {
            if (i16 == 0) {
                if (this.f428043u == null) {
                    this.f428043u = new k0(5, 1);
                }
                return this.f428043u;
            }
            if (i16 == i17 - 1 && this.E && d()) {
                if (this.f428045w == null) {
                    this.f428045w = new k0();
                }
                k0 k0Var = this.f428045w;
                k0Var.f428075a = 4;
                k0Var.f428076b = 1;
                return this.f428045w;
            }
            if (i16 == this.I - 1 && this.D && d()) {
                if (this.f428045w == null) {
                    this.f428045w = new k0();
                }
                k0 k0Var2 = this.f428045w;
                k0Var2.f428075a = 3;
                k0Var2.f428076b = 1;
                return this.f428045w;
            }
            int i27 = i16 - 1;
            if (i27 >= 0) {
                ArrayList arrayList3 = this.f428044v;
                if (i27 < arrayList3.size()) {
                    return (k0) arrayList3.get(i27);
                }
            }
        }
        return new k0();
    }

    public final boolean d() {
        return this.f428030e == 1;
    }

    public final boolean f() {
        return this.f428030e == 2;
    }

    public final void g() {
        BizChatSearchUI bizChatSearchUI = (BizChatSearchUI) this.f428033h;
        bizChatSearchUI.getClass();
        if (d()) {
            if (x8.K0(this.f428031f)) {
                bizChatSearchUI.f186342o.setVisibility(8);
                bizChatSearchUI.f186341n.setVisibility(8);
                return;
            } else if (this.K <= 0) {
                bizChatSearchUI.f186342o.setVisibility(0);
                bizChatSearchUI.f186341n.setVisibility(8);
                return;
            } else {
                bizChatSearchUI.f186342o.setVisibility(8);
                bizChatSearchUI.f186341n.setVisibility(0);
                return;
            }
        }
        if (x8.K0(this.f428031f)) {
            bizChatSearchUI.f186342o.setVisibility(0);
            bizChatSearchUI.f186342o.setText("");
            bizChatSearchUI.f186341n.setVisibility(8);
        } else if (f() && this.E) {
            bizChatSearchUI.f186342o.setVisibility(0);
            bizChatSearchUI.f186342o.setText(R.string.ao7);
            bizChatSearchUI.f186341n.setVisibility(8);
        } else if (f() && this.L) {
            bizChatSearchUI.f186342o.setVisibility(0);
            bizChatSearchUI.f186342o.setText(R.string.ao8);
            bizChatSearchUI.f186341n.setVisibility(8);
        } else if (this.K <= 0) {
            bizChatSearchUI.f186342o.setVisibility(0);
            TextView textView = bizChatSearchUI.f186342o;
            String string = bizChatSearchUI.getString(R.string.icq);
            String string2 = bizChatSearchUI.getString(R.string.icp);
            String str = this.f428031f;
            textView.setText(es2.q.e(string, string2, fs2.i.e(str, str, false, false)).f233078a);
            bizChatSearchUI.f186341n.setVisibility(8);
        } else {
            bizChatSearchUI.f186342o.setVisibility(8);
            bizChatSearchUI.f186341n.setVisibility(0);
        }
        if (f()) {
            if (this.F) {
                bizChatSearchUI.L6(1);
            } else if (this.D) {
                bizChatSearchUI.L6(2);
            } else {
                bizChatSearchUI.L6(0);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.K;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        k0 item = getItem(i16);
        if (item != null) {
            return item.f428075a;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0362  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r27, android.view.View r28, android.view.ViewGroup r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xw4.e0.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 7;
    }

    public final void h(boolean z16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4 = this.f428044v;
        arrayList4.clear();
        ArrayList arrayList5 = this.f428047y;
        arrayList5.clear();
        ArrayList arrayList6 = this.B;
        arrayList6.clear();
        int i16 = 0;
        while (true) {
            int i17 = this.f428034i;
            arrayList = this.f428039q;
            if (i16 >= Math.min(i17, arrayList.size())) {
                break;
            }
            arrayList4.add(new k0(1, arrayList.get(i16)));
            i16++;
        }
        int i18 = 0;
        while (true) {
            int i19 = this.f428034i;
            arrayList2 = this.f428040r;
            if (i18 >= Math.min(i19, arrayList2.size())) {
                break;
            }
            arrayList5.add(new k0(2, arrayList2.get(i18)));
            i18++;
        }
        int i26 = 0;
        while (true) {
            int i27 = this.f428034i;
            arrayList3 = this.f428041s;
            if (i26 >= Math.min(i27, arrayList3.size())) {
                break;
            }
            arrayList6.add(new k0(6, arrayList3.get(i26)));
            i26++;
        }
        int size = arrayList.size();
        int size2 = arrayList2.size();
        int size3 = arrayList3.size();
        if (this.f428030e != 2) {
            this.D = arrayList.size() > this.f428034i;
        }
        this.G = arrayList2.size() > this.f428034i;
        int size4 = arrayList3.size();
        int i28 = this.f428034i;
        this.H = size4 > i28;
        if (size > 0 || this.E) {
            int iMin = Math.min(size, i28) + 1;
            if (d()) {
                iMin = ((this.E || this.D) ? 1 : 0) + iMin;
            } else {
                iMin = iMin;
            }
        }
        this.I = iMin;
        if (size2 > 0) {
            iMin = iMin + 1 + Math.min(size2, this.f428034i);
            if (d()) {
                iMin += this.G ? 1 : 0;
            }
        }
        this.f428028J = iMin;
        if (size3 > 0) {
            iMin = iMin + 1 + Math.min(size3, this.f428034i);
            if (d()) {
                iMin += this.H ? 1 : 0;
            }
        }
        this.K = iMin;
        if (z16) {
            notifyDataSetChanged();
            g();
        }
    }

    public final void j(String str) {
        List list;
        im imVar;
        ArrayList arrayList = this.f428041s;
        arrayList.clear();
        if (!x8.K0(str) && (list = this.f428042t) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                vw4.n nVar = (vw4.n) it.next();
                boolean z16 = false;
                if (!x8.K0(str) && nVar != null && (imVar = (im) nVar.f387048b) != null) {
                    String strL2 = imVar.f401715e.l2();
                    String strY0 = imVar.f401715e.Y0();
                    String strZ0 = imVar.f401715e.Z0();
                    String upperCase = str.toUpperCase();
                    if ((!x8.K0(strL2) && strL2.toUpperCase().indexOf(upperCase) != -1) || ((!x8.K0(strY0) && strY0.toUpperCase().indexOf(upperCase) != -1) || (!x8.K0(strZ0) && strZ0.toUpperCase().startsWith(upperCase)))) {
                        z16 = true;
                    }
                }
                if (z16) {
                    arrayList.add(nVar);
                }
            }
        }
        h(true);
    }

    public final void k(String str, boolean z16) {
        ArrayList arrayList;
        cu0.g gVarFa = x2.Fa();
        gVarFa.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (!x8.K0(str)) {
            StringBuilder sb6 = new StringBuilder("select BizChatInfo.* from BizChatConversation , BizChatInfo where BizChatConversation.brandUserName = '");
            String str2 = this.f428029d;
            sb6.append(str2);
            sb6.append("' and BizChatInfo.brandUserName = '");
            sb6.append(str2);
            sb6.append("' and BizChatConversation.bizChatId = BizChatInfo.bizChatLocalId and BizChatInfo.chatName like '%");
            sb6.append(str);
            sb6.append("%' order by BizChatConversation.flag desc , BizChatConversation.lastMsgTime desc");
            Cursor cursorRawQuery = gVarFa.rawQuery(sb6.toString(), new String[0]);
            if (cursorRawQuery != null) {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        cu0.h hVar = new cu0.h();
                        hVar.convertFrom(cursorRawQuery);
                        arrayList2.add(hVar);
                    } while (cursorRawQuery.moveToNext());
                }
                cursorRawQuery.close();
            }
        }
        a();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f428039q;
            if (!zHasNext) {
                break;
            }
            cu0.h hVar2 = (cu0.h) it.next();
            boolean zG0 = hVar2.G0();
            if (zG0 && this.f428036n) {
                this.f428040r.add(hVar2);
            } else if (!zG0 && this.f428035m) {
                arrayList.add(hVar2);
                this.f428038p.add(hVar2);
            }
        }
        if (this.f428035m) {
            this.E = arrayList.size() <= this.f428034i;
        }
        h(z16);
    }

    public final SpannableString l(Context context, Spannable spannable, int i16) {
        SpannableString spannableStringIa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, spannable, i16);
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannable.getSpans(0, spannable.length(), ForegroundColorSpan.class);
        if (foregroundColorSpanArr != null) {
            for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                spannableStringIa.setSpan(foregroundColorSpan, spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), spannable.getSpanFlags(foregroundColorSpan));
            }
        }
        return spannableStringIa;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f65 f65Var;
        boolean z16;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.protobuf.f fVar2;
        if (this.f428035m && n1Var.getType() == 1364 && (n1Var instanceof cu0.e0)) {
            this.F = false;
            cu0.e0 e0Var = (cu0.e0) n1Var;
            qi qiVar = null;
            com.tencent.mm.modelbase.o oVar = e0Var.f206027e;
            pi piVar = (oVar == null || (fVar2 = oVar.f66620a.f66594a) == null) ? null : (pi) fVar2;
            String str2 = piVar.f407382e;
            String str3 = piVar.f407381d;
            if (str2.equals(this.f428031f) && str3.equals(this.f428029d) && this.M == piVar.f407383f) {
                if (i16 != 0 || i17 != 0) {
                    if (f()) {
                        this.E = false;
                        this.L = true;
                        g();
                        return;
                    }
                    return;
                }
                com.tencent.mm.modelbase.o oVar2 = e0Var.f206027e;
                if (oVar2 != null && (fVar = oVar2.f66621b.f66604a) != null) {
                    qiVar = (qi) fVar;
                }
                if (qiVar == null || (f65Var = qiVar.f408281d) == null || f65Var.f398833d != 0) {
                    if (f()) {
                        this.E = false;
                        this.L = true;
                        g();
                        return;
                    }
                    return;
                }
                LinkedList<oi> linkedList = qiVar.f408282e;
                boolean z17 = qiVar.f408283f;
                if (str2.equals(this.f428031f)) {
                    this.E = false;
                    this.M += linkedList.size();
                    boolean zD = d();
                    ArrayList arrayList = this.f428038p;
                    ArrayList arrayList2 = this.f428039q;
                    if (zD) {
                        if (arrayList2.size() < arrayList.size()) {
                            k(str2, true);
                            return;
                        } else if (arrayList2.size() > arrayList.size()) {
                            h(true);
                            return;
                        }
                    }
                    if (f()) {
                        this.D = z17;
                    }
                    if (this.f428030e == 3) {
                        return;
                    }
                    for (oi oiVar : linkedList) {
                        ri riVar = oiVar.f406579d;
                        if (!x8.K0(riVar.f409062d)) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (riVar.f409062d.equals(((cu0.h) it.next()).field_bizChatServId)) {
                                        z16 = true;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                            if (!z16) {
                                arrayList2.add(oiVar);
                            }
                        }
                    }
                    h(true);
                }
            }
        }
    }
}
