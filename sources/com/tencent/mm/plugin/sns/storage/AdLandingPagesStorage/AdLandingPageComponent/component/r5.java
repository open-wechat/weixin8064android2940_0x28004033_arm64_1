package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes4.dex */
public class r5 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f155717d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f155718e;

    /* renamed from: f, reason: collision with root package name */
    public nx3.r0 f155719f;

    /* renamed from: g, reason: collision with root package name */
    public final int f155720g;

    /* renamed from: h, reason: collision with root package name */
    public final int f155721h;

    /* renamed from: i, reason: collision with root package name */
    public final int f155722i = 600;

    /* renamed from: m, reason: collision with root package name */
    public final int f155723m = 700;

    /* renamed from: n, reason: collision with root package name */
    public final int f155724n = 250;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f155725o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f155726p = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public final Set f155727q = new HashSet();

    /* renamed from: r, reason: collision with root package name */
    public final ViewPager f155728r;

    public r5(Context context, LayoutInflater layoutInflater, nx3.r0 r0Var, int i16, ViewPager viewPager) {
        this.f155717d = context;
        this.f155718e = layoutInflater;
        this.f155719f = r0Var;
        this.f155720g = i16;
        this.f155721h = ka.c(context)[0];
        this.f155728r = viewPager;
    }

    public static /* synthetic */ int a(r5 r5Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        int i16 = r5Var.f155723m;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        return i16;
    }

    public static void b(r5 r5Var, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        r5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startRightSecondAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -5.0f, 0.0f, 0.0f);
        long j16 = r5Var.f155723m;
        translateAnimation.setDuration(j16);
        translateAnimation.setInterpolator(new DecelerateInterpolator(1.2f));
        animationSet.addAnimation(translateAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.8f, 0.3f);
        alphaAnimation.setDuration(j16);
        alphaAnimation.setInterpolator(new DecelerateInterpolator(1.2f));
        animationSet.addAnimation(alphaAnimation);
        animationSet.setAnimationListener(new n5(r5Var, imageView));
        imageView.startAnimation(animationSet);
        SnsMethodCalculate.markEndTimeMs("startRightSecondAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }

    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("didToPage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        HashMap map = this.f155726p;
        for (Integer num : map.keySet()) {
            q5 q5Var = (q5) map.get(num);
            if (q5Var != null) {
                LinkedList linkedList = q5Var.f155692a;
                if (linkedList.size() != 0) {
                    int iIntValue = num.intValue();
                    int i17 = 0;
                    Set set = this.f155727q;
                    if (iIntValue == i16) {
                        while (i17 < linkedList.size()) {
                            a2 a2Var = (a2) linkedList.get(i17);
                            if (a2Var.y()) {
                                a2Var.H();
                                a2Var.G();
                                ((HashSet) set).add(a2Var.x());
                            } else {
                                if (((HashSet) set).contains(a2Var.x())) {
                                    a2Var.K();
                                    ((HashSet) set).remove(a2Var.x());
                                }
                            }
                            i17++;
                        }
                    } else {
                        while (i17 < linkedList.size()) {
                            a2 a2Var2 = (a2) linkedList.get(i17);
                            if (((HashSet) set).contains(a2Var2.x())) {
                                a2Var2.K();
                                ((HashSet) set).remove(a2Var2.x());
                            }
                            i17++;
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("didToPage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }

    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("startRightIconAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        View view = (View) this.f155725o.get(Integer.valueOf(i16));
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("startRightIconAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.n4x);
        if (imageView != null && imageView.getVisibility() == 0) {
            SnsMethodCalculate.markStartTimeMs("startRightIconAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
            imageView.setAlpha(0.0f);
            imageView.setTag("1");
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.8f);
            alphaAnimation.setDuration(this.f155722i);
            alphaAnimation.setInterpolator(new DecelerateInterpolator(1.2f));
            alphaAnimation.setAnimationListener(new p5(this, imageView));
            imageView.startAnimation(alphaAnimation);
            SnsMethodCalculate.markEndTimeMs("startRightIconAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("startRightIconAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("destroyItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        viewGroup.removeView((View) obj);
        this.f155725o.remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("destroyItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup viewGroup) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("finishUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        finishUpdate((View) viewGroup);
        ViewPager viewPager = this.f155728r;
        int currentItem = viewPager.getCurrentItem();
        if (currentItem == 0) {
            currentItem = getCount() - 2;
        } else if (currentItem >= getCount() - 1) {
            currentItem = 1;
        }
        viewPager.setCurrentItem(currentItem, false);
        SnsMethodCalculate.markEndTimeMs("finishUpdate", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        int size = this.f155719f.F.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        return size;
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        SnsMethodCalculate.markStartTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        HashMap map = this.f155725o;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (map.get(Integer.valueOf(iIntValue)) == obj) {
                SnsMethodCalculate.markEndTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
                return iIntValue;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getItemPosition", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        String str;
        HashMap map;
        int i17;
        int i18;
        String str2 = "instantiateItem";
        SnsMethodCalculate.markStartTimeMs("instantiateItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        HashMap map2 = this.f155725o;
        if (map2.containsKey(Integer.valueOf(i16))) {
            Object obj = map2.get(Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("instantiateItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
            return obj;
        }
        int i19 = 0;
        View viewInflate = this.f155718e.inflate(R.layout.f45492cq1, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.n4v);
        int i26 = this.f155720g;
        linearLayout.setBackgroundColor(i26);
        HashMap map3 = this.f155726p;
        q5 q5Var = (q5) map3.get(Integer.valueOf(i16));
        LinkedList linkedList = ((nx3.v) this.f155719f.F.get(i16)).F;
        Context context = this.f155717d;
        if (q5Var == null || q5Var.f155692a.size() == 0) {
            SnsMethodCalculate.markStartTimeMs("generateComponentsBy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
            q5 q5Var2 = new q5(this);
            if (linkedList == null) {
                SnsMethodCalculate.markEndTimeMs("generateComponentsBy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
                str = "instantiateItem";
                map = map2;
            } else {
                while (i19 < linkedList.size()) {
                    nx3.d0 d0Var = (nx3.d0) linkedList.get(i19);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageGroupListComponent", "gen component %s", d0Var.f315124d);
                    q5Var2.f155692a.add(sa.a(context, d0Var, linearLayout, i26));
                    i19++;
                    linkedList = linkedList;
                    str2 = str2;
                    map2 = map2;
                }
                str = str2;
                map = map2;
                SnsMethodCalculate.markEndTimeMs("generateComponentsBy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
            }
            if (i16 > 0 && i16 < getCount() - 1) {
                map3.put(Integer.valueOf(i16), q5Var2);
            }
            q5Var = q5Var2;
        } else {
            str = "instantiateItem";
            map = map2;
        }
        Iterator it = q5Var.f155692a.iterator();
        while (it.hasNext()) {
            View viewV = ((a2) it.next()).v();
            if (viewV.getParent() != null && (viewV.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewV.getParent()).removeView(viewV);
            }
            linearLayout.addView(viewV);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n4x);
        TextView textView = (TextView) viewInflate.findViewById(R.id.n4w);
        if (i26 - (-16777216) <= (-1) - i26) {
            imageView.setImageDrawable(is4.a.i(context, R.drawable.ccj));
        } else {
            imageView.setImageDrawable(is4.a.i(context, R.drawable.cck));
        }
        nx3.r0 r0Var = this.f155719f;
        if (r0Var.G == 1) {
            imageView.setVisibility(8);
            textView.setVisibility(8);
        } else {
            if (i16 == r0Var.F.size() - 1) {
                imageView.setVisibility(8);
                i17 = 0;
            } else {
                i17 = 0;
                imageView.setVisibility(0);
            }
            int count = getCount() - 2;
            if (i16 == 0) {
                imageView.setVisibility(8);
                i18 = count;
            } else if (i16 >= getCount() - 1) {
                imageView.setVisibility(i17);
                i18 = 1;
            } else {
                if (i16 == count) {
                    imageView.setVisibility(8);
                }
                i18 = i16;
            }
            textView.setText(i18 + "/" + count);
        }
        viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(this.f155721h, linearLayout.getMeasuredHeight()));
        viewInflate.setBackgroundColor(i26);
        viewGroup.addView(viewInflate);
        viewGroup.setBackgroundColor(i26);
        map.put(Integer.valueOf(i16), viewInflate);
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("isViewFromObject", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        boolean z16 = view == ((View) obj);
        SnsMethodCalculate.markEndTimeMs("isViewFromObject", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        return z16;
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(ViewGroup viewGroup, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("setPrimaryItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
        super.setPrimaryItem((View) viewGroup, i16, obj);
        SnsMethodCalculate.markEndTimeMs("setPrimaryItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGroupListComponent$TurnPagerAdapter");
    }
}
