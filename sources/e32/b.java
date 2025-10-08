package e32;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.StrokeTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.sm;

/* loaded from: classes2.dex */
public final class b extends wo.n {

    /* renamed from: d, reason: collision with root package name */
    public final View f218137d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f218138e;

    /* renamed from: f, reason: collision with root package name */
    public final StrokeTextView f218139f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f218140g;

    /* renamed from: h, reason: collision with root package name */
    public final StrokeTextView f218141h;

    /* renamed from: i, reason: collision with root package name */
    public final View f218142i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f218137d = itemView;
        this.f218138e = (ImageView) itemView.findViewById(R.id.b1t);
        View viewFindViewById = itemView.findViewById(R.id.f40213b25);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f218139f = (StrokeTextView) viewFindViewById;
        this.f218140g = (WeImageView) itemView.findViewById(R.id.sid);
        this.f218141h = (StrokeTextView) itemView.findViewById(R.id.sic);
        this.f218142i = itemView.findViewById(R.id.sib);
    }

    @Override // wo.n
    public void f() {
        this.f218142i.setOnClickListener(null);
    }

    public final void g(c info) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean zBooleanValue = ((Boolean) a20.f118939a.z().p()).booleanValue();
        WeImageView weImageView = this.f218140g;
        StrokeTextView strokeTextView = this.f218141h;
        if (!zBooleanValue) {
            weImageView.setVisibility(8);
            strokeTextView.setVisibility(8);
            return;
        }
        View view = this.f218137d;
        Context context = view.getContext();
        sm smVar = info.f218146a;
        if (smVar.getInteger(9) == 1) {
            Object obj = u3.j.f369215a;
            weImageView.setImageDrawable(u3.e.b(context, R.raw.icons_filled_good));
            weImageView.setIconColor(u3.f.a(context, R.color.Red_100));
            weImageView.setVisibility(0);
            View view2 = this.f218142i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), 0, view.getPaddingBottom());
            Integer numValueOf = Integer.valueOf(smVar.getInteger(8));
            oh5.f0 f0Var = null;
            if (!(numValueOf.intValue() >= 1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                strokeTextView.setText(w2.o(numValueOf.intValue(), false));
                strokeTextView.setTextColor(-1);
                strokeTextView.setStrokeColor(a3.f181960a.getResources().getColor(R.color.f36074tx));
                strokeTextView.setVisibility(0);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                strokeTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (smVar.getInteger(8) < ((Number) ((o32.g) ((oh5.n) a20.f119078j4).getValue()).p()).intValue() && (smVar.getInteger(8) < 1 || smVar.getInteger(6) != 1)) {
            View view3 = this.f218142i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), (int) view.getContext().getResources().getDimension(R.dimen.f36550dv), view.getPaddingBottom());
            return;
        }
        Drawable drawable = weImageView.getDrawable();
        if (drawable != null) {
            drawable.clearColorFilter();
        }
        weImageView.setIconColor(0);
        Object obj2 = u3.j.f369215a;
        weImageView.setImageDrawable(u3.e.b(context, R.raw.icons_outlined_star_new_0_5));
        weImageView.setVisibility(0);
        strokeTextView.setText(w2.o(smVar.getInteger(8), false));
        strokeTextView.setTextColor(-1);
        strokeTextView.setStrokeColor(a3.f181960a.getResources().getColor(R.color.f36074tx));
        strokeTextView.setVisibility(0);
        View view4 = this.f218142i;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/bullet/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/bullet/FinderBulletInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), 0, view.getPaddingBottom());
    }
}
