package sk2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import m00.k0;
import ph5.n0;
import sf2.j5;

/* loaded from: classes2.dex */
public class f0 extends j {

    /* renamed from: r, reason: collision with root package name */
    public final String f356963r;

    /* renamed from: s, reason: collision with root package name */
    public String f356964s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f356965t;

    /* renamed from: u, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f356966u;

    /* renamed from: v, reason: collision with root package name */
    public int f356967v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f356968w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f356969x;

    /* renamed from: y, reason: collision with root package name */
    public float f356970y;

    /* renamed from: z, reason: collision with root package name */
    public final int f356971z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f356963r = "FinderShareGuidePopupTipUIC";
        this.f356964s = "";
        this.f356968w = new LinkedList();
        this.f356969x = true;
        this.f356970y = -1.0f;
        this.f356971z = ViewConfiguration.getTouchSlop();
    }

    @Override // sk2.j
    public int E3() {
        return R.id.jrp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sk2.j
    public void G3(RecyclerView recyclerView) {
        View viewFindViewById;
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc;
        WeImageView weImageView;
        RecyclerView recyclerView2;
        h3 h3VarO0;
        View view;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.G3(recyclerView);
        if ((((Number) ((o32.g) ((oh5.n) a20.C2).getValue()).p()).intValue() == 1) != false && (recyclerView2 = this.f356981g) != null && (h3VarO0 = recyclerView2.o0(0)) != null && (view = h3VarO0.itemView) != null) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.g1y);
            LinkedList linkedList = this.f356968w;
            if (viewGroup != null) {
                linkedList.add(viewGroup);
            }
            ViewGroup viewGroup2 = this.f356983i;
            if (viewGroup2 != null) {
                View viewFindViewById2 = viewGroup2.findViewById(R.id.gbz);
                int childCount = viewGroup2.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = viewGroup2.getChildAt(i16);
                    if (childAt.getVisibility() == 0 && !kotlin.jvm.internal.o.b(childAt, viewFindViewById2) && !kotlin.jvm.internal.o.b(childAt, this.f356979e)) {
                        linkedList.add(childAt);
                    }
                }
            }
        }
        View view2 = this.f356979e;
        description = null;
        description = null;
        description = null;
        String description = null;
        WeImageView weImageView2 = view2 != null ? (WeImageView) view2.findViewById(R.id.f41465g32) : null;
        View view3 = this.f356979e;
        TextView textView = view3 != null ? (TextView) view3.findViewById(R.id.f41466g33) : null;
        if (x8.K0(this.f356964s)) {
            this.f356964s = getString(R.string.cw5);
        }
        if (textView != null) {
            textView.setText(this.f356964s);
        }
        View view4 = this.f356979e;
        TextView textView2 = view4 != null ? (TextView) view4.findViewById(R.id.f41464g31) : null;
        if ((((Number) ((o32.g) ((oh5.n) a20.C2).getValue()).p()).intValue() == 1) == true) {
            View view5 = this.f356979e;
            if (view5 != null && (weImageView = (WeImageView) view5.findViewById(R.id.f41465g32)) != null) {
                weImageView.setImageResource(R.raw.finder_outlined_arrow);
            }
            oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
            List list = this.f356986o;
            j5 j5Var = list != null ? (j5) n0.Y(list, 1) : null;
            BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (objectDesc = feedObject2.getObjectDesc()) != null) {
                description = objectDesc.getDescription();
            }
            if ((description == null || description.length() == 0) != true) {
                String str = "\"" + description + '\"';
                if (textView2 != null) {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    getContext().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                    int iB = displayMetrics.widthPixels - is4.a.b(getContext(), 94);
                    TextPaint paint = textView2.getPaint();
                    kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                    StaticLayout staticLayout = new StaticLayout(str, 0, str.length(), paint, iB, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
                    if (staticLayout.getLineCount() > 2) {
                        String string = textView2.getContext().getString(R.string.f4l);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        float fMeasureText = textView2.getPaint().measureText(string);
                        TextPaint paint2 = textView2.getPaint();
                        kotlin.jvm.internal.o.f(paint2, "getPaint(...)");
                        String strSubstring = str.substring(0, staticLayout.getLineEnd(1) - new StaticLayout(string, 0, string.length(), paint2, (int) fMeasureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true).getLineEnd(0));
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        textView2.setText(new SpannableString(strSubstring.concat(string)));
                    } else {
                        textView2.setText(str);
                    }
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        View view6 = this.f356979e;
        if (view6 != null && (viewFindViewById = view6.findViewById(R.id.f41467g34)) != null) {
            viewFindViewById.setOnClickListener(new c0(this));
        }
        if (O3()) {
            return;
        }
        if (weImageView2 != null) {
            weImageView2.setVisibility(4);
        }
        if (textView != null) {
            textView.setVisibility(4);
        }
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    @Override // sk2.j
    public void J3() {
        super.J3();
        T3(0);
    }

    @Override // sk2.j
    public void K3(float f16) {
        if (this.f356969x) {
            View view = this.f356979e;
            if (view != null && view.getVisibility() == 0) {
                View view2 = this.f356979e;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                P3();
                this.f356969x = false;
            }
        }
    }

    @Override // sk2.j
    public boolean M3() {
        return ((Number) ((o32.g) ((oh5.n) a20.f119122m3).getValue()).p()).intValue() != 1 && !((a7) ((k0) bv4.n0.c(k0.class))).f217060d && ((Number) ((o32.g) ((oh5.n) a20.D2).getValue()).p()).intValue() == 0 && ((Number) ((o32.g) ((oh5.n) a20.A2).getValue()).p()).intValue() == 1 && j42.e.a() && !((Boolean) a20.f118939a.p0().p()).booleanValue();
    }

    @Override // sk2.j
    public void N3() {
        View view;
        if (this.f356980f || I3() || (view = this.f356979e) == null) {
            return;
        }
        this.f356966u = new e0(this, view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f356966u);
        }
    }

    public boolean O3() {
        return true;
    }

    public final void P3() {
        j.C3(this, R3(), 260L, 0.0f, 4, null);
    }

    public void Q3(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        View view = this.f356979e;
        boolean z16 = false;
        if (view != null && view.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            int action = event.getAction();
            if (action == 0) {
                this.f356970y = event.getY();
                return;
            }
            if (action != 1) {
                return;
            }
            float y16 = event.getY() - this.f356970y;
            if (y16 <= 0.0f || y16 <= this.f356971z) {
                return;
            }
            P3();
        }
    }

    public final int R3() {
        int i16 = this.f356967v;
        return i16 > 0 ? i16 : is4.a.b(getContext(), 170);
    }

    public void S3() {
        P3();
        RecyclerView recyclerView = this.f356981g;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "onClickGuide", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "onClickGuide", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }

    public final void T3(int i16) {
        for (View view : this.f356968w) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "setViewListVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC", "setViewListVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // sk2.j
    public String getTag() {
        return this.f356963r;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356965t);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f356963r = "FinderShareGuidePopupTipUIC";
        this.f356964s = "";
        this.f356968w = new LinkedList();
        this.f356969x = true;
        this.f356970y = -1.0f;
        this.f356971z = ViewConfiguration.getTouchSlop();
    }
}
