package k04;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import pw3.x0;

/* loaded from: classes4.dex */
public class h extends b {

    /* renamed from: t */
    public static final /* synthetic */ int f285461t = 0;

    /* renamed from: i */
    public final HashMap f285462i;

    /* renamed from: m */
    public final int f285463m;

    /* renamed from: n */
    public final boolean f285464n;

    /* renamed from: o */
    public boolean f285465o;

    /* renamed from: p */
    public boolean f285466p;

    /* renamed from: q */
    public final boolean f285467q;

    /* renamed from: r */
    public final d f285468r;

    /* renamed from: s */
    public int f285469s;

    public h(Context context, List list, int i16, int i17, boolean z16, boolean z17, d dVar) {
        super(context, i16);
        this.f285462i = new HashMap();
        this.f285469s = 0;
        super.c(h(list));
        this.f285463m = i17;
        this.f285464n = z16;
        this.f285467q = z17;
        this.f285468r = dVar;
        if (z17) {
            d();
        }
        g();
    }

    @Override // k04.b
    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("set", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        super.c(h(list));
        if (this.f285467q) {
            d();
        }
        g();
        SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("addDummyHeader", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        for (int i16 = 0; i16 < j(); i16++) {
            SnsPublishImageItem snsPublishImageItem = new SnsPublishImageItem("", 0, 0, 0);
            SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            g gVar = new g(this, null);
            gVar.f285456a = snsPublishImageItem;
            gVar.f285457b = getCount();
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            gVar.f285457b = getCount();
            SnsMethodCalculate.markStartTimeMs("add", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
            a(gVar);
            this.f285437g.add(i16, gVar);
            notifyDataSetChanged();
            SnsMethodCalculate.markEndTimeMs("add", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("addDummyHeader", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
    }

    public boolean f(int i16) {
        SnsMethodCalculate.markStartTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (i16 < j()) {
            SnsMethodCalculate.markEndTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            return false;
        }
        if (this.f285465o) {
            boolean z16 = i16 != getCount() - 1;
            SnsMethodCalculate.markEndTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            return z16;
        }
        SnsMethodCalculate.markStartTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("canReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r9 = this;
            java.lang.String r0 = "checkAddImg"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r9.f285464n
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            int r4 = r9.getCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r5 = r9.j()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = r9.f285463m
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            boolean r8 = r9.f285465o
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r7, r8}
            java.lang.String r4 = "DynamicGridAdapter"
            java.lang.String r5 = "showAddImg %s, getCount %d, getHeaderCount %d, maxShowCount %d\uff0c showing %s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            r3 = 0
            if (r2 == 0) goto L88
            java.lang.String r2 = "getPicCount"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            int r4 = r9.getCount()
            int r5 = r9.j()
            int r4 = r4 - r5
            boolean r5 = r9.f285465o
            int r4 = r4 - r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r4 >= r6) goto L88
            boolean r2 = r9.f285465o
            if (r2 != 0) goto L8a
            r2 = 1
            r9.f285465o = r2
            com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem r2 = new com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem
            java.lang.String r4 = ""
            r2.<init>(r4, r3, r3, r3)
            java.lang.String r3 = "convert"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r1)
            k04.g r4 = new k04.g
            r5 = 0
            r4.<init>(r9, r5)
            r4.f285456a = r2
            int r2 = r9.getCount()
            r4.f285457b = r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r1)
            java.lang.String r2 = "add"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r9.a(r4)
            java.util.ArrayList r5 = r9.f285437g
            r5.add(r4)
            r9.notifyDataSetChanged()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L8a
        L88:
            r9.f285465o = r3
        L8a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k04.h.g():void");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (TextUtils.isEmpty(((SnsPublishBaseMultiPicItem) ((g) getItem(i16)).f285456a).b())) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            return 1;
        }
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        e eVar;
        View viewInflate = view;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (viewInflate == null) {
            SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
            SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
            viewInflate = LayoutInflater.from(this.f285436f).inflate(R.layout.ct9, viewGroup, false);
            eVar = new e(this, viewInflate, null);
            viewInflate.setTag(R.id.has, eVar);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            l(eVar.f285445c);
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            l(eVar.f285444b);
        } else {
            eVar = (e) viewInflate.getTag(R.id.has);
        }
        SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = (SnsPublishBaseMultiPicItem) ((g) getItem(i16)).f285456a;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
        boolean zIsEmpty = TextUtils.isEmpty(snsPublishBaseMultiPicItem.b());
        ImageView imageView = eVar.f285445c;
        ImageView imageView2 = eVar.f285444b;
        View view2 = eVar.f285443a;
        h hVar = eVar.f285447e;
        if (zIsEmpty) {
            imageView.setBackgroundResource(R.color.a6n);
            imageView2.setImageDrawable(gk.e(imageView2.getContext(), R.raw.album_post_add_picture_btn, is4.a.d(imageView2.getContext(), R.color.FG_1)));
            imageView2.setContentDescription(imageView2.getContext().getString(R.string.j8w));
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            int i17 = hVar.f285469s;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            int i18 = (i17 * 35) / 100;
            imageView2.setPadding(i18, i18, i18, i18);
            if (i16 > 0) {
                view2.setTag(-1);
            } else if (i16 < hVar.j()) {
                view2.setTag(Integer.MAX_VALUE);
            } else if (i16 == 0) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
                if (!hVar.f285467q) {
                    view2.setTag(-1);
                }
            }
        } else {
            view2.setTag(Integer.valueOf(hVar.k(i16)));
            imageView2.setBackgroundDrawable(null);
            imageView2.setImageBitmap(null);
            imageView2.setTag(snsPublishBaseMultiPicItem.b());
            imageView2.setContentDescription(imageView2.getContext().getString(R.string.jar));
            imageView2.setPadding(0, 0, 0, 0);
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            HashMap map = hVar.f285462i;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            Bitmap bitmap = (Bitmap) map.get(snsPublishBaseMultiPicItem.b());
            if (x0.f(bitmap)) {
                imageView2.setImageBitmap(bitmap);
            } else {
                new f(hVar, imageView2, snsPublishBaseMultiPicItem.b()).d("");
            }
        }
        SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
        if (i16 < j()) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            imageView2.setVisibility(4);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            imageView.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            View view3 = viewInflate;
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            imageView2.setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$MyViewHolder");
            imageView.setVisibility(0);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view4 = viewInflate;
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        SnsMethodCalculate.markStartTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return 2;
    }

    public final List h(List list) {
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        ArrayList arrayList = new ArrayList(list.size());
        int i16 = 0;
        for (Object obj : list) {
            g gVar = new g(this, null);
            gVar.f285456a = obj;
            gVar.f285457b = i16;
            arrayList.add(gVar);
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return arrayList;
    }

    public int j() {
        SnsMethodCalculate.markStartTimeMs("getHeaderCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (!this.f285467q) {
            SnsMethodCalculate.markEndTimeMs("getHeaderCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            return 0;
        }
        SnsMethodCalculate.markStartTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("getHeaderCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return this.f285438h;
    }

    public int k(int i16) {
        SnsMethodCalculate.markStartTimeMs("getOriginPos", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        int iJ = i16 - j();
        SnsMethodCalculate.markEndTimeMs("getOriginPos", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        return iJ;
    }

    public final void l(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setPicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (this.f285469s == 0) {
            int iC2 = l4.mc().c2();
            if (iC2 == 0) {
                SnsMethodCalculate.markEndTimeMs("setPicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
                return;
            }
            Context context = this.f285436f;
            int dimensionPixelSize = ((iC2 - (context.getResources().getDimensionPixelSize(R.dimen.ab1) * 4)) - (context.getResources().getDimensionPixelSize(R.dimen.hi) * 2)) / 3;
            this.f285469s = dimensionPixelSize;
            int i16 = l4.f154649y0;
            if (dimensionPixelSize > i16) {
                dimensionPixelSize = i16;
            }
            this.f285469s = dimensionPixelSize;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i17 = this.f285469s;
        layoutParams.width = i17;
        layoutParams.height = i17;
        imageView.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
    }
}
