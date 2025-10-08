package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import d05.u;
import di5.a;
import di5.l;
import dz0.p7;
import gj0.b;
import h12.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import pp2.f5;
import qd2.m0;
import s65.a1;
import tb2.e;
import uk2.i3;
import v52.d5;
import wq4.bu5;
import wq4.cu5;
import yc2.p0;
import yc2.u3;
import zk2.a6;
import zk2.b6;
import zk2.t5;
import zk2.u5;
import zk2.v5;
import zk2.w5;
import zk2.y5;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\b!\u0010%R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getOnLoadMoreCallback", "()Ldi5/a;", "setOnLoadMoreCallback", "(Ldi5/a;)V", "onLoadMoreCallback", "Lkotlin/Function1;", "Lwq4/la0;", "m", "Ldi5/l;", "getOnSkuItemClick", "()Ldi5/l;", "setOnSkuItemClick", "(Ldi5/l;)V", "onSkuItemClick", "Landroid/view/View;", "n", "Loh5/g;", "getLoadMoreWithImg", "()Landroid/view/View;", "loadMoreWithImg", "o", "getLoadMoreWithoutImg", "loadMoreWithoutImg", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShoppingSkuList extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f118910p = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a onLoadMoreCallback;

    /* renamed from: e, reason: collision with root package name */
    public final View f118912e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f118913f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderLiveOneWayHorizontalBounceView f118914g;

    /* renamed from: h, reason: collision with root package name */
    public final Vibrator f118915h;

    /* renamed from: i, reason: collision with root package name */
    public m0 f118916i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public l onSkuItemClick;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g loadMoreWithImg;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g loadMoreWithoutImg;

    static {
        is4.a.a(a3.f181960a, 1.5f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingSkuList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dc9, (ViewGroup) null, false);
        o.f(viewInflate, "inflate(...)");
        this.f118912e = viewInflate;
        Object systemService = a3.f181960a.getSystemService("vibrator");
        this.f118915h = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        this.loadMoreWithImg = h.a(new y5(this));
        this.loadMoreWithoutImg = h.a(new a6(this));
        addView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.pu8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118914g = (FinderLiveOneWayHorizontalBounceView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.q19);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118913f = (ViewGroup) viewFindViewById2;
    }

    public static final void a(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        finderLiveShoppingSkuList.getClass();
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        u3 u3Var = u3.K;
        m0 m0Var = finderLiveShoppingSkuList.f118916i;
        if (m0Var == null) {
            o.o("item");
            throw null;
        }
        String strValueOf = String.valueOf(m0Var.f335607w);
        i3 i3Var = i3.f373753a;
        m0 m0Var2 = finderLiveShoppingSkuList.f118916i;
        if (m0Var2 != null) {
            p0.Zb(p0Var, u3Var, null, strValueOf, null, null, null, 0, 0L, i3Var.o(m0Var2.f335606v), null, null, null, false, null, 16120, null);
        } else {
            o.o("item");
            throw null;
        }
    }

    public static final void b(FinderLiveShoppingSkuList finderLiveShoppingSkuList) throws JSONException {
        finderLiveShoppingSkuList.getClass();
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        u3 u3Var = u3.f434606J;
        m0 m0Var = finderLiveShoppingSkuList.f118916i;
        if (m0Var == null) {
            o.o("item");
            throw null;
        }
        String strValueOf = String.valueOf(m0Var.f335607w);
        i3 i3Var = i3.f373753a;
        m0 m0Var2 = finderLiveShoppingSkuList.f118916i;
        if (m0Var2 != null) {
            p0.Zb(p0Var, u3Var, null, strValueOf, null, null, null, 0, 0L, i3Var.o(m0Var2.f335606v), null, null, null, false, null, 16120, null);
        } else {
            o.o("item");
            throw null;
        }
    }

    private final View getLoadMoreWithImg() {
        Object value = this.loadMoreWithImg.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getLoadMoreWithoutImg() {
        Object value = this.loadMoreWithoutImg.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void c(m0 item, e buContext, i iVar) {
        int i16;
        int i17;
        int i18;
        o.g(item, "item");
        o.g(buContext, "buContext");
        this.f118916i = item;
        cu5 cu5Var = (cu5) item.f335606v.getCustom(42);
        ViewGroup viewGroup = null;
        if (cu5Var != null) {
            int i19 = 0;
            LinkedList list = cu5Var.getList(0);
            int i26 = 1;
            if (!(list == null || list.isEmpty())) {
                pg pgVarA = qg.a(a3.f181960a);
                System.nanoTime();
                boolean z16 = oj.y() || oj.Q() || oj.A();
                String str = z.f182616a;
                int i27 = pgVarA.f196354a;
                if (!z16 && i27 > (i18 = pgVarA.f196355b)) {
                    i27 = i18;
                }
                int i28 = i27 * 3;
                String string = ((bu5) cu5Var.getList(0).getFirst()).getString(1);
                boolean z17 = !(string == null || string.length() == 0);
                setVisibility(0);
                ViewGroup viewGroup2 = this.f118913f;
                viewGroup2.removeAllViews();
                int size = cu5Var.getList(0).size();
                int i29 = 0;
                while (true) {
                    if (i29 >= size) {
                        break;
                    }
                    bu5 bu5Var = (bu5) cu5Var.getList(i19).get(i29);
                    viewGroup2.measure(i19, i19);
                    if (viewGroup2.getMeasuredWidth() >= i28) {
                        i19 = i26;
                        break;
                    }
                    o.d(bu5Var);
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dc8, viewGroup);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.q1b);
                    f fVar = f.f257991a;
                    Context context = textView.getContext();
                    o.f(context, "getContext(...)");
                    f.a(fVar, context, textView, 12.0f, 0.0f, 8, null);
                    ImageView imageView = (ImageView) viewInflate.findViewById(R.id.f43181n00);
                    View viewFindViewById = viewInflate.findViewById(R.id.q1h);
                    String string2 = bu5Var.getString(i19);
                    if (string2 == null) {
                        string2 = "";
                    }
                    textView.setText(string2);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                    marginLayoutParams.setMarginEnd(is4.a.b(getContext(), 8));
                    viewInflate.setLayoutParams(marginLayoutParams);
                    String string3 = bu5Var.getString(i26);
                    if (((string3 == null || string3.length() == 0) ? i26 : 0) == 0) {
                        imageView.setVisibility(0);
                        m1 m1Var = new m1((ij0.e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue());
                        d5 d5Var = (d5) n0.c(d5.class);
                        String string4 = bu5Var.getString(i26);
                        ((b) m1Var.a(((p7) d5Var).aa(string4 == null ? "" : string4, f40.f119622f))).c(imageView);
                        i16 = 2;
                        textView.setMaxLines(2);
                        textView.setMaxWidth(is4.a.a(getContext(), 64.0f));
                        i17 = 1;
                    } else {
                        i16 = 2;
                        imageView.setVisibility(8);
                        i17 = 1;
                        textView.setMaxLines(1);
                        textView.setMaxWidth(Integer.MAX_VALUE);
                    }
                    if (bu5Var.getInteger(i16) == i17) {
                        String string5 = bu5Var.getString(i17);
                        if (string5 == null || string5.length() == 0) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = c.f279565a;
                            arrayList2.add(0);
                            Collections.reverse(arrayList2);
                            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        textView.setTextColor(getContext().getColor(R.color.UN_BW_0_Alpha_0_3));
                        i19 = 0;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        i19 = 0;
                        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList", "getAndBindItemView", "(Lcom/tencent/mm/protocal/protobuf/SkuAttrInfo;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setTextColor(getContext().getColor(R.color.f35352t));
                        viewInflate.setOnClickListener(new v5(bu5Var, this, i29));
                    }
                    a1.h(viewInflate, new w5(this, i29));
                    viewGroup2.addView(viewInflate);
                    i29++;
                    viewGroup = null;
                    i26 = 1;
                }
                int integer = cu5Var.getInteger(1);
                FinderLiveOneWayHorizontalBounceView finderLiveOneWayHorizontalBounceView = this.f118914g;
                if (integer != 1 && i19 == 0) {
                    finderLiveOneWayHorizontalBounceView.setBounceBackListener(null);
                    return;
                }
                if (z17) {
                    ViewParent parent = getLoadMoreWithImg().getParent();
                    ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup3 != null) {
                        viewGroup3.removeView(getLoadMoreWithImg());
                    }
                    viewGroup2.addView(getLoadMoreWithImg(), new ViewGroup.LayoutParams(is4.a.a(getContext(), 50.0f), -2));
                    getLoadMoreWithImg().setOnClickListener(new t5(this));
                } else {
                    ViewParent parent2 = getLoadMoreWithoutImg().getParent();
                    ViewGroup viewGroup4 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(getLoadMoreWithoutImg());
                    }
                    viewGroup2.addView(getLoadMoreWithoutImg());
                    getLoadMoreWithoutImg().setOnClickListener(new u5(this));
                }
                finderLiveOneWayHorizontalBounceView.setBounceBackListener(new b6(this));
                return;
            }
        }
        m2.e("FinderLiveShoppingSkuList", "empty sku list!", null);
    }

    public final a getOnLoadMoreCallback() {
        return this.onLoadMoreCallback;
    }

    public final l getOnSkuItemClick() {
        return this.onSkuItemClick;
    }

    public final void setOnLoadMoreCallback(a aVar) {
        this.onLoadMoreCallback = aVar;
    }

    public final void setOnSkuItemClick(l lVar) {
        this.onSkuItemClick = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingSkuList(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dc9, (ViewGroup) null, false);
        o.f(viewInflate, "inflate(...)");
        this.f118912e = viewInflate;
        Object systemService = a3.f181960a.getSystemService("vibrator");
        this.f118915h = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        this.loadMoreWithImg = h.a(new y5(this));
        this.loadMoreWithoutImg = h.a(new a6(this));
        addView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.pu8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118914g = (FinderLiveOneWayHorizontalBounceView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.q19);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118913f = (ViewGroup) viewFindViewById2;
    }
}
