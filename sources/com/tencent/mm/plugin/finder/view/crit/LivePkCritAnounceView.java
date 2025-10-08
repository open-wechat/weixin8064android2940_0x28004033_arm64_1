package com.tencent.mm.plugin.finder.view.crit;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.k4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.g;
import oh5.h;
import ph5.d0;
import ph5.n0;
import pp2.f5;
import vn2.d;
import vn2.e;
import vn2.f;
import vn2.i;
import vn2.j;
import vn2.k;
import vn2.m;
import vn2.n;
import wq4.y55;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\b\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103B#\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\u0006\u00104\u001a\u00020\u0002\u00a2\u0006\u0004\b2\u00105R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\r\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n \t*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0015\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\fR#\u0010\u001a\u001a\n \t*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0011R#\u0010\"\u001a\n \t*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010!R#\u0010%\u001a\n \t*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010!R[\u0010-\u001aB\u0012\f\u0012\n \t*\u0004\u0018\u00010'0'\u0012\f\u0012\n \t*\u0004\u0018\u00010(0( \t* \u0012\f\u0012\n \t*\u0004\u0018\u00010'0'\u0012\f\u0012\n \t*\u0004\u0018\u00010(0(\u0018\u00010)0&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010,\u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView;", "Landroid/widget/FrameLayout;", "", "f", "Loh5/g;", "getGIFT_ICON_SIZE", "()I", "GIFT_ICON_SIZE", "Landroid/view/View;", "kotlin.jvm.PlatformType", "g", "getAnnounceStartView", "()Landroid/view/View;", "announceStartView", "Landroid/widget/LinearLayout;", "h", "getAnnounceStartTxtViewRoot", "()Landroid/widget/LinearLayout;", "announceStartTxtViewRoot", "i", "getAnnounceContentView", "announceContentView", "Landroid/widget/HorizontalScrollView;", "m", "getAnnounceContentScrollView", "()Landroid/widget/HorizontalScrollView;", "announceContentScrollView", "n", "getAnnounceContentTxtViewRoot", "announceContentTxtViewRoot", "Landroid/widget/ImageView;", "o", "getAnnounceStartLeftView", "()Landroid/widget/ImageView;", "announceStartLeftView", "p", "getAnnounceStartRightView", "announceStartRightView", "", "", "Lz52/h;", "", "r", "getGiftCacheMap", "()Ljava/util/Map;", "giftCacheMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LivePkCritAnounceView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f123959d;

    /* renamed from: e, reason: collision with root package name */
    public View f123960e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g GIFT_ICON_SIZE;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g announceStartView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g announceStartTxtViewRoot;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g announceContentView;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g announceContentScrollView;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g announceContentTxtViewRoot;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g announceStartLeftView;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g announceStartRightView;

    /* renamed from: q, reason: collision with root package name */
    public ObjectAnimator f123969q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final g giftCacheMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritAnounceView(Context context) {
        super(context);
        o.g(context, "context");
        this.f123959d = "Finder.LivePkCritAnounceView";
        this.GIFT_ICON_SIZE = h.a(d.f385022d);
        this.announceStartView = h.a(new k(this));
        this.announceStartTxtViewRoot = h.a(new j(this));
        this.announceContentView = h.a(new vn2.g(this));
        this.announceContentScrollView = h.a(new e(this));
        this.announceContentTxtViewRoot = h.a(new f(this));
        this.announceStartLeftView = h.a(new vn2.h(this));
        this.announceStartRightView = h.a(new i(this));
        this.giftCacheMap = h.a(n.f385062d);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HorizontalScrollView getAnnounceContentScrollView() {
        return (HorizontalScrollView) this.announceContentScrollView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getAnnounceContentTxtViewRoot() {
        return (LinearLayout) this.announceContentTxtViewRoot.getValue();
    }

    private final View getAnnounceContentView() {
        return (View) this.announceContentView.getValue();
    }

    private final ImageView getAnnounceStartLeftView() {
        return (ImageView) this.announceStartLeftView.getValue();
    }

    private final ImageView getAnnounceStartRightView() {
        return (ImageView) this.announceStartRightView.getValue();
    }

    private final LinearLayout getAnnounceStartTxtViewRoot() {
        return (LinearLayout) this.announceStartTxtViewRoot.getValue();
    }

    private final View getAnnounceStartView() {
        return (View) this.announceStartView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getGIFT_ICON_SIZE() {
        return ((Number) this.GIFT_ICON_SIZE.getValue()).intValue();
    }

    private final Map<String, z52.h> getGiftCacheMap() {
        return (Map) this.giftCacheMap.getValue();
    }

    public final void d() {
        View announceContentView = getAnnounceContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(announceContentView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "announceStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        announceContentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(announceContentView, "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "announceStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View announceStartView = getAnnounceStartView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(announceStartView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "announceStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        announceStartView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(announceStartView, "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "announceStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getAnnounceStartTxtViewRoot().removeAllViews();
        getAnnounceStartLeftView().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.finder_pk_crit_annouce_left, 0.0f));
        getAnnounceStartRightView().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.finder_pk_crit_annouce_right, 0.0f));
        LinearLayout announceStartTxtViewRoot = getAnnounceStartTxtViewRoot();
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(Color.parseColor("#FFCF33"));
        k4.f304092a.a3(textView);
        textView.setText("PK");
        announceStartTxtViewRoot.addView(textView);
        LinearLayout announceStartTxtViewRoot2 = getAnnounceStartTxtViewRoot();
        TextView textViewH = h();
        textViewH.setText(" " + textViewH.getContext().getString(R.string.e4g));
        announceStartTxtViewRoot2.addView(textViewH);
    }

    public final String e(float f16) {
        int i16 = (int) f16;
        return (((float) i16) > f16 ? 1 : (((float) i16) == f16 ? 0 : -1)) == 0 ? String.valueOf(i16) : String.valueOf(f16);
    }

    public final void f(TextView textView, String str, SpannableString spannableString, int i16, int i17) {
        z52.h hVar = getGiftCacheMap().get(str);
        String str2 = hVar != null ? hVar.field_thumbnailFileUrl : null;
        if (str2 == null) {
            str2 = "";
        }
        if (!(str2.length() == 0) && i16 >= 0 && i17 <= spannableString.length()) {
            gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str2, f40.f119622f));
            m mVar = new m(this, textView, spannableString, i16, i17);
            cVarA.getClass();
            cVarA.f247285d = mVar;
            cVarA.f();
        }
    }

    public final void g(SpannableString spannableString, int i16, int i17) {
        if (i16 < 0 || i17 > spannableString.length()) {
            return;
        }
        spannableString.setSpan(new wn2.a(null, 1, null), i16, i17, 33);
    }

    public final TextView h() {
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
        return textView;
    }

    public final void i() {
        View viewInflate = View.inflate(getContext(), R.layout.f45035ax1, this);
        o.f(viewInflate, "inflate(...)");
        this.f123960e = viewInflate;
        d();
    }

    public final void j(LinkedList questProgressList, float f16) {
        boolean z16;
        o.g(questProgressList, "questProgressList");
        View announceContentView = getAnnounceContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(announceContentView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "showAnnounceContent", "(Ljava/util/LinkedList;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        announceContentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(announceContentView, "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "showAnnounceContent", "(Ljava/util/LinkedList;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View announceStartView = getAnnounceStartView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(announceStartView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "showAnnounceContent", "(Ljava/util/LinkedList;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        announceStartView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(announceStartView, "com/tencent/mm/plugin/finder/view/crit/LivePkCritAnounceView", "showAnnounceContent", "(Ljava/util/LinkedList;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getAnnounceContentTxtViewRoot().removeAllViews();
        y55 y55Var = (y55) n0.X(questProgressList);
        Object obj = null;
        Integer numValueOf = y55Var != null ? Integer.valueOf(y55Var.getInteger(0)) : null;
        if (numValueOf != null) {
            Iterator it = questProgressList.iterator();
            while (it.hasNext()) {
                y55 y55Var2 = (y55) it.next();
                if (numValueOf.intValue() != y55Var2.getInteger(0)) {
                    z16 = false;
                    break;
                }
                numValueOf = Integer.valueOf(y55Var2.getInteger(0));
            }
            z16 = true;
        } else {
            z16 = true;
        }
        String str = this.f123959d;
        if (!z16) {
            m2.j(str, "[setAnnounceContentTxt] questProgressList is not all same type!", null);
            StringBuilder sb6 = new StringBuilder("[setAnnounceContentTxt] type:");
            ArrayList arrayList3 = new ArrayList(d0.q(questProgressList, 10));
            Iterator it5 = questProgressList.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((y55) it5.next()).getInteger(0)));
            }
            sb6.append(arrayList3);
            m2.j(str, sb6.toString(), null);
        } else if (questProgressList.isEmpty()) {
            m2.j(str, "[setAnnounceContentTxt] questProgressList is empty", null);
        } else {
            int integer = ((y55) questProgressList.getFirst()).getInteger(0);
            if (integer == 1) {
                Iterator it6 = questProgressList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    Object next = it6.next();
                    String string = ((y55) next).getString(3);
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() == 0) {
                        obj = next;
                        break;
                    }
                }
                y55 y55Var3 = (y55) obj;
                if (y55Var3 != null) {
                    LinearLayout announceContentTxtViewRoot = getAnnounceContentTxtViewRoot();
                    TextView textViewH = h();
                    String strValueOf = String.valueOf(y55Var3.getLong(1));
                    String strE = e(f16);
                    SpannableString spannableString = new SpannableString(textViewH.getContext().getString(R.string.f47638e45, strValueOf, strE));
                    int I = wk5.n0.I(spannableString, strValueOf, 0, false, 6, null);
                    g(spannableString, I, strValueOf.length() + I);
                    int I2 = wk5.n0.I(spannableString, strE, o.b(strValueOf, strE) ? strValueOf.length() + I : 0, false, 4, null);
                    g(spannableString, I2, strE.length() + I2);
                    textViewH.setText(spannableString);
                    announceContentTxtViewRoot.addView(textViewH);
                } else {
                    LinearLayout announceContentTxtViewRoot2 = getAnnounceContentTxtViewRoot();
                    TextView textViewH2 = h();
                    if (questProgressList.size() > 1) {
                        y55 y55Var4 = (y55) questProgressList.getFirst();
                        String strValueOf2 = String.valueOf(y55Var4.getLong(1));
                        Object obj2 = questProgressList.get(1);
                        o.f(obj2, "get(...)");
                        y55 y55Var5 = (y55) obj2;
                        String strValueOf3 = String.valueOf(y55Var5.getLong(1));
                        String strE2 = e(f16);
                        SpannableString spannableString2 = new SpannableString(textViewH2.getContext().getString(R.string.e4n, "\u2005", strValueOf2, "\u2006", strValueOf3, strE2));
                        int I3 = wk5.n0.I(spannableString2, strValueOf2, 0, false, 6, null);
                        g(spannableString2, I3, strValueOf2.length() + I3);
                        int I4 = wk5.n0.I(spannableString2, strValueOf3, o.b(strValueOf2, strValueOf3) ? I3 + strValueOf2.length() : 0, false, 4, null);
                        g(spannableString2, I4, strValueOf2.length() + I4);
                        int I5 = wk5.n0.I(spannableString2, strE2, o.b(strValueOf3, strE2) ? I4 + strValueOf3.length() : 0, false, 4, null);
                        g(spannableString2, I5, strE2.length() + I5);
                        int I6 = wk5.n0.I(spannableString2, "\u2005", 0, false, 6, null);
                        String string2 = y55Var4.getString(3);
                        f(textViewH2, string2 == null ? "" : string2, spannableString2, I6, I6 + 1);
                        int I7 = wk5.n0.I(spannableString2, "\u2006", 0, false, 6, null);
                        String string3 = y55Var5.getString(3);
                        f(textViewH2, string3 == null ? "" : string3, spannableString2, I7, I7 + 1);
                        textViewH2.setText(spannableString2);
                    } else {
                        y55 y55Var6 = (y55) questProgressList.getFirst();
                        String strValueOf4 = String.valueOf(y55Var6.getLong(1));
                        String strE3 = e(f16);
                        SpannableString spannableString3 = new SpannableString(textViewH2.getContext().getString(R.string.e4d, "\u2005", strValueOf4, strE3));
                        int I8 = wk5.n0.I(spannableString3, strValueOf4, 0, false, 6, null);
                        g(spannableString3, I8, strValueOf4.length() + I8);
                        int I9 = wk5.n0.I(spannableString3, strE3, o.b(strValueOf4, strE3) ? strValueOf4.length() + I8 : 0, false, 4, null);
                        g(spannableString3, I9, strE3.length() + I9);
                        int I10 = wk5.n0.I(spannableString3, "\u2005", 0, false, 6, null);
                        String string4 = y55Var6.getString(3);
                        f(textViewH2, string4 == null ? "" : string4, spannableString3, I10, I10 + 1);
                        textViewH2.setText(spannableString3);
                    }
                    announceContentTxtViewRoot2.addView(textViewH2);
                }
            } else if (integer == 2) {
                y55 y55Var7 = (y55) n0.X(questProgressList);
                if (y55Var7 != null) {
                    LinearLayout announceContentTxtViewRoot3 = getAnnounceContentTxtViewRoot();
                    TextView textViewH3 = h();
                    String strValueOf5 = String.valueOf(y55Var7.getLong(1));
                    String strE4 = e(f16);
                    SpannableString spannableString4 = new SpannableString(textViewH3.getContext().getString(R.string.e4e, strValueOf5, strE4));
                    int I11 = wk5.n0.I(spannableString4, strValueOf5, 0, false, 6, null);
                    g(spannableString4, I11, strValueOf5.length() + I11);
                    int I12 = wk5.n0.I(spannableString4, strE4, o.b(strValueOf5, strE4) ? strValueOf5.length() + I11 : 0, false, 4, null);
                    g(spannableString4, I12, strE4.length() + I12);
                    textViewH3.setText(spannableString4);
                    announceContentTxtViewRoot3.addView(textViewH3);
                }
            } else if (integer != 3) {
                m2.j(str, "[setAnnounceContentTxt] unkown type: " + integer, null);
            } else {
                LinearLayout announceContentTxtViewRoot4 = getAnnounceContentTxtViewRoot();
                TextView textViewH4 = h();
                if (questProgressList.size() > 1) {
                    y55 y55Var8 = (y55) questProgressList.getFirst();
                    String str2 = "x" + y55Var8.getLong(1);
                    Object obj3 = questProgressList.get(1);
                    o.f(obj3, "get(...)");
                    y55 y55Var9 = (y55) obj3;
                    String str3 = "x" + y55Var9.getLong(1);
                    String strE5 = e(f16);
                    SpannableString spannableString5 = new SpannableString(textViewH4.getContext().getString(R.string.e48, "\u2005", str2, "\u2006", str3, strE5));
                    int I13 = wk5.n0.I(spannableString5, str2, 0, false, 6, null);
                    g(spannableString5, I13, str2.length() + I13);
                    int I14 = wk5.n0.I(spannableString5, str3, o.b(str2, str3) ? I13 + str2.length() : 0, false, 4, null);
                    g(spannableString5, I14, str2.length() + I14);
                    int I15 = wk5.n0.I(spannableString5, strE5, o.b(str3, strE5) ? str3.length() + I14 : 0, false, 4, null);
                    g(spannableString5, I15, strE5.length() + I15);
                    int I16 = wk5.n0.I(spannableString5, "\u2005", 0, false, 6, null);
                    String string5 = y55Var8.getString(3);
                    f(textViewH4, string5 == null ? "" : string5, spannableString5, I16, I16 + 1);
                    int I17 = wk5.n0.I(spannableString5, "\u2006", 0, false, 6, null);
                    String string6 = y55Var9.getString(3);
                    f(textViewH4, string6 == null ? "" : string6, spannableString5, I17, I17 + 1);
                    textViewH4.setText(spannableString5);
                } else {
                    y55 y55Var10 = (y55) questProgressList.getFirst();
                    String str4 = "x" + y55Var10.getLong(1);
                    String strE6 = e(f16);
                    SpannableString spannableString6 = new SpannableString(textViewH4.getContext().getString(R.string.e47, "\u2005", str4, strE6));
                    int I18 = wk5.n0.I(spannableString6, str4, 0, false, 6, null);
                    g(spannableString6, I18, str4.length() + I18);
                    int I19 = wk5.n0.I(spannableString6, strE6, o.b(str4, strE6) ? str4.length() + I18 : 0, false, 4, null);
                    g(spannableString6, I19, strE6.length() + I19);
                    int I20 = wk5.n0.I(spannableString6, "\u2005", 0, false, 6, null);
                    String string7 = y55Var10.getString(3);
                    f(textViewH4, string7 == null ? "" : string7, spannableString6, I20, I20 + 1);
                    textViewH4.setText(spannableString6);
                }
                announceContentTxtViewRoot4.addView(textViewH4);
            }
        }
        getAnnounceContentTxtViewRoot().post(new vn2.o(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.f123969q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritAnounceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f123959d = "Finder.LivePkCritAnounceView";
        this.GIFT_ICON_SIZE = h.a(d.f385022d);
        this.announceStartView = h.a(new k(this));
        this.announceStartTxtViewRoot = h.a(new j(this));
        this.announceContentView = h.a(new vn2.g(this));
        this.announceContentScrollView = h.a(new e(this));
        this.announceContentTxtViewRoot = h.a(new f(this));
        this.announceStartLeftView = h.a(new vn2.h(this));
        this.announceStartRightView = h.a(new i(this));
        this.giftCacheMap = h.a(n.f385062d);
        i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritAnounceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f123959d = "Finder.LivePkCritAnounceView";
        this.GIFT_ICON_SIZE = h.a(d.f385022d);
        this.announceStartView = h.a(new k(this));
        this.announceStartTxtViewRoot = h.a(new j(this));
        this.announceContentView = h.a(new vn2.g(this));
        this.announceContentScrollView = h.a(new e(this));
        this.announceContentTxtViewRoot = h.a(new f(this));
        this.announceStartLeftView = h.a(new vn2.h(this));
        this.announceStartRightView = h.a(new i(this));
        this.giftCacheMap = h.a(n.f385062d);
        i();
    }
}
