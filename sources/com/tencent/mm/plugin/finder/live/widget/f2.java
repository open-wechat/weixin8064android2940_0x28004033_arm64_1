package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import wq4.yo1;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f111741a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111742b;

    /* renamed from: c, reason: collision with root package name */
    public final String f111743c;

    /* renamed from: d, reason: collision with root package name */
    public zo1 f111744d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f111745e;

    /* renamed from: f, reason: collision with root package name */
    public final s1 f111746f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.view.w2 f111747g;

    /* renamed from: h, reason: collision with root package name */
    public final View f111748h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f111749i;

    /* renamed from: j, reason: collision with root package name */
    public final View f111750j;

    /* renamed from: k, reason: collision with root package name */
    public final FinderLiveAdGuideWidget$followListener$1 f111751k;

    /* JADX WARN: Type inference failed for: r4v5, types: [com.tencent.mm.plugin.finder.live.widget.FinderLiveAdGuideWidget$followListener$1] */
    public f2(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111741a = context;
        this.f111742b = basePlugin;
        this.f111743c = "FinderLiveAdGuideWidget";
        this.f111745e = new LinkedHashSet();
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        w2Var.f(R.layout.al7);
        w2Var.a();
        w2Var.f125225r = new u1(this);
        w2Var.f125222o = true;
        this.f111747g = w2Var;
        View view = w2Var.f125216f;
        this.f111748h = view.findViewById(R.id.f39755ug);
        this.f111749i = (TextView) view.findViewById(R.id.f39399ki);
        View viewFindViewById = view.findViewById(R.id.f39406kp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = (MaxHeightWxRecyclerView) viewFindViewById;
        s1 s1Var = new s1(this);
        this.f111746f = s1Var;
        maxHeightWxRecyclerView.setAdapter(s1Var);
        maxHeightWxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        maxHeightWxRecyclerView.setMaxHeight(is4.a.b(context, v2helper.EMethodSetSendToNetworkOn));
        this.f111750j = view.findViewById(R.id.f39386k5);
        s65.a1.g(maxHeightWxRecyclerView, new r1(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f111751k = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.widget.FinderLiveAdGuideWidget$followListener$1
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FollowUserEvent event = (FollowUserEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new w1(event, this.f111107d));
                return false;
            }
        };
    }

    public final void a(View view, zo1 zo1Var) {
        if (view == null || zo1Var == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.i_e);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.i_g);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        boolean z16 = zo1Var.getBoolean(4);
        Context context = this.f111741a;
        if (z16) {
            view.setBackground(null);
            weImageView.setVisibility(8);
            textView.setTextColor(view.getContext().getResources().getColor(R.color.FG_2));
            textView.setText(context.getString(R.string.f48108fw4));
            view.setOnClickListener(b2.f111301d);
            return;
        }
        textView.setText(context.getString(R.string.dfd));
        view.setBackground(view.getContext().getResources().getDrawable(R.drawable.a0y));
        weImageView.setVisibility(0);
        textView.setTextColor(view.getContext().getResources().getColor(R.color.f36366ab0));
        view.setOnClickListener(new c2(this, zo1Var));
    }

    public final void b(yo1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        s1 s1Var = this.f111746f;
        s1Var.f113096d.clear();
        LinkedList list = data.getList(0);
        if (list != null) {
            s1Var.f113096d.addAll(list);
        }
        s1Var.notifyDataSetChanged();
        int size = s1Var.f113096d.size();
        View view = this.f111750j;
        if (size > 0) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget", "updateDataList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget", "updateDataList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget", "updateDataList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget", "updateDataList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String string = data.getString(2);
        boolean z16 = string == null || string.length() == 0;
        TextView textView = this.f111749i;
        if (z16) {
            if (textView == null) {
                return;
            }
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d2e));
        } else {
            if (textView == null) {
                return;
            }
            textView.setText(data.getString(2));
        }
    }
}
