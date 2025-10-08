package k04;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.plugin.sns.ui.t4;
import com.tencent.mm.plugin.sns.ui.u4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class s implements u4 {

    /* renamed from: a */
    public final Context f285485a;

    /* renamed from: b */
    public final h f285486b;

    /* renamed from: c */
    public final DynamicGridView f285487c;

    /* renamed from: d */
    public final t4 f285488d;

    /* renamed from: e */
    public float f285489e;

    /* renamed from: f */
    public final View f285490f;

    /* renamed from: g */
    public final ImageView f285491g;

    /* renamed from: h */
    public final TextView f285492h;

    /* renamed from: i */
    public final View f285493i;

    /* renamed from: j */
    public final View f285494j;

    /* renamed from: k */
    public final View f285495k;

    /* renamed from: l */
    public int f285496l;

    public s(View view, View view2, View view3, View view4, Context context, List list, int i16, DynamicGridView dynamicGridView, t4 t4Var, d dVar, boolean z16) {
        this.f285485a = context;
        this.f285488d = t4Var;
        this.f285490f = view2;
        this.f285493i = view3;
        this.f285487c = dynamicGridView;
        this.f285495k = view4;
        this.f285491g = (ImageView) view2.findViewById(R.id.cs4);
        this.f285492h = (TextView) view2.findViewById(R.id.csd);
        this.f285494j = view;
        dynamicGridView.setWobbleInEditMode(false);
        int iE = e();
        this.f285496l = iE;
        dynamicGridView.setColumnWidth(iE + (context.getResources().getDimensionPixelSize(R.dimen.ab1) * 2));
        dynamicGridView.setNumColumns(3);
        dynamicGridView.setOverScrollMode(2);
        dynamicGridView.setStretchMode(0);
        dynamicGridView.setClipChildren(false);
        dynamicGridView.setClipToPadding(false);
        dynamicGridView.setSelector(new ColorDrawable(0));
        SnsMethodCalculate.markStartTimeMs("enableAddDummyHeader", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgV2View");
        SnsMethodCalculate.markEndTimeMs("enableAddDummyHeader", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgV2View");
        h hVar = new h(context, list, 3, i16, z16, false, dVar);
        this.f285486b = hVar;
        int i17 = this.f285496l;
        SnsMethodCalculate.markStartTimeMs("updatePicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        hVar.f285469s = i17;
        SnsMethodCalculate.markEndTimeMs("updatePicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        h();
        dynamicGridView.setAdapter((ListAdapter) hVar);
        dynamicGridView.setOnDragListener(new k(this, dynamicGridView));
        dynamicGridView.setOnItemLongClickListener(new l(this));
        dynamicGridView.setOnItemClickListener(new m(this));
        dynamicGridView.setOnDropListener(new n(this, dynamicGridView, view));
        dynamicGridView.getViewTreeObserver().addOnPreDrawListener(new o(this, dynamicGridView, list));
        if (l4.mc().c2() == 0) {
            new q3().postDelayed(new p(this, list), 50L);
        }
    }

    public static void a(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("knowTips", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        View view = sVar.f285493i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "knowTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "knowTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a3.d().edit().putBoolean("key_show_tips", false).commit();
        SnsMethodCalculate.markEndTimeMs("knowTips", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
    }

    public static void b(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("resetDelAreaStyle", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        sVar.f285490f.setBackgroundColor(Color.parseColor("#e64340"));
        sVar.f285491g.setImageResource(R.raw.sns_img_delete);
        sVar.f285492h.setText(R.string.j_a);
        SnsMethodCalculate.markEndTimeMs("resetDelAreaStyle", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
    }

    public static /* synthetic */ View c(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        View view = sVar.f285490f;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        return view;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        DynamicGridView dynamicGridView = this.f285487c;
        if (dynamicGridView != null && dynamicGridView.getAdapter() == null) {
            h hVar = (h) dynamicGridView.getAdapter();
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setClean", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            hVar.f285466p = true;
            SnsMethodCalculate.markEndTimeMs("setClean", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
    }

    public abstract int e();

    public abstract void f(int i16);

    public void g(ArrayList arrayList, int i16) {
        SnsMethodCalculate.markStartTimeMs("setList", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        h hVar = this.f285486b;
        if (hVar != null) {
            m2.j("DynamicGrid", "setList: count:%d, maxLimit:%d", Integer.valueOf(arrayList.size()), Integer.valueOf(i16));
            hVar.c(arrayList);
            h();
        }
        SnsMethodCalculate.markEndTimeMs("setList", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("setupTipsView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        h hVar = this.f285486b;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getPicCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        int count = (hVar.getCount() - hVar.j()) - (hVar.f285465o ? 1 : 0);
        SnsMethodCalculate.markEndTimeMs("getPicCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs("checkShouldShowImgTipsView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        boolean z16 = a3.d().getBoolean("key_show_tips", true) && count > 1;
        SnsMethodCalculate.markEndTimeMs("checkShouldShowImgTipsView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        if (z16) {
            m2.j("DynamicGrid", "setupTipsView: show = true", null);
            View view = this.f285493i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "setupTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "setupTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((ImageView) this.f285493i.findViewById(R.id.n90)).setOnClickListener(new q(this));
        } else {
            m2.j("DynamicGrid", "setupTipsView: show = false", null);
            View view2 = this.f285493i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "setupTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "setupTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("setupTipsView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
    }
}
