package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedLikeEvent;
import com.tencent.mm.autogen.events.FinderUninterestEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class kb extends hd {
    public IListener C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(Context context, boolean z16) {
        super(context, z16);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public WxRecyclerAdapter a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new WxRecyclerAdapter(new FinderFriendLikeListDrawerPresenter$getItemConvertFactory$1(this), this.f101040m, false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public androidx.recyclerview.widget.m2 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new hb();
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public void c(tn2.f builder, final FinderItem finderItem, com.tencent.mm.protobuf.g gVar, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(builder, "builder");
        super.c(builder, finderItem, gVar, linkedList);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FeedLikeEvent> iListener = new IListener<FeedLikeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderFriendLikeListDrawerPresenter$onAttach$1
            {
                this.__eventId = -213301995;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedLikeEvent event = (FeedLikeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderItem finderItem2 = finderItem;
                if (finderItem2 == null) {
                    return true;
                }
                ah0.v.V(new jb(this, finderItem2));
                return true;
            }
        };
        this.C = iListener;
        iListener.alive();
        cl2.e eVar = cl2.h.f24681b;
        eVar.a().getClass();
        eVar.a().a();
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public void d(Context context, FrameLayout headerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewFindViewById = headerLayout.findViewById(R.id.d4y);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFriendLikeListDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFriendLikeListDrawerPresenter", "doExtraTitleChange", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        headerLayout.findViewById(R.id.d4y).setOnClickListener(new gb(context));
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public void g(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public int getScene() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public RecyclerView.LayoutManager h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new LinearLayoutManager(context, 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd
    public c75.s j() {
        return new FinderFriendLikeListDrawerPresenter$getItemConvertFactory$1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd
    public void l() throws Resources.NotFoundException {
        FinderObject feedObject;
        tn2.f fVar = this.f101043p;
        if (fVar != null) {
            TextView textViewH = fVar.h();
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            pp2.p5 p5Var = new pp2.p5();
            FinderItem finderItem = this.f101036f;
            p5Var.f329543b = finderItem != null ? finderItem.getFeedObject() : null;
            p5Var.f329544c = this.f101046s;
            p5Var.f329546e = this.f101047t;
            int objectType = 0;
            p5Var.f329545d = false;
            dl2.c0 c0Var = dl2.c0.f214813a;
            FinderItem finderItem2 = this.f101036f;
            if (finderItem2 != null && (feedObject = finderItem2.getFeedObject()) != null) {
                objectType = feedObject.getObjectType();
            }
            p5Var.f329542a = c0Var.e(objectType);
            ((jk2.m0) w5Var).ma(textViewH, p5Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.hd, com.tencent.mm.plugin.finder.feed.h10
    public void onDetach() {
        if (!this.f101050w) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        ArrayList arrayList = this.f101040m;
        ArrayList<sf2.e1> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((sf2.e1) obj).f355321d.getInteger(4) == 1) {
                arrayList2.add(obj);
            }
        }
        for (sf2.e1 e1Var : arrayList2) {
            FinderUninterestEvent finderUninterestEvent = new FinderUninterestEvent();
            String string = e1Var.f355321d.getString(5);
            dl.od odVar = finderUninterestEvent.f51681g;
            odVar.f213761a = string;
            odVar.getClass();
            finderUninterestEvent.e();
        }
        super.onDetach();
        cl2.h.f24681b.a().getClass();
        IListener iListener = this.C;
        if (iListener != null) {
            iListener.dead();
        }
    }
}
