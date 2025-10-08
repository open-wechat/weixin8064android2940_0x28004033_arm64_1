package hp2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;
import wq4.bb2;
import wq4.q04;
import wq4.q51;
import wq4.u72;

/* loaded from: classes2.dex */
public final class t extends e {

    /* renamed from: p */
    public View f264264p;

    /* renamed from: q */
    public ImageView f264265q;

    /* renamed from: r */
    public View f264266r;

    /* renamed from: s */
    public ArrayList f264267s;

    /* renamed from: t */
    public ArrayList f264268t;

    /* renamed from: u */
    public final ArrayList f264269u;

    /* renamed from: v */
    public ArrayList f264270v;

    /* renamed from: w */
    public final ArrayList f264271w;

    /* renamed from: x */
    public ArrayList f264272x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context activity, int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f264269u = new ArrayList();
        this.f264271w = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0086  */
    @Override // hp2.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hp2.q0 a() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.t.a():hp2.q0");
    }

    @Override // hp2.n
    public View b() {
        Context context = this.f264162d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View viewInflate = ((Activity) context).getLayoutInflater().inflate(R.layout.b5q, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f264264p = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.o78);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f264265q = (ImageView) viewFindViewById;
        View view = this.f264264p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.lzf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f264266r = viewFindViewById2;
        View view2 = this.f264264p;
        if (view2 != null) {
            return view2;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    @Override // hp2.e
    public boolean c() {
        ArrayList<String> arrayList = this.f264267s;
        if (arrayList == null) {
            return true;
        }
        for (String str : arrayList) {
            if (TextUtils.isEmpty(str) || !w6.k(str)) {
                m2.j("Finder.PostVideoWidget", "image widget file:" + str + " lost!", null);
                return false;
            }
        }
        return true;
    }

    @Override // hp2.e
    public void d() {
        i();
        this.f264267s = null;
        this.f264268t = null;
        this.f264269u.clear();
        this.f264164f = null;
        this.f264270v = null;
        this.f264271w.clear();
        this.f264272x = null;
    }

    @Override // hp2.e
    public List e(boolean z16) {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = this.f264267s;
        if (arrayList != null) {
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                linkedList.add(m(i16, (String) obj));
                i16 = i17;
            }
        }
        return linkedList;
    }

    @Override // hp2.e
    public oh5.l g() {
        View view = this.f264264p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(view.getWidth());
        View view2 = this.f264264p;
        if (view2 != null) {
            return new oh5.l(numValueOf, Integer.valueOf(view2.getHeight()));
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    @Override // hp2.e
    public void k() {
        q04 q04Var;
        oh5.f0 f0Var = null;
        m2.j("PostMediaWidget", "refresh thumbLocalUrl", null);
        if (f().k() != null && !x8.L0(f().m())) {
            LinkedList linkedListM = f().m();
            if (linkedListM != null && (q04Var = (q04) ph5.n0.X(linkedListM)) != null) {
                h(q04Var);
            }
            ImageView imageView = this.f264265q;
            if (imageView != null) {
                imageView.setOnClickListener(new p(this));
                return;
            } else {
                kotlin.jvm.internal.o.o("thumbIv");
                throw null;
            }
        }
        Bundle bundle = this.f264163e;
        this.f264267s = bundle != null ? bundle.getStringArrayList("image_file_list") : null;
        Bundle bundle2 = this.f264163e;
        this.f264268t = bundle2 != null ? bundle2.getIntegerArrayList("image_quality_list") : null;
        this.f264164f = im2.e0.f270956a.i(this.f264163e);
        Bundle bundle3 = this.f264163e;
        this.f264270v = bundle3 != null ? bundle3.getStringArrayList("half_image_file_list") : null;
        Bundle bundle4 = this.f264163e;
        this.f264272x = bundle4 != null ? bundle4.getParcelableArrayList("HALF_RECT_LIST") : null;
        if (this.f264164f == null) {
            Bundle bundle5 = this.f264163e;
            String string = bundle5 != null ? bundle5.getString("ORIGIN_BGM_URL") : null;
            Bundle bundle6 = this.f264163e;
            String string2 = bundle6 != null ? bundle6.getString("ORIGIN_MUSIC_PATH") : null;
            if (string == null || string.length() == 0) {
                string = rj.w.a(string2, true);
            }
            if (!(string == null || string.length() == 0)) {
                bb2 bb2Var = new bb2();
                bb2Var.set(5, string);
                this.f264164f = bb2Var;
            }
        }
        ArrayList arrayList = this.f264267s;
        if (arrayList != null) {
        }
        Bundle bundle7 = this.f264163e;
        ArrayList<String> stringArrayList = bundle7 != null ? bundle7.getStringArrayList("image_thumb_list") : null;
        ArrayList arrayList2 = this.f264267s;
        if (!(arrayList2 == null || arrayList2.isEmpty())) {
            ((t0) t0.f344539d).h(new s(this, stringArrayList), "Finder_Post_Create_Image_Thumb");
        }
        View view = this.f264264p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ImageIndicatorView imageIndicatorView = (ImageIndicatorView) view.findViewById(R.id.h9l);
        if (imageIndicatorView != null) {
            imageIndicatorView.setVisibility(0);
        }
        ArrayList arrayList3 = this.f264267s;
        if (arrayList3 != null) {
            if (!(arrayList3.size() > 0)) {
                arrayList3 = null;
            }
            if (arrayList3 != null && imageIndicatorView != null) {
                imageIndicatorView.f160785e = arrayList3.size();
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var != null || imageIndicatorView == null) {
            return;
        }
        imageIndicatorView.setVisibility(8);
    }

    @Override // hp2.e
    public void l(Bitmap thumb) {
        View rootView;
        kotlin.jvm.internal.o.g(thumb, "thumb");
        im2.e0 e0Var = im2.e0.f270956a;
        float f16 = 1.0f;
        float height = (thumb.getHeight() * 1.0f) / thumb.getWidth();
        if (height > 1.3333334f) {
            f16 = 1.3333334f;
        } else if (height >= 1.0f) {
            f16 = height;
        }
        Integer numValueOf = Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal());
        int i16 = im2.e0.f270962g;
        Integer numValueOf2 = Integer.valueOf(i16);
        Integer numValueOf3 = Integer.valueOf((int) (i16 * f16));
        this.f264165g = thumb.getWidth();
        this.f264166h = thumb.getHeight();
        m2.j("Finder.PostImageWidget", "[showThumb] thumbWidth:" + this.f264165g + " thumbHeight:" + this.f264166h, null);
        int iIntValue = numValueOf2.intValue();
        int iIntValue2 = numValueOf3.intValue();
        ImageView imageView = this.f264265q;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView.getLayoutParams().width = iIntValue;
        ImageView imageView2 = this.f264265q;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView2.getLayoutParams().height = iIntValue2;
        View view = this.f264264p;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ((LinearLayout) view.findViewById(R.id.h9m)).getLayoutParams().width = iIntValue;
        View view2 = this.f264264p;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ((ImageIndicatorView) view2.findViewById(R.id.h9l)).getLayoutParams().width = iIntValue;
        View view3 = this.f264264p;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ViewParent parent = view3.getParent();
        LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
        TextView textView = (linearLayout == null || (rootView = linearLayout.getRootView()) == null) ? null : (TextView) rootView.findViewById(R.id.l0t);
        ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (textView != null) {
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
        }
        if (layoutParams2 != null) {
            View view4 = this.f264264p;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            layoutParams2.topMargin = (int) view4.getResources().getDimension(R.dimen.d1);
        }
        View view5 = this.f264264p;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view5.findViewById(R.id.gyw);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostImageWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/widget/post/PostImageWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams2);
        }
        ImageView imageView3 = this.f264265q;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView3.setScaleType(ImageView.ScaleType.values()[numValueOf.intValue()]);
        ImageView imageView4 = this.f264265q;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView4.requestLayout();
        ImageView imageView5 = this.f264265q;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView5.setImageBitmap(thumb);
        ImageView imageView6 = this.f264265q;
        if (imageView6 != null) {
            imageView6.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
    }

    public final q04 m(int i16, String str) throws Throwable {
        Integer num;
        im2.e0 e0Var = im2.e0.f270956a;
        Object obj = this.f264269u.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        q04 q04VarE = e0Var.e(str, (String) obj);
        u72 u72Var = new u72();
        ArrayList arrayList = this.f264268t;
        if (arrayList != null && (num = (Integer) ph5.n0.Y(arrayList, i16)) != null) {
            int iIntValue = num.intValue();
            u72Var.set(4, Float.valueOf(iIntValue));
            m2.j("Finder.PostImageWidget", "codec_info hdimg_score:" + iIntValue, null);
        }
        q04VarE.set(22, u72Var);
        ArrayList arrayList2 = this.f264270v;
        String str2 = arrayList2 != null ? (String) ph5.n0.Y(arrayList2, i16) : null;
        String str3 = (String) ph5.n0.Y(this.f264271w, i16);
        ArrayList arrayList3 = this.f264272x;
        Rect rect = arrayList3 != null ? (Rect) ph5.n0.Y(arrayList3, i16) : null;
        if (str2 != null && str3 != null && rect != null) {
            q51 q51Var = new q51();
            q51Var.set(0, Float.valueOf(rect.left));
            q51Var.set(1, Float.valueOf(rect.top));
            q51Var.set(2, Float.valueOf(rect.right));
            q51Var.set(3, Float.valueOf(rect.bottom));
            q04VarE.set(34, q51Var);
        }
        q04VarE.set(59, Long.valueOf(f().f264203d));
        return q04VarE;
    }

    @Override // hp2.n
    public void onDestroy() {
    }
}
