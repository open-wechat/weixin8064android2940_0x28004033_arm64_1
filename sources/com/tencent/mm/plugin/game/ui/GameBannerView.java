package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMDotView;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class GameBannerView extends LinearLayout implements ViewPager.OnPageChangeListener, View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132226d;

    /* renamed from: e, reason: collision with root package name */
    public ViewPager f132227e;

    /* renamed from: f, reason: collision with root package name */
    public v f132228f;

    /* renamed from: g, reason: collision with root package name */
    public MMDotView f132229g;

    /* renamed from: h, reason: collision with root package name */
    public int f132230h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f132231i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f132232m;

    /* renamed from: n, reason: collision with root package name */
    public float f132233n;

    /* renamed from: o, reason: collision with root package name */
    public float f132234o;

    public GameBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132230h = 0;
        this.f132232m = new com.tencent.mm.sdk.platformtools.e4(new t(this), true);
        this.f132233n = 0.0f;
        this.f132234o = 0.0f;
        this.f132226d = context;
        View.inflate(context, R.layout.bdy, this);
        this.f132231i = new LinkedList();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBannerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof u)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBannerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        u uVar = (u) view.getTag();
        com.tencent.mm.pluginsdk.model.app.m mVar = uVar.f133322a;
        boolean zK0 = x8.K0(uVar.f133324c);
        Context context = this.f132226d;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "null or nil url", null);
            Bundle bundle = new Bundle();
            bundle.putCharSequence("game_app_id", mVar.field_appId);
            bundle.putInt("game_report_from_scene", 5);
            com.tencent.mm.game.report.l.c(this.f132226d, 11, 1101, 1, aw2.f.o(context, mVar.field_appId, null, bundle, 0), this.f132230h, null);
        } else {
            com.tencent.mm.game.report.l.c(this.f132226d, 11, 1101, 1, aw2.f.v(context, uVar.f133324c, null, null), this.f132230h, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBannerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132229g = (MMDotView) findViewById(R.id.gik);
        ViewPager viewPager = (ViewPager) findViewById(R.id.gil);
        this.f132227e = viewPager;
        viewPager.setOnPageChangeListener(this);
        this.f132228f = new v(this, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            float r1 = r7.getRawX()
            float r2 = r7.getRawY()
            r3 = 3
            r4 = 1
            if (r0 == 0) goto L44
            if (r0 == r4) goto L34
            r5 = 2
            if (r0 == r5) goto L18
            if (r0 == r3) goto L34
            goto L48
        L18:
            float r0 = r6.f132233n
            float r1 = r1 - r0
            int r0 = (int) r1
            float r1 = r6.f132234o
            float r2 = r2 - r1
            int r1 = (int) r2
            int r0 = java.lang.Math.abs(r0)
            int r1 = java.lang.Math.abs(r1)
            if (r0 <= r1) goto L48
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L48
            r0.requestDisallowInterceptTouchEvent(r4)
            goto L48
        L34:
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L3e
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
        L3e:
            r0 = 0
            r6.f132233n = r0
            r6.f132234o = r0
            goto L48
        L44:
            r6.f132233n = r1
            r6.f132234o = r2
        L48:
            int r0 = r7.getAction()
            com.tencent.mm.sdk.platformtools.e4 r1 = r6.f132232m
            if (r0 == 0) goto L5b
            if (r0 == r4) goto L55
            if (r0 == r3) goto L55
            goto L5e
        L55:
            r2 = 5000(0x1388, double:2.4703E-320)
            r1.c(r2, r2)
            goto L5e
        L5b:
            r1.d()
        L5e:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.GameBannerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        LinkedList linkedList = this.f132231i;
        int size = i16 % linkedList.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "now selected page %d, now exactly positon : %d", Integer.valueOf(i16), Integer.valueOf(size));
        if (((u) linkedList.get(size)).f133322a == null || !rg0.j1.a()) {
            return;
        }
        com.tencent.mm.game.report.l.c(this.f132226d, 11, 1101, size + 1, 1, this.f132230h, null);
    }

    public void setBannerList(LinkedList<u> linkedList) {
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameBannerView", "Empty banner list", null);
            setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "bannerList size", Integer.valueOf(linkedList.size()));
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f132232m;
        e4Var.d();
        LinkedList linkedList2 = this.f132231i;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        this.f132227e.setAdapter(this.f132228f);
        this.f132227e.setCurrentItem(linkedList.size() * 1000, false);
        if (linkedList2.size() > 1) {
            e4Var.c(5000L, 5000L);
        }
        this.f132229g.setVisibility(8);
        setVisibility(0);
    }

    public void setSourceScene(int i16) {
        this.f132230h = i16;
    }
}
