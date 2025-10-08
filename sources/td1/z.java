package td1;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class z extends a {

    /* renamed from: p */
    public static final wt0.r f363677p = new wt0.n0();

    /* renamed from: e */
    public final RelativeLayout f363678e;

    /* renamed from: f */
    public final ImageView f363679f;

    /* renamed from: g */
    public final ImageView f363680g;

    /* renamed from: h */
    public final ViewGroup f363681h;

    /* renamed from: i */
    public final TextView f363682i;

    /* renamed from: m */
    public final TextView f363683m;

    /* renamed from: n */
    public final ImageView f363684n;

    /* renamed from: o */
    public final ImageView f363685o;

    public z(View view) {
        super(view);
        this.f363678e = (RelativeLayout) view.findViewById(R.id.h68);
        this.f363679f = (ImageView) view.findViewById(R.id.h5n);
        this.f363680g = (ImageView) view.findViewById(R.id.h62);
        this.f363681h = (ViewGroup) view.findViewById(R.id.h75);
        this.f363682i = (TextView) view.findViewById(R.id.obc);
        this.f363683m = (TextView) view.findViewById(R.id.o2y);
        this.f363684n = (ImageView) view.findViewById(R.id.nhu);
        this.f363685o = (ImageView) view.findViewById(R.id.h_2);
    }

    @Override // td1.a
    public void h(View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        i();
        ImageView imageView = this.f363679f;
        imageView.setColorFilter((ColorFilter) null);
        View view = this.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder", "onBind", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder", "onBind", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f363682i;
        textView.setVisibility(0);
        LocalUsageInfo localUsageInfo = this.f363625d.f363664a;
        wt0.r rVar = f363677p;
        TextView textView2 = this.f363683m;
        if (localUsageInfo == null) {
            wt0.d0.f417016a.b(imageView, "", wt0.a.h(), rVar);
            textView2.setVisibility(8);
            textView.setText("");
            m2.e("MicroMsg.AppBrandItemHolder", "item info is null!", null);
            return;
        }
        if (!x8.K0(localUsageInfo.f71960m)) {
            textView.setText(this.f363625d.f363664a.f71960m);
            textView.setVisibility(0);
        } else if (!x8.K0(this.f363625d.f363664a.f71958h)) {
            textView.setText(this.f363625d.f363664a.f71958h);
            textView.setVisibility(0);
        } else if (x8.K0(this.f363625d.f363664a.f71954d)) {
            textView.setVisibility(0);
            textView.setText("");
        } else {
            LocalUsageInfo localUsageInfo2 = this.f363625d.f363664a;
            m2.s("MicroMsg.AppBrandItemHolder", "[onBindCustomViewHolder] nickname is null! username:%s appId:%s", localUsageInfo2.f71954d, localUsageInfo2.f71955e);
            textView.setVisibility(0);
            textView.setText(this.f363625d.f363664a.f71954d);
        }
        LocalUsageInfo localUsageInfo3 = this.f363625d.f363664a;
        m2.j("MicroMsg.AppBrandItemHolder", "ccf-log [onBindViewHolder] name=%s iconUrl=%s", localUsageInfo3.f71958h, localUsageInfo3.f71961n);
        if (x8.K0(this.f363625d.f363664a.f71961n)) {
            imageView.setImageDrawable(wt0.a.h());
        } else {
            wt0.d0.f417016a.b(imageView, this.f363625d.f363664a.f71961n, wt0.a.h(), rVar);
        }
        yr.k kVar = (yr.k) bv4.n0.c(yr.k.class);
        textView2.setVisibility(8);
        ImageView imageView2 = this.f363685o;
        imageView2.setVisibility(8);
        if (x8.K0(this.f363625d.f363664a.f71967t)) {
            int i16 = this.f363625d.f363664a.f71956f;
            ((com.tencent.mm.feature.appbrand.support.e0) kVar).getClass();
            if (!x8.K0(com.tencent.mm.plugin.appbrand.appcache.p.a(i16))) {
                textView2.setVisibility(0);
                textView2.setText(com.tencent.mm.plugin.appbrand.appcache.p.a(this.f363625d.f363664a.f71956f));
            } else if (this.f363625d.f363664a.f71965r) {
                imageView2.setVisibility(0);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                Paint paint = shapeDrawable.getPaint();
                m2.j("MicroMsg.MultiTaskViewBgParticleColorConfig", "getColorConfig " + oj.C(), null);
                paint.setColor((oj.C() ? k93.d.f287830f : k93.d.f287831g).f287835d);
                imageView2.setBackground(shapeDrawable);
                imageView2.setImageResource(R.raw.app_brand_destop_view_third_party_running_flag);
            }
        } else {
            textView2.setVisibility(0);
            textView2.setText(this.f363625d.f363664a.f71967t);
        }
        this.itemView.setTag(R.id.cvq, new o55.r(j(), this.itemView));
        this.itemView.setOnClickListener(onClickListener);
        if (onLongClickListener == null) {
            this.itemView.setHapticFeedbackEnabled(false);
        } else {
            this.itemView.setOnLongClickListener(onLongClickListener);
        }
        View view2 = this.itemView;
        Object[] objArr = new Object[2];
        objArr[0] = textView.getText().toString();
        objArr[1] = textView2.getVisibility() == 0 ? textView2.getText().toString() : "";
        view2.setContentDescription(String.format("%s,%s", objArr));
    }

    public final void i() {
        int iF = (int) (is4.a.f(r0, R.dimen.md) * com.tencent.mm.plugin.appbrand.widget.recent.y.c(j()));
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Context contextJ = j();
        layoutParams.width = contextJ == null ? 0 : (int) (is4.a.f(contextJ, R.dimen.mh) * k.a(contextJ));
        RelativeLayout relativeLayout = this.f363678e;
        relativeLayout.getLayoutParams().width = iF;
        relativeLayout.getLayoutParams().height = iF;
        ImageView imageView = this.f363679f;
        imageView.getLayoutParams().width = -1;
        imageView.getLayoutParams().height = -1;
    }

    public final Context j() {
        return this.itemView.getContext();
    }
}
