package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SpinnerAdapter;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class ZoomImagePreviewer extends MMGestureGallery implements i {

    /* renamed from: l1 */
    public p5 f75940l1;

    /* renamed from: p1 */
    public int f75941p1;

    /* renamed from: q1 */
    public int f75942q1;

    /* renamed from: r1 */
    public float f75943r1;

    /* renamed from: s1 */
    public final HashMap f75944s1;

    /* renamed from: t1 */
    public final HashSet f75945t1;

    /* renamed from: u1 */
    public int f75946u1;

    /* renamed from: v1 */
    public final a1 f75947v1;

    /* renamed from: x0 */
    public z0 f75948x0;

    /* renamed from: y0 */
    public final ArrayList f75949y0;

    public ZoomImagePreviewer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f75949y0 = new ArrayList();
        this.f75941p1 = 0;
        this.f75942q1 = 0;
        this.f75943r1 = 1.0f;
        this.f75944s1 = new HashMap();
        this.f75945t1 = new HashSet();
        this.f75946u1 = 0;
        this.f75947v1 = new a1(this, null);
        this.f75948x0 = new z0(this, null);
        setVerticalFadingEdgeEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        setAdapter((SpinnerAdapter) this.f75948x0);
        setSelection(0);
    }

    public void e(String str, String str2) {
        HashSet hashSet = this.f75945t1;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
        a1 a1Var = this.f75947v1;
        a1Var.getClass();
        HashMap map = new HashMap();
        map.put("url", str);
        map.put(TPReportKeys.PlayerStep.PLAYER_REASON, str2);
        ZoomImagePreviewer zoomImagePreviewer = a1Var.f75952i;
        map.put("viewId", Integer.valueOf(zoomImagePreviewer.f75946u1));
        a1Var.t(map);
        a1Var.p(zoomImagePreviewer.f75940l1.c1());
        a1Var.m();
    }

    public void f(ArrayList arrayList) {
        m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "updateDataView", null);
        if (this.f75940l1 == null || arrayList == null) {
            m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "updateDataView url is empty or component is null", null);
            return;
        }
        ArrayList arrayList2 = this.f75949y0;
        if (arrayList2.isEmpty() && !arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
            this.f75948x0.notifyDataSetChanged();
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!arrayList2.contains(str)) {
                arrayList3.add(str);
                m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "new url is added, url:%s", str);
            }
        }
        if (!arrayList3.isEmpty()) {
            m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "add new Data", null);
            arrayList2.addAll(arrayList3);
            this.f75948x0.notifyDataSetChanged();
        }
        m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "update Data", null);
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            SoftReference softReference = (SoftReference) this.f75944s1.get(str2);
            if (softReference == null || softReference.get() == null) {
                m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "update Data url with view is recycle or not exist, url:%s", str2);
            } else {
                MultiTouchImageView multiTouchImageView = (MultiTouchImageView) softReference.get();
                m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "update Data width:%d, height:%d, scale:%f", Integer.valueOf(this.f75941p1), Integer.valueOf(this.f75942q1), Float.valueOf(this.f75943r1));
                multiTouchImageView.postDelayed(new w0(this, multiTouchImageView), 100L);
            }
        }
    }

    public void setComponent(p5 p5Var) {
        this.f75940l1 = p5Var;
    }

    public void setData(ArrayList<String> arrayList) {
        m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "setData", null);
        if (this.f75940l1 == null || arrayList == null) {
            m2.j("MicroMsg.appbrand.ZoomImagePreviewer", "url is empty or component is null", null);
            return;
        }
        ArrayList arrayList2 = this.f75949y0;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.f75948x0.notifyDataSetChanged();
    }

    public void setScale(float f16) {
        this.f75943r1 = f16;
    }

    public void setViewId(int i16) {
        this.f75946u1 = i16;
    }

    public ZoomImagePreviewer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f75949y0 = new ArrayList();
        this.f75941p1 = 0;
        this.f75942q1 = 0;
        this.f75943r1 = 1.0f;
        this.f75944s1 = new HashMap();
        this.f75945t1 = new HashSet();
        this.f75946u1 = 0;
        this.f75947v1 = new a1(this, null);
        this.f75948x0 = new z0(this, null);
        setVerticalFadingEdgeEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        setAdapter((SpinnerAdapter) this.f75948x0);
        setSelection(0);
    }
}
