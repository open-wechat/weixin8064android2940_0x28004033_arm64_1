package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTopicEvent;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.bb2;
import wq4.sr2;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class oz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f102832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f102833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz(s65.q3 q3Var, c00 c00Var, MMActivity mMActivity) {
        super(0);
        this.f102831d = q3Var;
        this.f102832e = c00Var;
        this.f102833f = mMActivity;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        s65.q3 q3Var = this.f102831d;
        Object obj = q3Var.f352592e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader.TopicResponse");
        com.tencent.mm.plugin.finder.feed.model.g9 g9Var = (com.tencent.mm.plugin.finder.feed.model.g9) obj;
        int i16 = q3Var.f352589b;
        c00 c00Var = this.f102832e;
        if (i16 != -1) {
            if (q3Var.f352588a == 3) {
                String str = c00Var.f100569i;
                StringBuilder sb6 = new StringBuilder("refresh incrementCount ");
                List incrementList = g9Var.getIncrementList();
                sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
                sb6.append(", totalCount ");
                sb6.append(g9Var.f102028b);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                c00Var.f100575r = g9Var.f102028b;
                c00Var.f100576s = g9Var.f102032f;
                c00Var.f100577t = g9Var.getBgmInfo();
                c00Var.f100578u = g9Var.f102033g;
                c00Var.f100579v = g9Var.f102034h;
                vr2 vr2Var = g9Var.f102027a;
                c00Var.getClass();
                long j16 = c00Var.f100571n;
                if (j16 == 0) {
                    if (vr2Var != null) {
                        j16 = vr2Var.getLong(1);
                    }
                    c00Var.f100571n = j16;
                }
                j1 j1Var = c00Var.f103192f;
                kotlin.jvm.internal.o.e(j1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
                i00 i00Var = (i00) j1Var;
                vb5 vb5Var = g9Var.f102029c;
                if (vb5Var != null && !vb5Var.getList(0).isEmpty()) {
                    sf2.t tVar = i00Var.M;
                    tVar.getClass();
                    tVar.f355599d = vb5Var;
                    c75.n0.f0(i00Var.j(), tVar.hashCode(), false, 2, null);
                    c75.n0.O(i00Var.j(), tVar, false, 2, null);
                }
                MMActivity context = this.f102833f;
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                if (jzVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("topic", c00Var.f100572o);
                        jSONObject.put("type", c00Var.f100570m);
                        jSONObject.put("count", c00Var.f100575r);
                    } catch (Exception unused) {
                    }
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    jzVar.f126846v = string;
                    fk2.o0 o0VarN3 = jzVar.N3(-1);
                    if (o0VarN3 != null) {
                        o0VarN3.y0(jzVar.J3());
                    }
                }
                j1 j1Var2 = c00Var.f103192f;
                kotlin.jvm.internal.o.e(j1Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
                i00 i00Var2 = (i00) j1Var2;
                String str2 = g9Var.f102030d;
                long j17 = c00Var.f100575r;
                int errCode = g9Var.getErrCode();
                String errMsg = g9Var.getErrMsg();
                i00Var2.I = vr2Var;
                long j18 = i00Var2.f101101J;
                if (j18 == 0) {
                    if (vr2Var != null) {
                        j18 = vr2Var.getLong(1);
                    }
                    i00Var2.f101101J = j18;
                }
                int i17 = i00Var2.E;
                MMActivity mMActivity = i00Var2.f101159d;
                if (i17 == 4) {
                    c00 c00Var2 = (c00) i00Var2.u();
                    if ((2 & c00Var2.f100578u) == 1 || c00Var2.f100579v > 0) {
                        StringBuilder sb7 = new StringBuilder(" musicInfo = null ,bgmInfo?.contact = ");
                        sr2 sr2Var = c00Var2.f100577t;
                        sb7.append(sr2Var != null ? (FinderContact) sr2Var.getCustom(0) : null);
                        sb7.append(", totalCount = ");
                        sb7.append(c00Var2.f100575r);
                        String string2 = sb7.toString();
                        String str3 = i00Var2.f101104x;
                        com.tencent.mm.sdk.platformtools.m2.j(str3, string2, null);
                        com.tencent.mm.sdk.platformtools.m2.j(str3, "Type_Follow , falg = " + ((c00) i00Var2.u()).f100578u, null);
                        View viewFindViewById = mMActivity.findViewById(R.id.oah);
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View viewFindViewById2 = mMActivity.findViewById(R.id.m6e);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View viewFindViewById3 = mMActivity.findViewById(R.id.f40585cj5);
                        if (viewFindViewById3 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(8);
                            Collections.reverse(arrayList3);
                            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        sr2 sr2Var2 = ((c00) i00Var2.u()).f100577t;
                        if ((sr2Var2 != null ? (bb2) sr2Var2.getCustom(1) : null) == null) {
                            ((TextView) mMActivity.findViewById(R.id.cti)).setText(mMActivity.getResources().getString(R.string.cmb));
                        } else {
                            ((TextView) mMActivity.findViewById(R.id.cti)).setText(mMActivity.getResources().getString(R.string.f47825eq3));
                        }
                    } else {
                        View viewFindViewById4 = mMActivity.findViewById(R.id.f40585cj5);
                        if (viewFindViewById4 != null) {
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeaderContent", "(Ljava/lang/String;JLcom/tencent/mm/protocal/protobuf/FinderTopicInfo;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view = i00Var2.f101105y;
                        TextView textView = view != null ? (TextView) view.findViewById(R.id.ogu) : null;
                        sr2 sr2Var3 = ((c00) i00Var2.u()).f100577t;
                        if ((sr2Var3 != null ? (bb2) sr2Var3.getCustom(1) : null) == null) {
                            if (textView != null) {
                                textView.setText(mMActivity.getResources().getString(R.string.cxj, com.tencent.mm.plugin.finder.assist.w2.h(j17)));
                            }
                        } else if (textView != null) {
                            textView.setText(mMActivity.getResources().getString(R.string.cxu, com.tencent.mm.plugin.finder.assist.w2.h(j17)));
                        }
                        if (j17 == 0) {
                            if (textView != null) {
                                textView.setVisibility(4);
                            }
                            View view2 = i00Var2.f101105y;
                            TextView textView2 = view2 != null ? (TextView) view2.findViewById(R.id.dzx) : null;
                            if (textView2 != null) {
                                textView2.setVisibility(0);
                            }
                        }
                    }
                } else {
                    View view3 = i00Var2.f101105y;
                    TextView textView3 = view3 != null ? (TextView) view3.findViewById(R.id.ogu) : null;
                    if (textView3 != null) {
                        textView3.setText(mMActivity.getResources().getString(R.string.f8n, com.tencent.mm.plugin.finder.assist.w2.h(j17)));
                    }
                    lz lzVar = i00Var2.f101103w;
                    if (lzVar != null) {
                        ((FinderTopicFeedUI) lzVar).V6(vr2Var);
                    }
                }
                int i18 = i00Var2.E;
                if (i18 == 7 && i00Var2.K <= 2) {
                    if (i00Var2.u() instanceof c00) {
                        ((c00) i00Var2.u()).f100580w.f101365a = vr2Var;
                    }
                    FinderTopicEvent finderTopicEvent = new FinderTopicEvent();
                    int i19 = i00Var2.E;
                    dl.nd ndVar = finderTopicEvent.f51680g;
                    ndVar.f213661a = i19;
                    ndVar.f213662b = errCode;
                    ndVar.f213663c = errMsg;
                    finderTopicEvent.e();
                } else if (i18 == 15) {
                    FinderTopicEvent finderTopicEvent2 = new FinderTopicEvent();
                    int i26 = i00Var2.E;
                    dl.nd ndVar2 = finderTopicEvent2.f51680g;
                    ndVar2.f213661a = i26;
                    ndVar2.f213662b = errCode;
                    ndVar2.f213663c = errMsg;
                    finderTopicEvent2.e();
                }
                int i27 = i00Var2.E;
                if (i27 == 5) {
                    rl rlVar = i00Var2.f101106z;
                    if (rlVar != null) {
                        rlVar.a(vr2Var);
                    }
                } else {
                    View view4 = i00Var2.f101105y;
                    if (view4 != null) {
                        if (i27 != 2) {
                            if (i27 == 4) {
                                view4.post(new g00(i00Var2, view4));
                            }
                        } else if (str2 != null) {
                            if (str2.length() > 0) {
                                ((TextView) view4.findViewById(R.id.f43555oh1)).setText(str2);
                                View viewFindViewById5 = view4.findViewById(R.id.f43554oh0);
                                ArrayList arrayList5 = new ArrayList();
                                ThreadLocal threadLocal3 = je0.c.f279565a;
                                arrayList5.add(0);
                                Collections.reverse(arrayList5);
                                ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                byte[] byteArrayExtra = mMActivity.getIntent().getByteArrayExtra("key_topic_poi_location");
                                if (byteArrayExtra != null) {
                                    a72 a72Var = new a72();
                                    a72Var.parseFrom(byteArrayExtra);
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(3)) || com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(2))) {
                                        View viewFindViewById6 = view4.findViewById(R.id.f43554oh0);
                                        ArrayList arrayList6 = new ArrayList();
                                        arrayList6.add(0);
                                        Collections.reverse(arrayList6);
                                        ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                                        ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view4.findViewById(R.id.f43554oh0).setOnClickListener(new f00(view4, a72Var));
                                    } else {
                                        View viewFindViewById7 = view4.findViewById(R.id.f43554oh0);
                                        ArrayList arrayList7 = new ArrayList();
                                        arrayList7.add(8);
                                        Collections.reverse(arrayList7);
                                        ie0.a.d(viewFindViewById7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                                        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    }
                                }
                            } else {
                                View viewFindViewById8 = view4.findViewById(R.id.f43554oh0);
                                ArrayList arrayList8 = new ArrayList();
                                ThreadLocal threadLocal4 = je0.c.f279565a;
                                arrayList8.add(8);
                                Collections.reverse(arrayList8);
                                ie0.a.d(viewFindViewById8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                                ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "refreshHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }
                }
            } else {
                j1 j1Var3 = c00Var.f103192f;
                kotlin.jvm.internal.o.e(j1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
                i00 i00Var3 = (i00) j1Var3;
                synchronized (i00Var3) {
                    if (i00Var3.C != null) {
                        WxRecyclerAdapter wxRecyclerAdapterJ = i00Var3.j();
                        kotlin.jvm.internal.o.d(i00Var3.C);
                        wxRecyclerAdapterJ.e0(r5.hashCode(), true);
                    }
                }
            }
        }
        j1 j1Var4 = c00Var.f103192f;
        if (j1Var4 != null && (refreshLoadMoreLayout = j1Var4.f101166n) != null) {
            refreshLoadMoreLayout.onPreFinishRefresh(q3Var);
        }
        c00Var.M(q3Var);
        return oh5.f0.f319900a;
    }
}
