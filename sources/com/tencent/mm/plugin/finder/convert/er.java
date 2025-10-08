package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class er extends ri {

    /* renamed from: q */
    public final BaseFinderFeedLoader f97721q;

    /* renamed from: r */
    public final String f97722r;

    /* renamed from: s */
    public final boolean f97723s;

    /* renamed from: t */
    public final uo2.a f97724t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er(BaseFinderFeedLoader baseFinderFeedLoader, String username, boolean z16, uo2.a atFeedState) {
        super(R.layout.ak3, null, 0, null, null, 30, null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(atFeedState, "atFeedState");
        this.f97721q = baseFinderFeedLoader;
        this.f97722r = username;
        this.f97723s = z16;
        this.f97724t = atFeedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        int i18;
        String nickName;
        String description;
        int i19;
        int i26;
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = holder.itemView.findViewById(R.id.egy);
        WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.egz);
        View viewFindViewById2 = holder.itemView.findViewById(R.id.eh0);
        View viewFindViewById3 = holder.itemView.findViewById(R.id.h86);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileAtGridConvert", "onBindViewHolder  " + item.getFeedObject().getMentionListSelected(), null);
        byte b16 = list == null || list.isEmpty();
        uo2.a aVar = this.f97724t;
        if (b16 == false) {
            for (Object obj : list) {
                if ((obj instanceof oh5.l) && ((Number) ((oh5.l) obj).f319907d).intValue() == 23) {
                    if (aVar.f374638a) {
                        return;
                    }
                    if (item.getFeedObject().getMentionListSelected() == 2) {
                        if (viewFindViewById3 == null) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    if (viewFindViewById3 == null) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
            }
        }
        if (aVar.f374638a) {
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new cr(item, this, weImageView, viewFindViewById2));
                if (viewFindViewById2 == null) {
                    i19 = 0;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    i19 = 0;
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                i26 = 2;
                y(item.getFeedObject().getMentionListSelected() == 2 ? true : i19 == true ? 1 : 0, weImageView, viewFindViewById2);
            } else {
                i19 = 0;
                i26 = 2;
            }
            if (viewFindViewById3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(i19)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i18 = i26;
        } else {
            if (viewFindViewById2 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new dr(this, holder, item));
            }
            i18 = 2;
            if (item.getFeedObject().getMentionListSelected() == 2) {
                if (viewFindViewById3 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (viewFindViewById3 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        q04 q04Var = (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) holder.n(R.id.egw);
        int integer = q04Var.getInteger(i18);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (integer == 4) {
            oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            fj0.d dVarE = p1Var.e();
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(l1Var, imageView, p1Var.h(oe2.o1.f319025d));
        } else {
            fj0.d dVarE2 = p1Var.e();
            oe2.l1 l1Var2 = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarE2.c(l1Var2, imageView, p1Var.h(oe2.o1.f319025d));
        }
        View viewN = holder.n(R.id.egy);
        if (viewN != null) {
            FinderItem feedObject = item.getFeedObject();
            String str = "";
            if (feedObject == null || (nickName = feedObject.getNickName()) == null) {
                nickName = "";
            }
            viewN.setTag(R.id.e79, nickName);
            FinderItem feedObject2 = item.getFeedObject();
            if (feedObject2 != null && (description = feedObject2.getDescription()) != null) {
                str = description;
            }
            viewN.setTag(R.id.e5o, str);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void y(boolean z16, WeImageView weImageView, View view) {
        if (weImageView != null) {
            if (z16) {
                weImageView.setImageResource(R.raw.icons_outlined_done);
                if (view != null) {
                    view.setBackgroundResource(R.drawable.vw);
                    return;
                }
                return;
            }
            weImageView.setImageDrawable(null);
            if (view != null) {
                view.setBackgroundResource(R.drawable.vx);
            }
        }
    }
}
