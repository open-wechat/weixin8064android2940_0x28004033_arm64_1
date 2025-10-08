package aq0;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MCRoundCornerAnimateView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class n extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f8701d;

    /* renamed from: e, reason: collision with root package name */
    public final MCRoundCornerAnimateView f8702e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f8703f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f8704g;

    /* renamed from: h, reason: collision with root package name */
    public final ProgressBar f8705h;

    /* renamed from: i, reason: collision with root package name */
    public final View f8706i;

    /* renamed from: m, reason: collision with root package name */
    public final View f8707m;

    /* renamed from: n, reason: collision with root package name */
    public final ColorDrawable f8708n;

    /* renamed from: o, reason: collision with root package name */
    public final String f8709o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, View view) throws Resources.NotFoundException {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8701d = view;
        MCRoundCornerAnimateView mCRoundCornerAnimateView = (MCRoundCornerAnimateView) view.findViewById(R.id.rsa);
        this.f8702e = mCRoundCornerAnimateView;
        this.f8703f = (TextView) view.findViewById(R.id.s9u);
        this.f8704g = (ImageView) view.findViewById(R.id.q7y);
        this.f8705h = (ProgressBar) view.findViewById(R.id.d3u);
        this.f8706i = view.findViewById(R.id.q4i);
        this.f8707m = view.findViewById(R.id.s5_);
        this.f8708n = new ColorDrawable(js4.m.a(mCRoundCornerAnimateView.getContext()).getColor(R.color.f36237ad3, null));
        String string = js4.m.a(mCRoundCornerAnimateView.getContext()).getString(R.string.mub);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f8709o = string;
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        dq0.d data = (dq0.d) obj;
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f8707m;
        view.setBackgroundResource(R.drawable.cml);
        view.setSelected(data.f215430c);
        ColorDrawable colorDrawable = this.f8708n;
        MCRoundCornerAnimateView mCRoundCornerAnimateView = this.f8702e;
        mCRoundCornerAnimateView.setBackground(colorDrawable);
        MJMaterialInfo mJMaterialInfo = data.f215428a;
        String str = mJMaterialInfo.f29674b;
        boolean zB = kotlin.jvm.internal.o.b(str, "EMPTY_ANIM_PRESET_ID");
        ProgressBar progressBar = this.f8705h;
        ImageView imageView = this.f8704g;
        TextView textView = this.f8703f;
        if (zB) {
            textView.setText("");
            mCRoundCornerAnimateView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setVisibility(8);
            progressBar.setVisibility(8);
            View view2 = this.f8706i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mCRoundCornerAnimateView.y();
            mCRoundCornerAnimateView.setImageResource(R.drawable.cwq);
            return;
        }
        if (kotlin.jvm.internal.o.b(str, "BUILTIN_ANIM_PRESET_ID")) {
            textView.setText(this.f8709o);
            imageView.setVisibility(8);
            progressBar.setVisibility(8);
            View view3 = this.f8706i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindBuiltin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindBuiltin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mCRoundCornerAnimateView.y();
            mCRoundCornerAnimateView.setImageDrawable(null);
            return;
        }
        lo0.i iVar = lo0.i.f298885d;
        lo0.i iVar2 = data.f215429b;
        if (iVar2 == iVar) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (iVar2 == lo0.i.f298886e) {
            progressBar.setVisibility(0);
            View view4 = this.f8706i;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindNormal", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindNormal", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            progressBar.setVisibility(8);
            View view5 = this.f8706i;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindNormal", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAnimAdapter$Holder", "bindNormal", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        textView.setText("");
        mCRoundCornerAnimateView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        nr0.c cVar = mr0.n.f306312a;
        String str2 = mJMaterialInfo.f29677e;
        kotlin.jvm.internal.o.f(str2, "getPreviewImageURL(...)");
        new nr0.g(new sj0.a(str2), mr0.n.f306312a).c(mCRoundCornerAnimateView);
    }
}
