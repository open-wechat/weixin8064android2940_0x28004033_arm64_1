package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/ui/MMBottomButtonList;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MMBottomButtonList extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final List f185316d;

    /* renamed from: e, reason: collision with root package name */
    public final List f185317e;

    /* renamed from: f, reason: collision with root package name */
    public final List f185318f;

    /* renamed from: g, reason: collision with root package name */
    public final List f185319g;

    /* renamed from: h, reason: collision with root package name */
    public final List f185320h;

    /* renamed from: i, reason: collision with root package name */
    public final int f185321i;

    /* renamed from: m, reason: collision with root package name */
    public final int f185322m;

    /* renamed from: n, reason: collision with root package name */
    public final int f185323n;

    /* renamed from: o, reason: collision with root package name */
    public final int f185324o;

    /* renamed from: p, reason: collision with root package name */
    public final int f185325p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMBottomButtonList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a(String text, di5.l onCLick) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(onCLick, "onCLick");
        List list = this.f185317e;
        if (!list.isEmpty()) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundResource(R.color.f35433br);
            ((ArrayList) this.f185316d).add(imageView);
        }
        Button button = new Button(getContext(), null, 0);
        button.setText(text);
        button.setBackground(null);
        button.setTextSize(0, is4.a.h(button.getContext(), R.dimen.f36665h2));
        button.setTextColor(button.getContext().getColor(R.color.f36140vr));
        ok.i(button.getPaint());
        button.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        button.setOnClickListener(new ob(onCLick, button));
        addView(button);
        ((ArrayList) list).add(button);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        List list;
        int i26;
        List list2;
        int i27;
        List list3 = this.f185316d;
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            removeViewInLayout((View) it.next());
        }
        int i28 = i18 - i16;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i29 = 0;
        int i36 = 0;
        for (Object obj : this.f185318f) {
            int i37 = i29 + 1;
            if (i29 < 0) {
                ph5.c0.p();
                throw null;
            }
            List list4 = (List) obj;
            if (list4.isEmpty()) {
                list = list3;
                i26 = i28;
            } else {
                int iIntValue = ((Number) ((ArrayList) this.f185319g).get(i29)).intValue();
                int iIntValue2 = ((Number) ((ArrayList) this.f185320h).get(i29)).intValue();
                int paddingLeft2 = paddingLeft + ((((i28 - getPaddingLeft()) - getPaddingRight()) - iIntValue) / 2);
                int i38 = 0;
                for (Object obj2 : list4) {
                    int i39 = i38 + 1;
                    if (i38 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    View view = (View) obj2;
                    if (view.getVisibility() != 8) {
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        int i46 = paddingTop + ((iIntValue2 - measuredHeight) / 2);
                        i27 = i28;
                        view.layout(paddingLeft2, i46, paddingLeft2 + measuredWidth, measuredHeight + i46);
                        if (i38 != 0) {
                            int i47 = i36 + 1;
                            View view2 = (View) ((ArrayList) list3).get(i36);
                            int i48 = this.f185322m;
                            int i49 = this.f185323n;
                            list2 = list3;
                            addViewInLayout(view2, -1, new ViewGroup.LayoutParams(i48, i49), true);
                            int i56 = (paddingLeft2 - this.f185321i) - i48;
                            view2.layout(i56, i46, i48 + i56, i49 + i46);
                            i36 = i47;
                        } else {
                            list2 = list3;
                        }
                        paddingLeft2 += measuredWidth + this.f185324o;
                    } else {
                        list2 = list3;
                        i27 = i28;
                    }
                    i28 = i27;
                    i38 = i39;
                    list3 = list2;
                }
                list = list3;
                i26 = i28;
                paddingTop += iIntValue2 + this.f185325p;
                paddingLeft = getPaddingLeft();
            }
            i28 = i26;
            i29 = i37;
            list3 = list;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int i19;
        int paddingTop;
        int paddingBottom;
        if (View.MeasureSpec.getMode(i16) == 0) {
            throw new IllegalStateException("MMBottomButtonList\u5fc5\u987b\u8bbe\u7f6e\u5bbd\u5ea6\u7ea6\u675f\u4e3aMATCH_PARENT\u6216\u8005\u5177\u4f53\u6570\u503c\uff0c\u4ee5\u4fdd\u8bc1\u5176measuremode \u4e3a AT_MOST\u6216\u8005EXACTLY\uff0c\u5f53\u524d\u6d4b\u91cf\u6a21\u5f0f\u4e3aUNSPECIFIED");
        }
        List list = this.f185320h;
        ((ArrayList) list).clear();
        List list2 = this.f185319g;
        ((ArrayList) list2).clear();
        List list3 = this.f185318f;
        ((ArrayList) list3).clear();
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i17) - getPaddingTop()) - getPaddingBottom();
        int i26 = Integer.MIN_VALUE;
        int iMakeMeasureSpec = View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f185317e.iterator();
        int i27 = 0;
        int iMax = 0;
        int i28 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i18 = this.f185324o;
            if (!zHasNext) {
                break;
            }
            View view = (View) it.next();
            Iterator it5 = it;
            if (view.getVisibility() != 8) {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, i26), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                if (i27 + measuredWidth > size) {
                    ((ArrayList) list3).add(ph5.n0.T0(arrayList));
                    arrayList.clear();
                    ((ArrayList) list).add(Integer.valueOf(iMax));
                    ((ArrayList) list2).add(Integer.valueOf(i27 - i18));
                    i28 += iMax + this.f185325p;
                    i27 = 0;
                    iMax = 0;
                }
                iMax = Math.max(iMax, view.getMeasuredHeight());
                i27 += measuredWidth + i18;
                arrayList.add(view);
            }
            it = it5;
            i26 = Integer.MIN_VALUE;
        }
        ((ArrayList) list3).add(ph5.n0.T0(arrayList));
        ((ArrayList) list2).add(Integer.valueOf(i27 - i18));
        ((ArrayList) list).add(Integer.valueOf(iMax));
        if (View.MeasureSpec.getMode(i17) != 0) {
            if (View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE && (i19 = i28 + iMax) < size2) {
                paddingTop = i19 + getPaddingTop();
                paddingBottom = getPaddingBottom();
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i16), size2);
        }
        paddingTop = i28 + iMax + getPaddingTop();
        paddingBottom = getPaddingBottom();
        size2 = paddingTop + paddingBottom;
        setMeasuredDimension(View.MeasureSpec.getSize(i16), size2);
    }

    public /* synthetic */ MMBottomButtonList(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMBottomButtonList(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f185316d = new ArrayList();
        this.f185317e = new ArrayList();
        this.f185318f = new ArrayList();
        this.f185319g = new ArrayList();
        this.f185320h = new ArrayList();
        int iF = is4.a.f(context, R.dimen.f36384j);
        this.f185321i = iF;
        int iF2 = is4.a.f(context, R.dimen.f36453bd);
        this.f185322m = iF2;
        this.f185323n = is4.a.f(context, R.dimen.f36680hi);
        this.f185324o = (iF * 2) + iF2;
        this.f185325p = is4.a.f(context, R.dimen.f36550dv);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }
}
