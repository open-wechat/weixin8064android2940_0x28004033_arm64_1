package dg2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import md2.j4;
import mz.m;
import nz.r;
import oh5.n;
import s65.a1;
import wq4.jp1;
import x52.nl;
import yc2.r1;

/* loaded from: classes2.dex */
public class k extends w32.f {

    /* renamed from: m, reason: collision with root package name */
    public final int f211146m;

    /* renamed from: n, reason: collision with root package name */
    public final int f211147n;

    /* renamed from: o, reason: collision with root package name */
    public final x0 f211148o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, float f16, boolean z16, boolean z17, Context baseContext, float f17, int i17) {
        super(f16, z16, z17, f17, new f(baseContext, i16));
        o.g(baseContext, "baseContext");
        this.f211146m = i16;
        this.f211147n = i17;
        this.f211148o = y0.b();
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws NumberFormatException {
        TextView textView;
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.q(holder, item, i16, i17, z16, list);
        r(holder, item);
        ((v4) ((s00.x0) n0.c(s00.x0.class))).getClass();
        if (((Number) ((o32.g) ((n) nl.f420518o3).getValue()).p()).intValue() == 1) {
            String strT = v.t(item.getFeedObject().field_id);
            m2.j("NearbyLiveViewCallback", "#bindActivityIcon feedId=".concat(strT), null);
            ImageView imageView = (ImageView) holder.n(R.id.hmm);
            if (imageView == null) {
                m2.j("NearbyLiveViewCallback", "#bindActivityIcon feedId=" + strT + " iconView is null!", null);
            } else {
                Object tag = imageView.getTag(R.id.fuo);
                if (tag instanceof q2) {
                    o2.a((q2) tag, null, 1, null);
                }
                View itemView = holder.itemView;
                o.f(itemView, "itemView");
                a1.h(itemView, new g(imageView));
                imageView.setTag(R.id.fuo, kotlinx.coroutines.l.d(this.f211148o, null, null, new h(holder, item, imageView, null), 3, null));
            }
        }
        TextView textView2 = (TextView) holder.n(R.id.fuv);
        if (textView2 == null || (textView = (TextView) holder.n(R.id.f43812pg0)) == null) {
            return;
        }
        textView.setImportantForAccessibility(2);
        textView2.setContentDescription(holder.itemView.getContext().getString(R.string.efq, textView2.getText().toString(), textView.getText().toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r(s0 holder, BaseFinderFeed item) {
        Object[] objArr;
        int i16;
        int i17;
        boolean z16;
        int i18;
        LinkedList list;
        Integer num;
        String str;
        FinderCollapsibleTextView finderCollapsibleTextView;
        ViewGroup viewGroup;
        k kVar;
        int i19;
        boolean z17;
        FinderCollapsibleTextView finderCollapsibleTextView2;
        Object[] objArr2;
        View view;
        FinderCollapsibleTextView finderCollapsibleTextView3;
        o.g(holder, "holder");
        o.g(item, "item");
        ViewGroup viewGroup2 = (ViewGroup) holder.itemView.findViewById(R.id.k69);
        View viewN = holder.n(R.id.ffb);
        View viewN2 = holder.n(R.id.tqu);
        TextView textView = (TextView) holder.n(R.id.ll9);
        FinderCollapsibleTextView finderCollapsibleTextView4 = (FinderCollapsibleTextView) holder.n(R.id.sip);
        View viewN3 = holder.n(R.id.sio);
        TextView textView2 = (TextView) holder.n(R.id.f43812pg0);
        jp1 liveInfo = item.getFeedObject().getLiveInfo();
        boolean z18 = liveInfo != null && liveInfo.getInteger(2) == 1;
        boolean z19 = this.f388796g;
        Context context = holder.f20431e;
        if (z18) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            i17 = 0;
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j4 j4Var = j4.f304079a;
            o.f(context, "getContext(...)");
            FinderObject feedObject = item.getFeedObject().getFeedObject();
            View itemView = holder.itemView;
            o.f(itemView, "itemView");
            boolean zJ = j4Var.J(context, feedObject, itemView);
            if (!zJ) {
                String recommendReason = item.getFeedObject().getFeedObject().getRecommendReason();
                if (recommendReason == null) {
                    recommendReason = "";
                }
                textView.setText(recommendReason);
            }
            CharSequence text = textView.getText();
            if (text == null || text.length() == 0) {
                if (viewN2 == null) {
                    finderCollapsibleTextView3 = finderCollapsibleTextView4;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    finderCollapsibleTextView3 = finderCollapsibleTextView4;
                    ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                kVar = this;
                finderCollapsibleTextView2 = finderCollapsibleTextView3;
                i19 = 8;
                viewGroup = viewGroup2;
                objArr2 = 0;
            } else {
                if (viewN2 == null) {
                    str = "";
                    finderCollapsibleTextView = finderCollapsibleTextView4;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    str = "";
                    finderCollapsibleTextView = finderCollapsibleTextView4;
                    ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                String recommendReason2 = item.getFeedObject().getFeedObject().getRecommendReason();
                if (recommendReason2 == null) {
                    recommendReason2 = str;
                }
                viewGroup = viewGroup2;
                viewGroup.setTag(R.id.e6t, recommendReason2);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (zJ) {
                    lf0.g gVar = new lf0.g();
                    gVar.h("friend_like_cnt", String.valueOf(item.getFeedObject().getLikeList().size()));
                    String string = gVar.toString();
                    o.f(string, "toString(...)");
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity != null) {
                        kVar = this;
                        i19 = 8;
                        textView.setOnClickListener(new i(kVar, string, ((d2) ((pa) n0.c(pa.class))).hc(activity, new j(kVar, string)), item));
                    } else {
                        kVar = this;
                        i19 = 8;
                    }
                    z3 z3Var = z3.f97244a;
                    String strValueOf = String.valueOf(kVar.f211146m);
                    ((m) ((r) n0.c(r.class))).getClass();
                    String strC = fx1.b.c();
                    r1 r1Var = r1.f434423e;
                    z3Var.a(strValueOf, "", strC, "square_card_friend_like_word", string);
                    z17 = false;
                } else {
                    kVar = this;
                    i19 = 8;
                    z17 = false;
                    textView.setOnClickListener(null);
                }
                finderCollapsibleTextView2 = finderCollapsibleTextView;
                objArr2 = z17;
            }
            if (finderCollapsibleTextView2 != null) {
                finderCollapsibleTextView2.setTextSize(12.0f);
            }
            if (finderCollapsibleTextView2 != null) {
                finderCollapsibleTextView2.setTextColor(context.getResources().getColor(R.color.f36083u6));
            }
            if (finderCollapsibleTextView2 != null) {
                finderCollapsibleTextView2.setText(item.getFeedObject().getFeedObject().getInner_recommend_reason());
            }
            if (finderCollapsibleTextView2 == null) {
                view = viewN3;
                i16 = 1;
            } else {
                i16 = 1;
                finderCollapsibleTextView2.setLimitLine(1);
                view = viewN3;
            }
            if (view == null) {
                i18 = i19;
            } else {
                String inner_recommend_reason = item.getFeedObject().getFeedObject().getInner_recommend_reason();
                int i26 = ((inner_recommend_reason == null || inner_recommend_reason.length() == 0) ? i16 : 0) == 0 ? 0 : i19;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(Integer.valueOf(i26));
                Collections.reverse(arrayList6);
                ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList6.get(0)).intValue());
                View view2 = view;
                i18 = i19;
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            StringBuilder sb6 = new StringBuilder("bindLive: bottomExtraInfo=");
            int i27 = kVar.f211147n;
            sb6.append(i27);
            sb6.append(", isLocalCityPage=");
            z16 = z19;
            sb6.append(z16);
            m2.j("NearbyFinderSquareLiveF.NearbyLiveViewCallback", sb6.toString(), objArr2);
            if (z16 || i27 != i16) {
                jp1 liveInfo2 = item.getFeedObject().getLiveInfo();
                int integer = liveInfo2 != null ? liveInfo2.getInteger(10) : 0;
                jp1 liveInfo3 = item.getFeedObject().getLiveInfo();
                String string2 = liveInfo3 != null ? liveInfo3.getString(46) : objArr2;
                m2.j("NearbyFinderSquareLiveF.NearbyLiveViewCallback", "participantCountString: " + string2 + " participantCount: " + integer, objArr2);
                if (((string2 == null || string2.length() == 0) ? i16 : 0) != 0 && integer > 0) {
                    string2 = String.valueOf(w2.f(integer));
                }
                if (((string2 == null || string2.length() == 0) ? i16 : 0) == 0) {
                    textView2.setText(string2);
                    textView2.setVisibility(0);
                    viewGroup.setTag(R.id.e6s, textView2.getText());
                    objArr = objArr2;
                } else {
                    textView2.setVisibility(i18);
                    objArr = objArr2;
                }
            } else {
                textView2.setVisibility(i18);
                objArr = objArr2;
            }
        } else {
            objArr = null;
            i16 = 1;
            i17 = 0;
            z16 = z19;
            i18 = 8;
        }
        if (z16 || !((r00.i) ((ac.e) n0.c(ac.e.class))).fa()) {
            ((TextView) holder.n(R.id.ebv)).setVisibility(i18);
        } else {
            o(holder, item);
            TextView textView3 = (TextView) holder.n(R.id.ebv);
            if (textView3 != null) {
                textView3.setMaxLines(i16);
                textView3.setTextSize(i17, context.getResources().getDimension(R.dimen.f36600f9));
                textView3.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
                sj.c(textView3);
            }
        }
        ((v4) ((s00.x0) n0.c(s00.x0.class))).getClass();
        if ((((Number) ((o32.g) ((n) nl.f420518o3).getValue()).p()).intValue() == i16 ? i16 : i17) != 0) {
            jp1 liveInfo4 = item.getFeedObject().getLiveInfo();
            int iIntValue = (liveInfo4 == null || (list = liveInfo4.getList(33)) == null || (num = (Integer) ph5.n0.Y(list, i17)) == null) ? i17 : num.intValue();
            m2.j("NearbyLiveViewCallback", "#bindIconToActivityImageView activityInfoIcon=" + iIntValue, objArr);
            int i28 = iIntValue != i16 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? i17 : R.drawable.bqk : R.drawable.bqj : R.drawable.bqi : R.drawable.bqh : R.drawable.bqg;
            ImageView imageView = (ImageView) holder.n(R.id.hmm);
            if (imageView != null) {
                if (i28 == 0) {
                    imageView.setVisibility(4);
                } else {
                    imageView.setImageResource(i28);
                    imageView.setVisibility(i17);
                }
            }
        }
    }
}
