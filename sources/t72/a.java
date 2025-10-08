package t72;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.StrokeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import qb2.fd;
import qb2.id;

/* loaded from: classes2.dex */
public final class a extends wo.n {

    /* renamed from: d, reason: collision with root package name */
    public final View f361992d;

    /* renamed from: e, reason: collision with root package name */
    public final StrokeTextView f361993e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f361994f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f361995g;

    /* renamed from: h, reason: collision with root package name */
    public final View f361996h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f361992d = itemView;
        View viewFindViewById = itemView.findViewById(R.id.f40213b25);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f361993e = (StrokeTextView) viewFindViewById;
        this.f361994f = (WeImageView) itemView.findViewById(R.id.sid);
        this.f361995g = (TextView) itemView.findViewById(R.id.sic);
        this.f361996h = itemView.findViewById(R.id.sib);
    }

    public final void g(fd info) {
        kotlin.jvm.internal.o.g(info, "info");
        f0 f0Var = null;
        id idVar = info instanceof id ? (id) info : null;
        if (idVar == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) a20.f118939a.z().p()).booleanValue();
        WeImageView weImageView = this.f361994f;
        TextView textView = this.f361995g;
        if (!zBooleanValue) {
            weImageView.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        View view = this.f361992d;
        Context context = view.getContext();
        if (idVar.n()) {
            Object obj = u3.j.f369215a;
            weImageView.setImageDrawable(u3.e.b(context, R.raw.icons_filled_good));
            weImageView.setIconColor(u3.f.a(context, R.color.Red_100));
            weImageView.setVisibility(0);
            View view2 = this.f361996h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), 0, view.getPaddingBottom());
            Integer numValueOf = Integer.valueOf(((id) info).q());
            if (!(numValueOf.intValue() >= 1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                textView.setText(w2.o(numValueOf.intValue(), false));
                textView.setTextColor(u3.f.a(context, R.color.BW_100_Alpha_0_8));
                textView.setVisibility(0);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        id idVar2 = (id) info;
        if (idVar2.q() < ((Number) ((o32.g) ((oh5.n) a20.f119078j4).getValue()).p()).intValue()) {
            View view3 = this.f361996h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), (int) view.getContext().getResources().getDimension(R.dimen.f36550dv), view.getPaddingBottom());
            return;
        }
        Object obj2 = u3.j.f369215a;
        weImageView.setImageDrawable(u3.e.b(context, R.raw.icons_outlined_star_new));
        weImageView.setIconColor(u3.f.a(context, R.color.BW_100_Alpha_0_5));
        weImageView.setVisibility(0);
        textView.setText(w2.o(idVar2.q(), false));
        textView.setTextColor(u3.f.a(context, R.color.BW_100_Alpha_0_5));
        textView.setVisibility(0);
        View view4 = this.f361996h;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/convert/danmaku/BulletViewHolder", "refreshLikeState", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), 0, view.getPaddingBottom());
    }
}
