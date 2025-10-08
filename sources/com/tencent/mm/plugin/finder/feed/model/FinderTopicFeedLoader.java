package com.tencent.mm.plugin.finder.feed.model;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.feed.ui.bl;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import wq4.a72;
import wq4.al2;
import wq4.hm2;
import wq4.vb5;
import wq4.vr2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/b9", "com/tencent/mm/plugin/finder/feed/model/c9", "com/tencent/mm/plugin/finder/feed/model/d9", "com/tencent/mm/plugin/finder/feed/model/e9", "com/tencent/mm/plugin/finder/feed/model/f9", "com/tencent/mm/plugin/finder/feed/model/g9", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderTopicFeedLoader extends BaseFinderFeedLoader {
    public static final /* synthetic */ int B = 0;
    public di5.a A;

    /* renamed from: d */
    public final int f101797d;

    /* renamed from: e */
    public final String f101798e;

    /* renamed from: f */
    public final String f101799f;

    /* renamed from: g */
    public int f101800g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f101801h;

    /* renamed from: i */
    public final b9 f101802i;

    /* renamed from: m */
    public a72 f101803m;

    /* renamed from: n */
    public Long f101804n;

    /* renamed from: o */
    public final String f101805o;

    /* renamed from: p */
    public hm2 f101806p;

    /* renamed from: q */
    public boolean f101807q;

    /* renamed from: r */
    public String f101808r;

    /* renamed from: s */
    public long f101809s;

    /* renamed from: t */
    public String f101810t;

    /* renamed from: u */
    public int f101811u;

    /* renamed from: v */
    public int f101812v;

    /* renamed from: w */
    public boolean f101813w;

    /* renamed from: x */
    public boolean f101814x;

    /* renamed from: y */
    public final to2.d2 f101815y;

    /* renamed from: z */
    public final ConcurrentLinkedQueue f101816z;

    /* JADX WARN: Illegal instructions before constructor call */
    public FinderTopicFeedLoader(int i16, String topic, al2 al2Var, String str, int i17, int i18, kotlin.jvm.internal.i iVar) {
        al2Var = (i18 & 4) != 0 ? null : al2Var;
        str = (i18 & 8) != 0 ? null : str;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(topic, "topic");
        super(al2Var);
        this.f101797d = i16;
        this.f101798e = topic;
        this.f101799f = str;
        this.f101800g = i17;
        this.f101802i = new b9(this);
        this.f101805o = "";
        this.f101808r = "";
        this.f101810t = "";
        this.f101812v = -1;
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.d2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f101815y = (to2.d2) c1VarA;
        this.f101816z = new ConcurrentLinkedQueue();
    }

    public final com.tencent.mm.protobuf.g c(String str) {
        return str == null || str.length() == 0 ? getLastBuffer() : this.f101801h;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101802i;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new j9(this);
    }

    public void d(int i16, vb5 vb5Var) {
        String string;
        LinkedList list;
        vr2 vr2Var;
        LinkedList list2;
        vr2 vr2Var2;
        if (this.f101807q) {
            com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "already load more,return", null);
            return;
        }
        this.f101807q = true;
        com.tencent.mm.protobuf.g gVarC = c((vb5Var == null || (list2 = vb5Var.getList(0)) == null || (vr2Var2 = (vr2) list2.get(0)) == null) ? null : vr2Var2.getString(0));
        String f113903f = getF116508d();
        StringBuilder sb6 = new StringBuilder("requestLoadMore tag: ");
        if (vb5Var == null || (list = vb5Var.getList(0)) == null || (vr2Var = (vr2) list.get(0)) == null || (string = vr2Var.getString(0)) == null) {
            string = "null";
        }
        sb6.append(string);
        sb6.append("  topic:");
        sb6.append(this.f101798e);
        sb6.append(" innerTabType:");
        sb6.append(this.f101811u);
        com.tencent.mm.sdk.platformtools.m2.j(f113903f, sb6.toString(), null);
        d9 d9Var = new d9(new n9(this.f101797d, this.f101798e, this.f101808r, this.f101809s, this.f101810t, this.f101811u, this.f101803m, this.f101804n, gVarC, this.f101806p, this.f101805o, i16, vb5Var, -1, getContextObj(), this.f101799f, 0L, null, this.f101800g, null, 720896, null));
        com.tencent.mm.sdk.platformtools.m2.j(d9Var.f102001a, d9Var.toString(), null);
        BaseFeedLoader.request$default(this, d9Var, null, 2, null);
        this.f101816z.add(d9Var);
    }

    public final void e(int i16, vb5 vb5Var, int i17) {
        String string;
        LinkedList list;
        vr2 vr2Var;
        String f113903f = getF116508d();
        StringBuilder sb6 = new StringBuilder("requestRefresh tag: ");
        if (vb5Var == null || (list = vb5Var.getList(0)) == null || (vr2Var = (vr2) list.get(0)) == null || (string = vr2Var.getString(0)) == null) {
            string = "null";
        }
        sb6.append(string);
        sb6.append("  topic:");
        sb6.append(this.f101798e);
        sb6.append(" innerTabType:");
        sb6.append(this.f101811u);
        sb6.append(" this:");
        sb6.append(this);
        sb6.append(" pullType:");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j(f113903f, sb6.toString(), null);
        e9 e9Var = new e9(new n9(this.f101797d, this.f101798e, this.f101808r, this.f101809s, this.f101810t, this.f101811u, this.f101803m, this.f101804n, null, this.f101806p, this.f101805o, i16, vb5Var, i17, getContextObj(), this.f101799f, 0L, null, this.f101800g, null, 720896, null));
        com.tencent.mm.sdk.platformtools.m2.j(e9Var.f102001a, e9Var.toString(), null);
        BaseFeedLoader.request$default(this, e9Var, null, 2, null);
        this.f101816z.add(e9Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        int i16 = this.f101797d;
        if (i16 == 4 || i16 == 7 || i16 == 12 || i16 == 15) {
            return true;
        }
        return this instanceof FinderMemberAllFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        String strB;
        LinkedList list;
        vr2 vr2Var;
        LinkedList list2;
        vr2 vr2Var2;
        String string;
        LinkedList list3;
        vr2 vr2Var3;
        kotlin.jvm.internal.o.g(response, "response");
        String f113903f = getF116508d();
        Object[] objArr = new Object[1];
        List incrementList = response.getIncrementList();
        objArr[0] = incrementList != null ? Integer.valueOf(incrementList.size()) : null;
        com.tencent.mm.sdk.platformtools.m2.j(f113903f, "onFetchDone %d feeds", objArr);
        if (response instanceof g9) {
            String f113903f2 = getF116508d();
            StringBuilder sb6 = new StringBuilder("incrementCount ");
            List incrementList2 = response.getIncrementList();
            sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
            sb6.append(", totalCount ");
            g9 g9Var = (g9) response;
            sb6.append(g9Var.f102028b);
            sb6.append(", lastBuffer ");
            String strB2 = "null";
            if (getLastBuffer() == null) {
                strB = "null";
            } else {
                com.tencent.mm.protobuf.g lastBuffer = getLastBuffer();
                strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.f181696a : null);
            }
            sb6.append(strB);
            sb6.append(", resp buffer ");
            if (response.getLastBuffer() != null) {
                com.tencent.mm.protobuf.g lastBuffer2 = response.getLastBuffer();
                strB2 = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer2 != null ? lastBuffer2.f181696a : null);
            }
            sb6.append(strB2);
            sb6.append(", pullType = ");
            sb6.append(response.getPullType());
            com.tencent.mm.sdk.platformtools.m2.j(f113903f2, sb6.toString(), null);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f101816z;
            f9 f9Var = (f9) ph5.n0.W(concurrentLinkedQueue);
            if (f9Var != null) {
                concurrentLinkedQueue.remove();
            }
            boolean z16 = f9Var instanceof e9;
            if (z16) {
                vb5 vb5Var = ((e9) f9Var).f101974c.f102358l;
                String string2 = (vb5Var == null || (list3 = vb5Var.getList(0)) == null || (vr2Var3 = (vr2) list3.get(0)) == null) ? null : vr2Var3.getString(0);
                com.tencent.mm.protobuf.g lastBuffer3 = response.getLastBuffer();
                if (string2 == null || string2.length() == 0) {
                    setLastBuffer(lastBuffer3);
                } else {
                    this.f101801h = lastBuffer3;
                }
                List incrementList3 = response.getIncrementList();
                vr2 vr2Var4 = g9Var.f102027a;
                if (vr2Var4 != null && (string = vr2Var4.getString(0)) != null && incrementList3 != null) {
                    this.f101815y.B3(to2.d2.f366195g.a(this.f101809s, this.f101810t, string, this.f101800g, this.f101811u), incrementList3, vr2Var4);
                }
            } else if (f9Var instanceof d9) {
                vb5 vb5Var2 = ((d9) f9Var).f101922c.f102358l;
                String string3 = (vb5Var2 == null || (list = vb5Var2.getList(0)) == null || (vr2Var = (vr2) list.get(0)) == null) ? null : vr2Var.getString(0);
                com.tencent.mm.protobuf.g lastBuffer4 = response.getLastBuffer();
                if (string3 == null || string3.length() == 0) {
                    setLastBuffer(lastBuffer4);
                } else {
                    this.f101801h = lastBuffer4;
                }
            }
            if (z16) {
                int pullType = response.getPullType();
                if (pullType == 2) {
                    ah0.z.a(np2.b.f313277b, "TopicFeedLoaderRefreshCheck", false, null, null, false, false, k9.f102253d, 60, null);
                } else if (pullType != 1000) {
                    this.f101814x = true;
                } else {
                    ah0.z.a(np2.b.f313277b, "TopicFeedLoaderRefreshCheck", false, null, null, false, false, l9.f102283d, 60, null);
                }
                int i16 = ((e9) f9Var).f101974c.f102359m;
                if (i16 != -1) {
                    response.setPullType(i16);
                } else {
                    response.setPullType(1);
                }
            } else if ((f9Var instanceof d9) && response.getPullType() != 1000) {
                ah0.z.a(np2.b.f313277b, "TopicFeedLoaderRefreshCheck", this.f101814x, null, null, false, false, m9.f102317d, 60, null);
                response.setPullType(2);
                this.f101807q = false;
            }
            if (2 == response.getPullType()) {
                setInnerLoadingMore(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "resp tag: " + g9Var.f102031e, null);
            if (z16) {
                vb5 vb5Var3 = ((e9) f9Var).f101974c.f102358l;
                String string4 = (vb5Var3 == null || (list2 = vb5Var3.getList(0)) == null || (vr2Var2 = (vr2) list2.get(0)) == null) ? null : vr2Var2.getString(0);
                if (string4 == null || string4.length() == 0) {
                    di5.a aVar = this.A;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    String str = g9Var.f102031e;
                    if ((str == null || str.equals(string4)) ? false : true) {
                        com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "resp tag: " + g9Var.f102031e + " ,not match current tag " + string4 + ",return", null);
                        return;
                    }
                    di5.a aVar2 = this.A;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
            }
        }
        super.onFetchDone(response);
        y42.i0 i0Var = (y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        List incrementList4 = response.getIncrementList();
        al2 contextObj = getContextObj();
        i0Var.S3(incrementList4, contextObj != null ? contextObj.getInteger(5) : 0);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInitDone(IResponse initResponse) {
        kotlin.jvm.internal.o.g(initResponse, "initResponse");
        g9 g9Var = initResponse instanceof g9 ? (g9) initResponse : null;
        if (g9Var != null) {
            com.tencent.mm.plugin.finder.feed.model.internal.q0 initDone = getInitDone();
            c9 c9Var = initDone instanceof c9 ? (c9) initDone : null;
            if (c9Var != null) {
                bl blVar = (bl) c9Var;
                vr2 vr2Var = g9Var.f102027a;
                long integer = vr2Var != null ? vr2Var.getInteger(2) : 0L;
                FinderTopicFeedUI finderTopicFeedUI = blVar.f103979a;
                finderTopicFeedUI.B = integer;
                if (finderTopicFeedUI.C == 0) {
                    finderTopicFeedUI.C = vr2Var != null ? vr2Var.getLong(1) : 0L;
                }
                long j16 = finderTopicFeedUI.C;
                String topicName = blVar.f103981c;
                kotlin.jvm.internal.o.g(topicName, "topicName");
                gu guVar = (gu) d05.z.f207384a.a(finderTopicFeedUI).a(gu.class);
                guVar.C3("feedid", ah0.v.t(blVar.f103980b));
                guVar.C3("topicid", ah0.v.t(j16));
                guVar.C3("topicname", topicName);
                i00 i00Var = finderTopicFeedUI.f103835s;
                if (i00Var == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                View viewR = i00Var.r();
                String strH = com.tencent.mm.plugin.finder.assist.w2.h(vr2Var != null ? vr2Var.getInteger(2) : 0);
                TextView textView = viewR != null ? (TextView) viewR.findViewById(R.id.ogu) : null;
                if (textView != null) {
                    textView.setText(finderTopicFeedUI.getContext().getResources().getString(R.string.f8n, strH));
                }
                finderTopicFeedUI.V6(vr2Var);
            }
        }
        super.onFetchInitDone(initResponse);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onSaveLastBuffer(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestRefresh() {
    }
}
