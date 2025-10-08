package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMFixCollapsibleTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import wq4.al2;
import wq4.jp1;
import wq4.q04;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/SimpleLivingCardView;", "Landroid/widget/RelativeLayout;", "Lij0/i;", "getImageLoadOption", "Lwq4/al2;", "d", "Lwq4/al2;", "getReportObj", "()Lwq4/al2;", "setReportObj", "(Lwq4/al2;)V", "reportObj", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class SimpleLivingCardView extends RelativeLayout {

    /* renamed from: g */
    public static final /* synthetic */ int f109764g = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public al2 reportObj;

    /* renamed from: e */
    public float f109766e;

    /* renamed from: f */
    public final ViewGroup f109767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleLivingCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109766e = 1.7776f;
        View viewFindViewById = View.inflate(context, R.layout.azq, this).findViewById(R.id.k69);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109767f = (ViewGroup) viewFindViewById;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(this, "live_room_card");
        aVar.ae(this, 40, 26236);
    }

    public static final void a(SimpleLivingCardView simpleLivingCardView, String str) {
        simpleLivingCardView.getClass();
        Intent intent = new Intent();
        intent.putExtra("finder_username", str);
        intent.putExtra("key_enter_profile_type", 11);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = simpleLivingCardView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a1Var.t(context, intent);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).ke(str);
    }

    private final ij0.i getImageLoadOption() {
        return oe2.p1.f319052a.h(oe2.o1.f319025d);
    }

    public final void b(q04 q04Var, FinderItem finderItem) {
        String string;
        ViewGroup viewGroup = this.f109767f;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.o70);
        View viewFindViewById = viewGroup.findViewById(R.id.icp);
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LivingConvert", "bindCover return for thumbIv is null.", null);
            return;
        }
        int width = getWidth() > 0 ? getWidth() : getLayoutParams().width;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = width;
        float f16 = width;
        layoutParams.height = (int) (this.f109766e * f16);
        imageView.setLayoutParams(layoutParams);
        viewFindViewById.getLayoutParams().width = layoutParams.width;
        viewFindViewById.getLayoutParams().height = layoutParams.height;
        ViewGroup.LayoutParams layoutParams2 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = width;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (this.f109766e * f16);
        }
        String string2 = q04Var.getString(16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string2 == null) {
            string2 = "";
        }
        String string3 = q04Var.getString(20);
        if (string3 == null) {
            string3 = "";
        }
        String strConcat = string2.concat(string3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            sb6.append(string4 != null ? string4 : "");
            string = sb6.toString();
        } else {
            string = strConcat;
        }
        jp1 liveInfo = finderItem.getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).c(new oe2.z3(string, f40.f119621e), imageView, getImageLoadOption());
            return;
        }
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa.ye((dz0.qa) mVarC, imageView, string, 0, 4, null);
    }

    public final void c(FinderObject finderObject, int i16, float f16) {
        char c16;
        Integer num;
        int i17;
        this.f109766e = f16;
        setOnClickListener(null);
        if (finderObject != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            q04 q04Var = finderItemA.isLiveFeed() ? (q04) ph5.n0.V(finderItemA.getLiveMediaList()) : (q04) ph5.n0.V(finderItemA.getMediaList());
            ViewGroup viewGroup = this.f109767f;
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.e_e);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            FinderContact contact = finderItemA.getFeedObject().getContact();
            String headUrl = contact != null ? contact.getHeadUrl() : null;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (headUrl == null) {
                headUrl = "";
            }
            oe2.w wVar = new oe2.w(headUrl, f40.X);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            imageView.setOnClickListener(new fd(this, finderItemA));
            TextView textView = (TextView) viewGroup.findViewById(R.id.fuv);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.ebv);
            textView.setText(finderItemA.getNickNameSpan());
            oj.o0(textView2.getPaint(), 0.8f);
            oj.o0(textView.getPaint(), 0.8f);
            textView.setOnClickListener(new gd(this, finderItemA));
            FinderContact contact2 = finderItemA.getFeedObject().getContact();
            if (contact2 != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.g1 g1Var = b32.g1.f11555a;
                View viewFindViewById = viewGroup.findViewById(R.id.a85);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                g1Var.b((ImageView) viewFindViewById, contact2.getAuthInfo(), 0);
            }
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.ebv);
            if (com.tencent.mm.sdk.platformtools.x8.K0(finderItemA.getDescription())) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                textView3.setText(finderItemA.getDescriptionSpan());
            }
            try {
                b(q04Var, finderItemA);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.LivingConvert", "bindCover throw Throwable.", null);
            }
            FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewGroup.findViewById(R.id.f98);
            View viewFindViewById2 = viewGroup.findViewById(R.id.ffb);
            if (finderItemA.isLiveFeed()) {
                jp1 liveInfo = finderItemA.getLiveInfo();
                if (liveInfo != null && liveInfo.getInteger(2) == 1) {
                    finderLiveOnliveWidget.setVisibility(8);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    c16 = 2;
                    num = 0;
                    ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    c16 = 2;
                    num = 0;
                    finderLiveOnliveWidget.setVisibility(0);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                c16 = 2;
                num = 0;
                finderLiveOnliveWidget.setVisibility(8);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = viewGroup.findViewById(R.id.tqu);
            TextView textView4 = (TextView) viewGroup.findViewById(R.id.ll9);
            md2.j4 j4Var = md2.j4.f304079a;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean zJ = j4Var.J(context, finderItemA.getFeedObject(), viewGroup);
            if (!zJ && textView4 != null) {
                String recommendReason = finderItemA.getFeedObject().getRecommendReason();
                if (recommendReason == null) {
                    recommendReason = "";
                }
                textView4.setText(recommendReason);
            }
            if (textView4 != null) {
                CharSequence text = textView4.getText();
                if (text == null || text.length() == 0) {
                    if (viewFindViewById3 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    i17 = 8;
                } else {
                    if (viewFindViewById3 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(num);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    i17 = 0;
                }
                textView4.setVisibility(i17);
            }
            if (zJ) {
                lf0.g gVar = new lf0.g();
                gVar.h("friend_like_cnt", String.valueOf(finderItemA.getFeedObject().getLikeList().size()));
                String string = gVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                Context context2 = getContext();
                Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity != null) {
                    Object objHc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).hc(activity, new ed(string));
                    if (textView4 != null) {
                        textView4.setOnClickListener(new dd(string, objHc, finderItemA));
                    }
                }
                com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
                yc2.m1 m1Var = yc2.m1.f434097d;
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strC = fx1.b.c();
                yc2.r1 r1Var = yc2.r1.f434423e;
                z3Var.a("temp_30", "", strC, "square_card_friend_like_word", string);
            } else if (textView4 != null) {
                textView4.setOnClickListener(null);
            }
            MMFixCollapsibleTextView mMFixCollapsibleTextView = (MMFixCollapsibleTextView) viewGroup.findViewById(R.id.sip);
            View viewFindViewById4 = viewGroup.findViewById(R.id.sio);
            if (mMFixCollapsibleTextView != null) {
                String inner_recommend_reason = finderItemA.getFeedObject().getInner_recommend_reason();
                if (inner_recommend_reason == null) {
                    inner_recommend_reason = "";
                }
                mMFixCollapsibleTextView.J(inner_recommend_reason, true);
            }
            if (viewFindViewById4 != null) {
                String inner_recommend_reason2 = finderItemA.getFeedObject().getInner_recommend_reason();
                int i18 = !(inner_recommend_reason2 == null || inner_recommend_reason2.length() == 0) ? 0 : 8;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(Integer.valueOf(i18));
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView", "bindLive", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView5 = (TextView) viewGroup.findViewById(R.id.pg0);
            jp1 liveInfo2 = finderItemA.getLiveInfo();
            int integer = liveInfo2 != null ? liveInfo2.getInteger(10) : 0;
            jp1 liveInfo3 = finderItemA.getLiveInfo();
            String string2 = liveInfo3 != null ? liveInfo3.getString(46) : null;
            kotlin.jvm.internal.o.d(textView5);
            if ((string2 == null || string2.length() == 0) && integer > 0) {
                string2 = com.tencent.mm.plugin.finder.assist.w2.f(integer);
            }
            if (string2 == null || string2.length() == 0) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(string2);
                textView5.setVisibility(0);
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(finderItemA.getRefObjectId()));
            jp1 liveInfo4 = finderItemA.getLiveInfo();
            lVarArr[1] = new oh5.l("live_id", liveInfo4 != null ? ah0.v.t(liveInfo4.getLong(0)) : null);
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            lVarArr[c16] = new oh5.l("comment_scene", "temp_30");
            String userName = finderItemA.getUserName();
            if (userName == null) {
                userName = "";
            }
            lVarArr[3] = new oh5.l("finder_username", userName);
            lVarArr[4] = new oh5.l("session_buffer", "");
            kq1.a aVar = (kq1.a) vVar;
            aVar.Xd(this, ph5.c1.j(lVarArr));
            aVar.da(this, new hd(this, finderItemA));
            setOnClickListener(new id(finderItemA, this));
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            jp1 liveInfo5 = finderItemA.getLiveInfo();
            long j16 = liveInfo5 != null ? liveInfo5.getLong(0) : 0L;
            p0Var.getClass();
            HashMap map = new HashMap();
            map.put("page_id", "1002");
            map.put("liveid", String.valueOf(j16));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434479z1, map, null, null, null, null, false, 124, null);
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndRecommendLiveCardExposed report23057, page_id = " + ((String) map.get("page_id")) + ", liveid = " + ((String) map.get("liveid")), null);
        }
    }

    public final al2 getReportObj() {
        return this.reportObj;
    }

    public final void setReportObj(al2 al2Var) {
        this.reportObj = al2Var;
    }
}
