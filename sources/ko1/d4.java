package ko1;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes10.dex */
public final class d4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: s */
    public static final h3 f291929s = new h3(null);

    /* renamed from: t */
    public static final Map f291930t;

    /* renamed from: d */
    public final CleanChattingDetailUI f291931d;

    /* renamed from: e */
    public List f291932e;

    /* renamed from: f */
    public List f291933f;

    /* renamed from: g */
    public Map f291934g;

    /* renamed from: h */
    public BitSet f291935h;

    /* renamed from: i */
    public long f291936i;

    /* renamed from: m */
    public int f291937m;

    /* renamed from: n */
    public CancellationSignal f291938n;

    /* renamed from: o */
    public final boolean f291939o;

    /* renamed from: p */
    public final a4 f291940p;

    /* renamed from: q */
    public final u3 f291941q;

    /* renamed from: r */
    public final e75.e f291942r;

    static {
        int[] iArr = xl1.h.M;
        v3 v3Var = new v3(null, null, iArr, new long[]{0, Database.DictDefaultMatchValue}, 0, null, 0, false, false, false);
        oh5.l lVar = new oh5.l(v3Var, new r3(v3Var));
        v3 v3Var2 = new v3(null, null, iArr, new long[]{0, Database.DictDefaultMatchValue}, 0, null, 0, true, false, false);
        f291930t = ph5.c1.j(lVar, new oh5.l(v3Var2, new r3(v3Var2)));
    }

    public d4(CleanChattingDetailUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f291931d = activity;
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f291932e = p0Var;
        this.f291933f = p0Var;
        this.f291934g = ph5.q0.f327432d;
        this.f291935h = new BitSet();
        this.f291939o = vs4.c.a();
        this.f291940p = new a4();
        u3 u3Var = new u3(this);
        this.f291941q = u3Var;
        this.f291942r = e75.e.E.a(activity, u3Var, new x3(this));
    }

    public static void A(d4 d4Var, ImageView imageView, String str, boolean z16, boolean z17, int i16, Object obj) {
        wu0.g gVarA;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        d4Var.getClass();
        if (kotlin.jvm.internal.o.b(imageView.getTag(), str)) {
            return;
        }
        vu0.a aVarB = vu0.a.b();
        aVarB.a(null, imageView);
        if (str == null) {
            imageView.setImageDrawable(null);
            return;
        }
        wu0.g gVar = e4.f291973b;
        CleanChattingDetailUI cleanChattingDetailUI = d4Var.f291931d;
        if (gVar == null) {
            int measuredWidth = cleanChattingDetailUI.f90312n.getMeasuredWidth() / 4;
            wu0.f fVar = new wu0.f();
            fVar.f417288i = 1;
            fVar.f417283d = false;
            fVar.f417298s = true;
            fVar.f417289j = measuredWidth;
            fVar.f417290k = measuredWidth;
            e4.f291973b = fVar.a();
        }
        if (z17) {
            wu0.f fVar2 = new wu0.f();
            fVar2.f417288i = 5;
            fVar2.f417283d = false;
            fVar2.f417298s = true;
            fVar2.f417285f = au.a.b(str);
            int measuredWidth2 = cleanChattingDetailUI.f90312n.getMeasuredWidth() / 4;
            fVar2.f417289j = measuredWidth2;
            fVar2.f417290k = measuredWidth2;
            gVarA = fVar2.a();
        } else {
            gVarA = e4.f291973b;
            if (gVarA == null) {
                kotlin.jvm.internal.o.o("imgOpts");
                throw null;
            }
        }
        aVarB.i(str, imageView, gVarA, z16 ? d4Var.f291940p : null);
        imageView.setTag(str);
    }

    public static final void v(d4 d4Var, o3 o3Var) throws Resources.NotFoundException {
        String str;
        jo1.l lVar = (jo1.l) d4Var.f291932e.get(o3Var.f292341d);
        StringBuilder sb6 = new StringBuilder();
        sb6.append("[type] ");
        int i16 = lVar.f281571b;
        if (i16 == 1) {
            str = "IMAGE";
        } else if (i16 == 3) {
            str = "VIDEO";
        } else if (i16 == 4) {
            str = "ATTACH";
        } else if (i16 == 5) {
            str = "RECORD";
        } else if (i16 != 6) {
            str = "??? (" + lVar.f281571b + ')';
        } else {
            str = "NOTE";
        }
        sb6.append(str);
        sb6.append("\n[size] ");
        sb6.append(lVar.f281570a);
        sb6.append(" (");
        sb6.append(ho1.l0.b(lVar.f281570a));
        sb6.append(")\n[nonLinkSize] ");
        sb6.append(lVar.f281583n);
        sb6.append(" (");
        sb6.append(ho1.l0.b(lVar.f281583n));
        sb6.append(")\n[maxLink] ");
        sb6.append(lVar.f281582m);
        sb6.append("\n[files] {\n");
        Iterator it = ((ArrayList) lVar.f281584o).iterator();
        while (it.hasNext()) {
            xl1.h hVar = (xl1.h) it.next();
            sb6.append(" * ");
            sb6.append(hVar);
            sb6.append('\n');
        }
        sb6.append("}\n");
        List list = lVar.f281586q;
        if (list != null) {
            sb6.append("[uuids] {\n");
            Iterator it5 = ((ArrayList) list).iterator();
            while (it5.hasNext()) {
                jo1.m mVar = (jo1.m) it5.next();
                sb6.append(" * ");
                sb6.append(mVar.f281587d);
                sb6.append(" x ");
                sb6.append(mVar.f281588e);
                sb6.append('\n');
            }
            sb6.append("}\n");
        }
        CleanChattingDetailUI cleanChattingDetailUI = d4Var.f291931d;
        TextView textView = new TextView(cleanChattingDetailUI);
        textView.setText(sb6);
        textView.setGravity(8388627);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(cleanChattingDetailUI.getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = cleanChattingDetailUI.getResources().getDimensionPixelSize(R.dimen.j3);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        tw4.e1.p(cleanChattingDetailUI, null, textView, null);
    }

    public final void C(String str, int[] iArr, int[] iArr2, long[] timeRange, int i16, Boolean bool, int i17, boolean z16, boolean z17, boolean z18, p3 p3Var, CleanService$SelectedItems cleanService$SelectedItems) {
        kotlin.jvm.internal.o.g(timeRange, "timeRange");
        CancellationSignal cancellationSignal = this.f291938n;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        CancellationSignal cancellationSignal2 = new CancellationSignal();
        this.f291938n = cancellationSignal2;
        ((rd5.t0) rd5.t0.f344539d).b(new c4(str, iArr, iArr2, timeRange, i16, bool, i17, z16, z17, z18, cancellationSignal2, p3Var, cleanService$SelectedItems, this), "CleanChattingDetailNewAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f291932e.size() + this.f291933f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        List list = this.f291933f;
        return ph5.c0.e(list, 0, list.size(), new y3(Integer.valueOf(i16))) >= 0 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        String strC;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f291933f;
        int iE = ph5.c0.e(list, 0, list.size(), new z3(Integer.valueOf(i16)));
        CleanChattingDetailUI cleanChattingDetailUI = this.f291931d;
        if (iE >= 0) {
            j3 j3Var = (j3) holder;
            j3Var.f292078d = iE;
            int iIntValue = ((Number) ((oh5.l) this.f291933f.get(iE)).f319908e).intValue();
            String string = cleanChattingDetailUI.getString(R.string.fe4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format("%04d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue >> 8)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            String strR = wk5.i0.r(string, "yyyy", str, false);
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue & 255)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            j3Var.f292079e.setText(wk5.i0.r(strR, "MM", str2, false));
            j3Var.f292080f.setChecked(x(iE));
            return;
        }
        o3 o3Var = (o3) holder;
        int i17 = (-iE) - 1;
        int i18 = i16 - i17;
        o3Var.f292341d = i18;
        o3Var.f292342e = i17 - 1;
        jo1.l lVar = (jo1.l) this.f291932e.get(i18);
        boolean z16 = this.f291935h.get(i18);
        CheckBox checkBox = o3Var.f292348n;
        if (z16) {
            checkBox.setChecked(true);
            View view = o3Var.f292347m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            checkBox.setChecked(false);
            View view2 = o3Var.f292347m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        o3Var.f292344g.setText(ho1.l0.b(lVar.f281570a));
        TextView textView = o3Var.f292346i;
        textView.setText("");
        TextView textView2 = o3Var.f292345h;
        textView2.setText("");
        int i19 = lVar.f281571b;
        if (i19 == 1) {
            A(this, o3Var.f292343f, lVar.f281572c, true, false, 4, null);
            return;
        }
        if (i19 == 3) {
            int i26 = lVar.f281580k;
            if (i26 > 0) {
                textView2.setText(x8.u(i26));
            }
            A(this, o3Var.f292343f, lVar.f281572c, false, lVar.f281577h == 486539313, 2, null);
            return;
        }
        MMImageView mMImageView = o3Var.f292343f;
        if (i19 != 4) {
            if (i19 == 5 || i19 == 6) {
                textView.setText(i19 == 5 ? R.string.b84 : R.string.b83);
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                if (com.tencent.mm.storage.d3.E4(lVar.f281574e)) {
                    String str3 = lVar.f281574e;
                    ((o53.a) u0Var).getClass();
                    strC = nt0.x1.d(str3, str3);
                } else {
                    String str4 = lVar.f281574e;
                    ((o53.a) u0Var).getClass();
                    strC = nt0.x1.c(str4);
                }
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                float textSize = textView2.getTextSize();
                ((w90.e) xVar).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(cleanChattingDetailUI, strC, textSize));
                A(this, o3Var.f292343f, null, false, false, 6, null);
                mMImageView.setImageDrawable(new ColorDrawable(cleanChattingDetailUI.getColor(R.color.g7)));
                return;
            }
            return;
        }
        textView.setText(R.string.b82);
        String str5 = lVar.f281573d;
        if (str5 != null) {
            String strSubstring = lVar.f281578i;
            if (strSubstring == null) {
                z7 z7VarA = z7.a(str5);
                String str6 = z7VarA.f199965f;
                if (str6 != null) {
                    String strK = e8.k(str6, false, false);
                    if (!str6.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                String str7 = z7VarA.f199965f;
                int iLastIndexOf = str7.lastIndexOf("/");
                strSubstring = iLastIndexOf < 0 ? str7 : str7.substring(iLastIndexOf + 1);
            }
            textView2.setText(strSubstring);
            String strO = w6.o(lVar.f281573d);
            kotlin.jvm.internal.o.f(strO, "getFileExt(...)");
            String lowerCase = strO.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            Integer num = (Integer) e4.f291972a.get(lowerCase);
            int iIntValue2 = num != null ? num.intValue() : R.color.ii;
            A(this, o3Var.f292343f, null, false, false, 6, null);
            mMImageView.setImageDrawable(new ColorDrawable(cleanChattingDetailUI.getColor(iIntValue2)));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.alj, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new o3(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.yr, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new j3(this, viewInflate2);
    }

    public final List w() {
        ArrayList arrayList = new ArrayList();
        int size = this.f291932e.size();
        int iNextSetBit = -1;
        while (true) {
            iNextSetBit = this.f291935h.nextSetBit(iNextSetBit + 1);
            if (iNextSetBit < 0 || iNextSetBit >= size) {
                break;
            }
            arrayList.add((jo1.l) this.f291932e.get(iNextSetBit));
        }
        return arrayList;
    }

    public final boolean x(int i16) {
        oh5.l lVarY = y(i16);
        return this.f291935h.nextClearBit(((Number) lVarY.f319907d).intValue()) >= ((Number) lVarY.f319908e).intValue();
    }

    public final oh5.l y(int i16) {
        return new oh5.l(Integer.valueOf(((Number) ((oh5.l) this.f291933f.get(i16)).f319907d).intValue() - i16), Integer.valueOf(i16 < this.f291933f.size() + (-1) ? (((Number) ((oh5.l) this.f291933f.get(i16 + 1)).f319907d).intValue() - i16) - 1 : this.f291932e.size()));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h16, int i16, List payloads) {
        kotlin.jvm.internal.o.g(h16, "h");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(h16, i16);
            return;
        }
        if (h16 instanceof o3) {
            o3 o3Var = (o3) h16;
            boolean z16 = this.f291935h.get(o3Var.f292341d);
            CheckBox checkBox = o3Var.f292348n;
            if (z16) {
                checkBox.setChecked(true);
                View view = o3Var.f292347m;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            checkBox.setChecked(false);
            View view2 = o3Var.f292347m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (h16 instanceof j3) {
            j3 j3Var = (j3) h16;
            j3Var.f292080f.setChecked(x(j3Var.f292078d));
        }
    }
}
