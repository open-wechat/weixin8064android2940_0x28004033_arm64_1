package com.tencent.mm.plugin.finder.view.crit;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import di5.l;
import gj0.b;
import gj0.c;
import gl.d4;
import ij0.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import md2.k4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.n0;
import pp2.f5;
import vn2.a0;
import vn2.b0;
import vn2.c0;
import vn2.d0;
import vn2.e0;
import vn2.f0;
import vn2.h0;
import vn2.i0;
import vn2.k0;
import vn2.l0;
import vn2.m0;
import vn2.p0;
import vn2.q0;
import vn2.r0;
import vn2.y;
import vn2.z;
import wn2.a;
import wq4.y55;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010F\u001a\u0004\u0018\u00010E\u00a2\u0006\u0004\bG\u0010HB#\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\b\u0010F\u001a\u0004\u0018\u00010E\u0012\u0006\u0010I\u001a\u00020\n\u00a2\u0006\u0004\bG\u0010JJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002R\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0015\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u001a\u001a\n \u0011*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001f\u001a\n \u0011*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u001eR#\u0010\"\u001a\n \u0011*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u001eR#\u0010%\u001a\n \u0011*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b$\u0010\u001eR#\u0010*\u001a\n \u0011*\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b(\u0010)R#\u0010/\u001a\n \u0011*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b-\u0010.R\u001b\u00102\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u000eR$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R[\u0010B\u001aB\u0012\f\u0012\n \u0011*\u0004\u0018\u00010<0<\u0012\f\u0012\n \u0011*\u0004\u0018\u00010=0= \u0011* \u0012\f\u0012\n \u0011*\u0004\u0018\u00010<0<\u0012\f\u0012\n \u0011*\u0004\u0018\u00010=0=\u0018\u00010>0;8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b@\u0010A\u00a8\u0006K"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView;", "Landroid/widget/FrameLayout;", "Ljava/util/LinkedList;", "Lwq4/y55;", "questProgressList", "Loh5/f0;", "setAnnounceContentTxt", "setGiftNumTaskContent", "setPkValueTaskContent", "setGiftPeopleCntTaskContent", "", "f", "Loh5/g;", "getGIFT_ICON_SIZE", "()I", "GIFT_ICON_SIZE", "Landroid/widget/SeekBar;", "kotlin.jvm.PlatformType", "g", "getProgressBar", "()Landroid/widget/SeekBar;", "progressBar", "Landroid/widget/ScrollView;", "h", "getContentScrollView", "()Landroid/widget/ScrollView;", "contentScrollView", "Landroid/widget/LinearLayout;", "i", "getContentLayout", "()Landroid/widget/LinearLayout;", "contentLayout", "m", "getContentLayoutOne", "contentLayoutOne", "n", "getContentLayoutTwo", "contentLayoutTwo", "Landroid/widget/TextView;", "o", "getTimeTxtView", "()Landroid/widget/TextView;", "timeTxtView", "Landroid/view/View;", "p", "getArrow", "()Landroid/view/View;", "arrow", "q", "getHEIGHT_4A", "HEIGHT_4A", "Lkotlinx/coroutines/x0;", "u", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "setScope", "(Lkotlinx/coroutines/x0;)V", "scope", "", "", "Lz52/h;", "", "w", "getGiftCacheMap", "()Ljava/util/Map;", "giftCacheMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LivePkCritDoingView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f123981d;

    /* renamed from: e, reason: collision with root package name */
    public View f123982e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g GIFT_ICON_SIZE;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g progressBar;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g contentScrollView;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g contentLayout;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g contentLayoutOne;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g contentLayoutTwo;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g timeTxtView;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g arrow;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g HEIGHT_4A;

    /* renamed from: r, reason: collision with root package name */
    public ObjectAnimator f123992r;

    /* renamed from: s, reason: collision with root package name */
    public final List f123993s;

    /* renamed from: t, reason: collision with root package name */
    public q2 f123994t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public x0 scope;

    /* renamed from: v, reason: collision with root package name */
    public l f123996v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final g giftCacheMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritDoingView(Context context) {
        super(context);
        o.g(context, "context");
        this.f123981d = "Finder.LivePkCritDoingView";
        this.GIFT_ICON_SIZE = h.a(y.f385087d);
        this.progressBar = h.a(new i0(this));
        this.contentScrollView = h.a(new e0(this));
        this.contentLayout = h.a(new b0(this));
        this.contentLayoutOne = h.a(new c0(this));
        this.contentLayoutTwo = h.a(new d0(this));
        this.timeTxtView = h.a(new r0(this));
        this.arrow = h.a(new a0(this));
        this.HEIGHT_4A = h.a(new z(this));
        this.f123993s = Collections.synchronizedList(new LinkedList());
        this.giftCacheMap = h.a(f0.f385027d);
        j();
    }

    public static final void a(LivePkCritDoingView livePkCritDoingView, ProgressBar progressBar, int i16, int i17) {
        int progress = livePkCritDoingView.getProgressBar().getProgress();
        livePkCritDoingView.getProgressBar().setMax(i17);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(livePkCritDoingView.getProgressBar(), "progress", progress, i16);
        objectAnimatorOfInt.setDuration(100L);
        objectAnimatorOfInt.start();
    }

    public static final y55 b(LivePkCritDoingView livePkCritDoingView, String str) {
        Object next;
        List questProgressListOnScroll = livePkCritDoingView.f123993s;
        o.f(questProgressListOnScroll, "questProgressListOnScroll");
        Iterator it = questProgressListOnScroll.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((y55) next).getString(3), str)) {
                break;
            }
        }
        return (y55) next;
    }

    public static final void g(LivePkCritDoingView livePkCritDoingView) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(livePkCritDoingView.getContentScrollView(), "scrollY", 0, livePkCritDoingView.getHEIGHT_4A());
        livePkCritDoingView.f123992r = objectAnimatorOfInt;
        if (objectAnimatorOfInt != null) {
            objectAnimatorOfInt.setDuration(300L);
        }
        ObjectAnimator objectAnimator = livePkCritDoingView.f123992r;
        if (objectAnimator != null) {
            objectAnimator.addListener(new q0(livePkCritDoingView));
        }
        ObjectAnimator objectAnimator2 = livePkCritDoingView.f123992r;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    private final View getArrow() {
        return (View) this.arrow.getValue();
    }

    private final LinearLayout getContentLayout() {
        return (LinearLayout) this.contentLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getContentLayoutOne() {
        return (LinearLayout) this.contentLayoutOne.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getContentLayoutTwo() {
        return (LinearLayout) this.contentLayoutTwo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScrollView getContentScrollView() {
        return (ScrollView) this.contentScrollView.getValue();
    }

    private final Map<String, z52.h> getGiftCacheMap() {
        return (Map) this.giftCacheMap.getValue();
    }

    private final int getHEIGHT_4A() {
        return ((Number) this.HEIGHT_4A.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SeekBar getProgressBar() {
        return (SeekBar) this.progressBar.getValue();
    }

    private final TextView getTimeTxtView() {
        return (TextView) this.timeTxtView.getValue();
    }

    private final void setAnnounceContentTxt(LinkedList<y55> linkedList) {
        boolean z16;
        y55 y55Var = (y55) n0.X(linkedList);
        Integer numValueOf = y55Var != null ? Integer.valueOf(y55Var.getInteger(0)) : null;
        if (numValueOf != null) {
            for (y55 y55Var2 : linkedList) {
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
        String str = this.f123981d;
        if (!z16) {
            m2.j(str, "[setAnnounceContentTxt] questProgressList is not all same type!", null);
            StringBuilder sb6 = new StringBuilder("[setAnnounceContentTxt] type:");
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator<T> it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((y55) it.next()).getInteger(0)));
            }
            sb6.append(arrayList);
            m2.j(str, sb6.toString(), null);
            return;
        }
        if (linkedList.isEmpty()) {
            m2.j(str, "[setAnnounceContentTxt] questProgressList is empty", null);
            return;
        }
        int integer = linkedList.getFirst().getInteger(0);
        if (integer == 1) {
            setGiftPeopleCntTaskContent(linkedList);
            return;
        }
        if (integer == 2) {
            setPkValueTaskContent(linkedList);
        } else {
            if (integer == 3) {
                setGiftNumTaskContent(linkedList);
                return;
            }
            m2.j(str, "[setAnnounceContentTxt] unkown type: " + integer, null);
        }
    }

    private final void setGiftNumTaskContent(LinkedList<y55> linkedList) {
        View viewFindViewById;
        k();
        getContentLayoutOne().removeAllViews();
        int i16 = 0;
        int i17 = 0;
        for (y55 y55Var : linkedList) {
            LinearLayout contentLayoutOne = getContentLayoutOne();
            String string = y55Var.getString(3);
            if (string == null) {
                string = "";
            }
            z52.h hVar = getGiftCacheMap().get(string);
            String str = hVar != null ? hVar.field_thumbnailFileUrl : null;
            ImageView imageView = new ImageView(getContext());
            int dimension = (int) getContext().getResources().getDimension(R.dimen.f36518cz);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(dimension, dimension));
            ((b) new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f))).c(imageView);
            contentLayoutOne.addView(imageView);
            LinearLayout contentLayoutOne2 = getContentLayoutOne();
            TextView textView = new TextView(getContext());
            textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(Color.parseColor("#FFCF33"));
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), (int) textView.getContext().getResources().getDimension(R.dimen.f36462bl), textView.getPaddingBottom());
            k4.f304092a.a3(textView);
            textView.setText(" " + y55Var.getLong(2) + '/' + y55Var.getLong(1) + ' ');
            contentLayoutOne2.addView(textView);
            i17 += (int) y55Var.getLong(2);
            i16 += (int) y55Var.getLong(1);
        }
        getProgressBar().setMax(i16);
        getProgressBar().setProgress(i17);
        if (k4.f304092a.A1() || (viewFindViewById = findViewById(R.id.byc)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new k0(linkedList, this));
    }

    private final void setGiftPeopleCntTaskContent(LinkedList<y55> linkedList) {
        q2 q2VarD;
        boolean z16;
        Object next;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        Iterator<T> it = linkedList.iterator();
        while (true) {
            q2VarD = null;
            z16 = false;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String string = ((y55) next).getString(3);
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                break;
            }
        }
        y55 y55Var = (y55) next;
        if (y55Var != null) {
            k();
            getContentLayoutOne().removeAllViews();
            LinearLayout contentLayoutOne = getContentLayoutOne();
            TextView textViewH = h();
            long j16 = y55Var.getLong(1) - y55Var.getLong(2);
            if (j16 < 0) {
                j16 = 0;
            }
            String strValueOf = String.valueOf(j16);
            SpannableString spannableString = new SpannableString(textViewH.getContext().getString(R.string.e4c, strValueOf));
            int I = wk5.n0.I(spannableString, strValueOf, 0, false, 6, null);
            int length = strValueOf.toString().length() + I;
            if (I >= 0 && length <= spannableString.length()) {
                spannableString.setSpan(new a(null, 1, null), I, length, 33);
            }
            textViewH.setText(spannableString);
            contentLayoutOne.addView(textViewH);
            getProgressBar().setMax((int) y55Var.getLong(1));
            getProgressBar().setProgress((int) y55Var.getLong(2));
            if (k4.f304092a.A1() || (viewFindViewById3 = findViewById(R.id.byc)) == null) {
                return;
            }
            viewFindViewById3.setOnClickListener(new l0(this));
            return;
        }
        if (linkedList.size() == 1) {
            y55 y55Var2 = (y55) n0.V(linkedList);
            k();
            getContentLayoutOne().removeAllViews();
            LinearLayout contentLayoutOne2 = getContentLayoutOne();
            TextView textViewH2 = h();
            i(textViewH2, y55Var2);
            contentLayoutOne2.addView(textViewH2);
            getProgressBar().setMax((int) y55Var2.getLong(1));
            getProgressBar().setProgress((int) y55Var2.getLong(2));
            if (k4.f304092a.A1() || (viewFindViewById2 = findViewById(R.id.byc)) == null) {
                return;
            }
            viewFindViewById2.setOnClickListener(new m0(this, linkedList));
            return;
        }
        q2 q2Var = this.f123994t;
        boolean z17 = q2Var != null && ((kotlinx.coroutines.a) q2Var).a();
        List list = this.f123993s;
        if (z17) {
            list.clear();
            list.addAll(n0.I0(linkedList, 2));
            return;
        }
        k();
        getContentLayoutOne().removeAllViews();
        getContentLayoutTwo().removeAllViews();
        LinearLayout contentLayoutOne3 = getContentLayoutOne();
        TextView textViewH3 = h();
        y55 y55Var3 = linkedList.get(0);
        o.f(y55Var3, "get(...)");
        i(textViewH3, y55Var3);
        contentLayoutOne3.addView(textViewH3);
        getProgressBar().setMax((int) linkedList.get(0).getLong(1));
        getProgressBar().setProgress((int) linkedList.get(0).getLong(2));
        LinearLayout contentLayoutTwo = getContentLayoutTwo();
        TextView textViewH4 = h();
        y55 y55Var4 = linkedList.get(1);
        o.f(y55Var4, "get(...)");
        i(textViewH4, y55Var4);
        contentLayoutTwo.addView(textViewH4);
        list.clear();
        list.addAll(n0.I0(linkedList, 2));
        q2 q2Var2 = this.f123994t;
        if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
            z16 = true;
        }
        if (z16) {
            m2.j(this.f123981d, "[startScrolling] already started", null);
        } else {
            k();
            x0 x0Var = this.scope;
            if (x0Var != null) {
                o0 o0Var = p1.f293214a;
                q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new p0(this, null), 2, null);
            }
            this.f123994t = q2VarD;
        }
        if (k4.f304092a.A1() || (viewFindViewById = findViewById(R.id.byc)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new vn2.n0(this));
    }

    private final void setPkValueTaskContent(LinkedList<y55> linkedList) {
        View viewFindViewById;
        k();
        getContentLayoutOne().removeAllViews();
        y55 y55Var = (y55) n0.X(linkedList);
        if (y55Var != null) {
            LinearLayout contentLayoutOne = getContentLayoutOne();
            TextView textViewH = h();
            textViewH.setText(textViewH.getContext().getString(R.string.e4b));
            long j16 = y55Var.getLong(1) - y55Var.getLong(2);
            if (j16 < 0) {
                j16 = 0;
            }
            String strValueOf = String.valueOf(j16);
            SpannableString spannableString = new SpannableString(textViewH.getContext().getString(R.string.e4b, strValueOf));
            int I = wk5.n0.I(spannableString, strValueOf, 0, false, 6, null);
            int length = strValueOf.toString().length() + I;
            if (I >= 0 && length <= spannableString.length()) {
                spannableString.setSpan(new a(null, 1, null), I, length, 33);
            }
            textViewH.setText(spannableString);
            contentLayoutOne.addView(textViewH);
            getProgressBar().setMax((int) y55Var.getLong(1));
            getProgressBar().setProgress((int) y55Var.getLong(2));
            if (k4.f304092a.A1() || (viewFindViewById = findViewById(R.id.byc)) == null) {
                return;
            }
            viewFindViewById.setOnClickListener(new vn2.o0(this));
        }
    }

    public final int getGIFT_ICON_SIZE() {
        return ((Number) this.GIFT_ICON_SIZE.getValue()).intValue();
    }

    public final x0 getScope() {
        return this.scope;
    }

    public final TextView h() {
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), (int) textView.getContext().getResources().getDimension(R.dimen.f36462bl), textView.getPaddingBottom());
        return textView;
    }

    public final void i(TextView textView, y55 y55Var) {
        long j16 = y55Var.getLong(1) - y55Var.getLong(2);
        if (j16 < 0) {
            j16 = 0;
        }
        String strValueOf = String.valueOf(j16);
        SpannableString spannableString = new SpannableString(getContext().getString(R.string.e4_, "\u2005", strValueOf));
        int I = wk5.n0.I(spannableString, strValueOf, 0, false, 6, null);
        int length = strValueOf.toString().length() + I;
        if (I >= 0 && length <= spannableString.length()) {
            spannableString.setSpan(new a(null, 1, null), I, length, 33);
        }
        int I2 = wk5.n0.I(spannableString, "\u2005", 0, false, 6, null);
        int i16 = I2 + 1;
        if (I2 > 0 && i16 <= spannableString.length()) {
            Map<String, z52.h> giftCacheMap = getGiftCacheMap();
            String string = y55Var.getString(3);
            if (string == null) {
                string = "";
            }
            z52.h hVar = giftCacheMap.get(string);
            String str = hVar != null ? hVar.field_thumbnailFileUrl : null;
            if (str == null) {
                str = "";
            }
            c cVarA = new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f));
            h0 h0Var = new h0(this, spannableString, I2, i16, textView);
            cVarA.getClass();
            cVarA.f247285d = h0Var;
            cVarA.f();
        }
        Object string2 = y55Var.getString(3);
        textView.setTag(string2 != null ? string2 : "");
        textView.setText(spannableString);
    }

    public final void j() {
        View viewInflate = View.inflate(getContext(), R.layout.f45036ax2, this);
        o.f(viewInflate, "inflate(...)");
        this.f123982e = viewInflate;
    }

    public final void k() {
        ObjectAnimator objectAnimator = this.f123992r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        q2 q2Var = this.f123994t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        getContentScrollView().setScrollY(0);
    }

    public final void l(LinkedList questProgressList, l onClickListener) {
        o.g(questProgressList, "questProgressList");
        o.g(onClickListener, "onClickListener");
        this.f123996v = onClickListener;
        setAnnounceContentTxt(questProgressList);
    }

    public final void m(int i16) {
        getTimeTxtView().setText(getContext().getString(R.string.e4m, Integer.valueOf(i16)));
        View arrow = getArrow();
        int i17 = k4.f304092a.A1() ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(arrow, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView", d4.COL_UPDATETIME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        arrow.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(arrow, "com/tencent/mm/plugin/finder/view/crit/LivePkCritDoingView", d4.COL_UPDATETIME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    public final void setScope(x0 x0Var) {
        this.scope = x0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritDoingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f123981d = "Finder.LivePkCritDoingView";
        this.GIFT_ICON_SIZE = h.a(y.f385087d);
        this.progressBar = h.a(new i0(this));
        this.contentScrollView = h.a(new e0(this));
        this.contentLayout = h.a(new b0(this));
        this.contentLayoutOne = h.a(new c0(this));
        this.contentLayoutTwo = h.a(new d0(this));
        this.timeTxtView = h.a(new r0(this));
        this.arrow = h.a(new a0(this));
        this.HEIGHT_4A = h.a(new z(this));
        this.f123993s = Collections.synchronizedList(new LinkedList());
        this.giftCacheMap = h.a(f0.f385027d);
        j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePkCritDoingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f123981d = "Finder.LivePkCritDoingView";
        this.GIFT_ICON_SIZE = h.a(y.f385087d);
        this.progressBar = h.a(new i0(this));
        this.contentScrollView = h.a(new e0(this));
        this.contentLayout = h.a(new b0(this));
        this.contentLayoutOne = h.a(new c0(this));
        this.contentLayoutTwo = h.a(new d0(this));
        this.timeTxtView = h.a(new r0(this));
        this.arrow = h.a(new a0(this));
        this.HEIGHT_4A = h.a(new z(this));
        this.f123993s = Collections.synchronizedList(new LinkedList());
        this.giftCacheMap = h.a(f0.f385027d);
        j();
    }
}
