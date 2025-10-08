package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class i1 extends t0 {

    /* renamed from: e, reason: collision with root package name */
    public final TextView f130744e;

    /* renamed from: f, reason: collision with root package name */
    public final View f130745f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f130746g;

    /* renamed from: h, reason: collision with root package name */
    public JumpInfo f130747h;

    /* renamed from: i, reason: collision with root package name */
    public final View f130748i;

    /* renamed from: m, reason: collision with root package name */
    public final MMNeat7extView f130749m;

    /* renamed from: n, reason: collision with root package name */
    public final View f130750n;

    /* renamed from: o, reason: collision with root package name */
    public long f130751o;

    /* renamed from: p, reason: collision with root package name */
    public long f130752p;

    /* renamed from: q, reason: collision with root package name */
    public List f130753q;

    /* renamed from: r, reason: collision with root package name */
    public final Drawable f130754r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f130755s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f130756t;

    public i1(View view) {
        super(view);
        this.f130756t = false;
        this.f130744e = (TextView) view.findViewById(R.id.m6w);
        View viewFindViewById = view.findViewById(R.id.cmc);
        this.f130745f = viewFindViewById;
        this.f130746g = (ImageView) view.findViewById(R.id.cmb);
        viewFindViewById.setOnClickListener(new f1(this));
        Context context = this.f130892d;
        this.f130754r = gk.e(context, R.raw.game_add_icon, is4.a.d(context, R.color.FG_0_CARE));
        this.f130748i = view.findViewById(R.id.kth);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.ktq);
        this.f130749m = mMNeat7extView;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(mMNeat7extView.getContext())));
        View viewFindViewById2 = view.findViewById(R.id.ktb);
        this.f130750n = viewFindViewById2;
        float fQ = is4.a.q(this.f130892d);
        viewFindViewById2.getLayoutParams().height = (int) (viewFindViewById2.getLayoutParams().height * fQ);
        viewFindViewById2.getLayoutParams().width = (int) (viewFindViewById2.getLayoutParams().width * fQ);
        viewFindViewById2.requestLayout();
        viewFindViewById2.setOnClickListener(new g1(this));
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.t0
    public void h(fu2.a aVar, Lbs lbs, int i16, long j16, long j17, List list) {
        this.f130751o = j16;
        this.f130752p = j17;
        this.f130753q = list;
        this.f130747h = aVar.f233640e;
        TextView textView = this.f130744e;
        int i17 = aVar.f233636a;
        if (i17 == 1 || i17 == 3) {
            textView.setText(aVar.f233639d);
        }
        if (this.f130747h != null) {
            this.f130746g.setImageDrawable(this.f130754r);
            View view = this.f130745f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH", "onBindData", "(Lcom/tencent/mm/plugin/game/chatroom/data/ChatRoomInfo;Lcom/tencent/mm/plugin/game/autogen/chatroom/Lbs;IJJLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH", "onBindData", "(Lcom/tencent/mm/plugin/game/chatroom/data/ChatRoomInfo;Lcom/tencent/mm/plugin/game/autogen/chatroom/Lbs;IJJLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f130745f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH", "onBindData", "(Lcom/tencent/mm/plugin/game/chatroom/data/ChatRoomInfo;Lcom/tencent/mm/plugin/game/autogen/chatroom/Lbs;IJJLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH", "onBindData", "(Lcom/tencent/mm/plugin/game/chatroom/data/ChatRoomInfo;Lcom/tencent/mm/plugin/game/autogen/chatroom/Lbs;IJJLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f130755s = i17 == 3;
    }
}
