package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.h60;
import com.tencent.mm.plugin.finder.viewmodel.component.i60;
import com.tencent.mm.plugin.finder.viewmodel.component.j60;
import com.tencent.mm.plugin.finder.viewmodel.component.k60;
import com.tencent.mm.plugin.finder.viewmodel.component.p60;
import com.tencent.mm.plugin.finder.viewmodel.component.r60;
import com.tencent.mm.plugin.finder.viewmodel.component.s60;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.fp2;
import wq4.hp2;
import wq4.n47;
import wq4.xp3;
import wq4.zd2;

/* loaded from: classes2.dex */
public class ag extends od {
    public static final /* synthetic */ int X = 0;
    public final xm2.j7 T;
    public final qn2.m U;
    public final FinderFeedFullVideoConvert$videoFinishListener$1$1 V;
    public final oh5.g W;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.tencent.mm.plugin.finder.convert.FinderFeedFullVideoConvert$videoFinishListener$1$1] */
    public ag(xm2.j7 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16, int i16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 4) != 0 ? false : z16;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        z17 = (i17 & 16) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        super(contract, z16, i16, z17);
        this.T = videoCore;
        boolean zB0 = contract.b0();
        List listI = ph5.c0.i(new rn2.a(), new rn2.d(zB0), new rn2.c(zB0));
        androidx.lifecycle.o lifecycle = contract.getF115726d().getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        this.U = new qn2.m(null, null, listI, lifecycle, 3, null);
        final MMActivity f115726d = contract.getF115726d();
        this.V = new IListener<FeedMegaVideoAnimPlayEvent>(f115726d) { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullVideoConvert$videoFinishListener$1$1
            {
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String string;
                xp3 xp3Var;
                String string2;
                xp3 xp3Var2;
                FinderItem feedObject;
                FeedMegaVideoAnimPlayEvent event = (FeedMegaVideoAnimPlayEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ga gaVar = event.f51596g;
                if (gaVar.f212920d) {
                    ag agVar = this;
                    RecyclerView recyclerView = agVar.C;
                    androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
                    WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                    if (wxRecyclerAdapter != null) {
                        c75.s0 s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, gaVar.f212917a, false, 2, null);
                        sf2.j5 j5Var = s0Var != null ? (sf2.j5) s0Var.f20435i : null;
                        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null) {
                            feedObject.isPostFinish();
                        }
                        if (s0Var != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "videoFinishListener holder=" + s0Var + ", feedId=" + gaVar.f212917a, null);
                            Context context = s0Var.f20431e;
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            d05.z zVar = d05.z.f207384a;
                            if (!(context instanceof AppCompatActivity)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).a(t42.j7.class);
                            j7Var.getClass();
                            j7Var.G3(s0Var, new t42.v6(j7Var, s0Var));
                            sf2.j5 j5Var2 = (sf2.j5) s0Var.f20435i;
                            BaseFinderFeed baseFinderFeed2 = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
                            if (baseFinderFeed2 != null && !baseFinderFeed2.s0()) {
                                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_WE_LIKE_GUIDE_KEY_LIST_STRING_SYNC;
                                Object objM = r2VarD.m(y2Var, null);
                                String str = objM instanceof String ? (String) objM : null;
                                LinkedList linkedList = new LinkedList();
                                if (str != null) {
                                    linkedList.addAll(wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null));
                                }
                                zd2 object_extend = baseFinderFeed2.getFeedObject().getFeedObject().getObject_extend();
                                String str2 = "";
                                if (object_extend == null || (xp3Var2 = (xp3) object_extend.getCustom(41)) == null || (string = xp3Var2.getString(3)) == null) {
                                    string = "";
                                }
                                if (!linkedList.contains(string)) {
                                    linkedList.add(string);
                                    com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(context, null);
                                    kkVar.f124513l = ((Number) ((o32.g) ((oh5.n) a20.Rb).getValue()).p()).intValue();
                                    kkVar.f124512k = is4.a.b(context, 16);
                                    zd2 object_extend2 = baseFinderFeed2.getFeedObject().getFeedObject().getObject_extend();
                                    if (object_extend2 != null && (xp3Var = (xp3) object_extend2.getCustom(41)) != null && (string2 = xp3Var.getString(2)) != null) {
                                        str2 = string2;
                                    }
                                    TextView textView = kkVar.f124507f;
                                    textView.setText(str2);
                                    textView.setTextSize(0, context.getResources().getDimension(R.dimen.b3));
                                    View viewN = s0Var.n(R.id.a_x);
                                    kotlin.jvm.internal.o.f(viewN, "getView(...)");
                                    kkVar.b(viewN);
                                    kkVar.a();
                                    rg0.j1.u().d().x(y2Var, ph5.n0.e0(linkedList, "#", null, null, 0, null, null, 62, null));
                                }
                            }
                            qn2.m mVar = agVar.U;
                            mVar.getClass();
                            long itemId = ((BaseFinderFeed) s0Var.f20435i).getItemId();
                            Map map = qn2.m.f338209e;
                            Integer num = (Integer) ((LinkedHashMap) map).get(Long.valueOf(itemId));
                            int iIntValue = (num != null ? num.intValue() : 0) + 1;
                            map.put(Long.valueOf(itemId), Integer.valueOf(iIntValue));
                            ah0.v.V(new qn2.k(new qn2.d(s0Var, iIntValue), mVar));
                        }
                    }
                }
                return true;
            }
        };
        this.W = oh5.h.a(new zf(contract, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0049  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C0(c75.s0 r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r12 = "holder"
            kotlin.jvm.internal.o.g(r11, r12)
            java.lang.Object r12 = r11.f20435i
            sf2.j5 r12 = (sf2.j5) r12
            r0 = 2131308322(0x7f092f22, float:1.8234896E38)
            android.view.View r11 = r11.n(r0)
            com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout r11 = (com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout) r11
            if (r11 == 0) goto L8c
            boolean r0 = r12 instanceof sf2.r1
            if (r0 == 0) goto L1b
            sf2.r1 r12 = (sf2.r1) r12
            goto L1c
        L1b:
            r12 = 0
        L1c:
            android.view.View r8 = r11.getBulletBtn()
            r0 = 1
            r9 = 0
            if (r12 == 0) goto L32
            com.tencent.mm.plugin.finder.feed.j8 r1 = r10.f98484f
            boolean r1 = r1.b0()
            boolean r1 = r12.M1(r1)
            if (r1 != r0) goto L32
            r1 = r0
            goto L33
        L32:
            r1 = r9
        L33:
            if (r1 != 0) goto L49
            boolean r11 = r11.isSeekMode
            if (r11 == 0) goto L46
            if (r12 == 0) goto L42
            boolean r11 = r12.L1()
            if (r11 != r0) goto L42
            goto L43
        L42:
            r0 = r9
        L43:
            if (r0 == 0) goto L46
            goto L49
        L46:
            r11 = 8
            goto L4a
        L49:
            r11 = r9
        L4a:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.ThreadLocal r0 = je0.c.f279565a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r12.add(r11)
            java.util.Collections.reverse(r12)
            java.lang.Object[] r1 = r12.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert"
            java.lang.String r3 = "refreshBulletLayout"
            java.lang.String r4 = "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r11 = r12.get(r9)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r8.setVisibility(r11)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert"
            java.lang.String r2 = "refreshBulletLayout"
            java.lang.String r3 = "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setVisibility"
            java.lang.String r6 = "(I)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ag.C0(c75.s0, boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: G1 */
    public void I(c75.s0 holder, sf2.r1 item, int i16, int i17) {
        TextView textView;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.t tVar = new com.tencent.mm.plugin.finder.view.t();
        tVar.f125036d = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        tVar.f125034b = true;
        tVar.f125037e = this.T;
        tVar.f125035c = this.f98486h;
        tVar.f125039g = new rf(holder);
        tVar.f125038f = new sf(holder);
        tVar.f125040h = (FinderFeedNewSeekBarLayout) holder.n(R.id.qk3);
        finderMediaLayout.a(item, tVar);
        FeedData feedDataA = FeedData.Companion.a(item);
        TextView textView2 = (TextView) holder.n(R.id.je5);
        if (textView2 != null) {
            textView2.setText(holder.f20431e.getResources().getString(R.string.f9r));
        }
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        boolean z16 = finderVideoLayout != null && finderVideoLayout.G();
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.g1y);
        if (item.getFeedObject().isLongVideo()) {
            View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.ggw) : null;
            if (viewFindViewById != null) {
                int i18 = z16 ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewGroup != null ? viewGroup.findViewById(R.id.ghg) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewGroup != null && (textView = (TextView) viewGroup.findViewById(R.id.iqp)) != null) {
                long integer = feedDataA.getMediaList().getFirst().getInteger(3);
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(integer / 60), Long.valueOf(integer % 60)}, 2));
                kotlin.jvm.internal.o.f(str, "format(...)");
                textView.setText(str);
                textView.setTag(R.id.rl_, Integer.valueOf(feedDataA.getMediaList().getFirst().getInteger(3)));
            }
        } else {
            View viewFindViewById3 = viewGroup != null ? viewGroup.findViewById(R.id.ggw) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = viewGroup != null ? viewGroup.findViewById(R.id.p0i) : null;
            if (viewFindViewById4 != null) {
                int i19 = z16 ? 8 : 0;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i19));
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (holder.n(R.id.ghd) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FeedFullVideoConvert", "[convertMedia] holder=" + holder.getItemViewType() + " position=" + holder.getAdapterPosition() + " data=" + holder.f20435i + " holder=" + holder + ' ' + holder.itemView, null);
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.setOnPauseClickListener(new tf(holder));
            finderFullSeekBarLayout.setOnResumePlayListener(new uf(holder));
            finderFullSeekBarLayout.setPlayingCallback(new vf(holder));
            finderFullSeekBarLayout.setAdjustPositionCallback(new wf(this, holder));
            finderFullSeekBarLayout.setInScaleModeCallback(new xf(holder));
        }
        t(holder);
        TextView textView3 = (TextView) holder.n(R.id.o2w);
        if (textView3 != null) {
            textView3.animate().cancel();
            textView3.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00cd  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H(c75.s0 r19) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ag.H(c75.s0):void");
    }

    @Override // c75.r
    /* renamed from: H1 */
    public void h(c75.s0 holder, sf2.r1 item, int i16, int i17, boolean z16, List list) throws Exception {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("Finder.FeedFullVideoConvert-onBindViewHolder position=");
        sb6.append(i16);
        sb6.append(" type=");
        sb6.append(i17);
        sb6.append(" isHotPatch=");
        sb6.append(z16);
        sb6.append(" payloads:");
        if (list != null) {
            ArrayList<oh5.l> arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof oh5.l) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
            for (oh5.l lVar : arrayList2) {
                arrayList.add(((Number) lVar.f319907d).intValue() + " - " + lVar.f319908e);
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", sb6.toString(), null);
        o(holder, item, i16, i17, z16, list);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void X(c75.s0 holder, Size size) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var == null) {
            return;
        }
        int adapterPosition = holder.getAdapterPosition();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "resizeVideo, feedId: %s, currentPosition: %d", Long.valueOf(r1Var.getItemId()), Integer.valueOf(adapterPosition));
        r1Var.A1(size);
        w(holder, r1Var, adapterPosition);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void Y(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((FinderBulletUIC) d05.z.f207384a.a((AppCompatActivity) context).a(FinderBulletUIC.class)).B3(holder, this.f98484f, z16);
    }

    @Override // c75.r
    public int e() {
        return ((Boolean) a20.f118939a.W().p()).booleanValue() ? R.layout.bl0 : R.layout.r;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "onAttachedToRecyclerView this=" + this + ", toolbarButtonCarouselAnimationHelper=" + this.U.hashCode(), null);
        if (this.f98486h == 4) {
            ((IListener) ((oh5.n) this.W).getValue()).alive();
        }
        FinderFeedFullVideoConvert$videoFinishListener$1$1 finderFeedFullVideoConvert$videoFinishListener$1$1 = this.V;
        if (finderFeedFullVideoConvert$videoFinishListener$1$1 != null) {
            finderFeedFullVideoConvert$videoFinishListener$1$1.alive();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.fq fqVar = com.tencent.mm.plugin.finder.view.fq.f124217f;
        com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
        k0Var.f124463a = recyclerView;
        finderMediaLayout.b(fqVar, k0Var);
        WeImageView weImageView = (WeImageView) holder.n(R.id.g99);
        if (weImageView != null) {
            weImageView.setFocusable(false);
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
            if (finderFullSeekBarLayout != null) {
                finderFullSeekBarLayout.J(weImageView, (WeImageView) holder.n(R.id.ttp), (WeImageView) holder.n(R.id.ttq));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, com.tencent.mm.plugin.finder.convert.b7, c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "onDetachedFromRecyclerView this=" + this + ", toolbarButtonCarouselAnimationHelper=" + this.U.hashCode(), null);
        if (this.f98486h == 4) {
            ((IListener) ((oh5.n) this.W).getValue()).dead();
        }
        FinderFeedFullVideoConvert$videoFinishListener$1$1 finderFeedFullVideoConvert$videoFinishListener$1$1 = this.V;
        if (finderFeedFullVideoConvert$videoFinishListener$1$1 != null) {
            finderFeedFullVideoConvert$videoFinishListener$1$1.dead();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.convert.od
    public void j0(c75.s0 holder) {
        FinderItem feedObject;
        fp2 fp2Var;
        com.tencent.mm.plugin.finder.viewmodel.component.sh shVarF3;
        com.tencent.mm.plugin.finder.viewmodel.component.sh shVarF32;
        View viewFindViewById;
        View viewFindViewById2;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.j0(holder);
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        sf2.r1 r1Var = j5Var instanceof sf2.r1 ? (sf2.r1) j5Var : null;
        boolean z16 = r1Var != null && r1Var.L1();
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        Context context = holder.f20431e;
        if (z16) {
            e32.b0 b0Var = e32.b0.f218143a;
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            e32.c0 c0VarA = b0Var.a(itemView);
            if (c0VarA != null) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                FinderBulletUIC finderBulletUIC = (FinderBulletUIC) d05.z.f207384a.a((AppCompatActivity) context).a(FinderBulletUIC.class);
                Object obj = holder.f20435i;
                kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
                finderBulletUIC.S3(holder, (BaseFinderFeed) obj, this.f98487i);
                c0VarA.a(j8Var.b0());
            }
        }
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.canShowSubtitleBtn()) {
            return;
        }
        d05.u uVar = d05.u.f207372a;
        p60 p60Var = (p60) uVar.c(j8Var.getF115726d()).a(p60.class);
        p60Var.getClass();
        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) holder.f20435i;
        if (!(baseFinderFeed2 instanceof BaseFinderFeed)) {
            baseFinderFeed2 = null;
        }
        if (baseFinderFeed2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "attachSubtitleContainer holder or item is null", null);
            return;
        }
        View view = holder.itemView;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.t58)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "attachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "attachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new h60(p60Var, holder));
        }
        com.tencent.mm.plugin.finder.viewmodel.component.di diVar = (com.tencent.mm.plugin.finder.viewmodel.component.di) uVar.c(p60Var.getActivity()).e(com.tencent.mm.plugin.finder.viewmodel.component.di.class);
        if (diVar != null && (shVarF32 = diVar.F3()) != null && (viewFindViewById = shVarF32.findViewById(R.id.t58)) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "attachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSubtitleSettingUIC", "attachSubtitleContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new i60(p60Var, holder));
        }
        if (baseFinderFeed2.getFeedObject().canShowSubtitleBtn()) {
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
            View subtitleBtn = finderFullSeekBarLayout != null ? finderFullSeekBarLayout.getSubtitleBtn() : null;
            WeImageView weImageView = subtitleBtn instanceof WeImageView ? (WeImageView) subtitleBtn : null;
            int i16 = R.raw.caption_regular;
            if (weImageView != null) {
                weImageView.setOnClickListener(new j60(p60Var, holder));
                p60Var.F3(weImageView, baseFinderFeed2);
                weImageView.setImageResource(baseFinderFeed2.getFeedObject().canShowSubtitle() ? R.raw.caption_regular : R.raw.caption_lock_regular);
            }
            com.tencent.mm.plugin.finder.viewmodel.component.di diVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.di) uVar.c(p60Var.getActivity()).e(com.tencent.mm.plugin.finder.viewmodel.component.di.class);
            View subtitleBtnLayout = (diVar2 == null || (shVarF3 = diVar2.F3()) == null) ? null : shVarF3.getSubtitleBtnLayout();
            WeImageView weImageView2 = subtitleBtnLayout instanceof WeImageView ? (WeImageView) subtitleBtnLayout : null;
            if (weImageView2 != null) {
                weImageView2.setOnClickListener(new k60(p60Var, holder));
                p60Var.F3(weImageView2, baseFinderFeed2);
                if (!baseFinderFeed2.getFeedObject().canShowSubtitle()) {
                    i16 = R.raw.caption_lock_regular;
                }
                weImageView2.setImageResource(i16);
            }
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = uVar.b(context).a(s60.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((s60) c1VarA).F3(holder, false);
        zd2 object_extend = baseFinderFeed2.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (fp2Var = (fp2) object_extend.getCustom(42)) == null) {
            return;
        }
        s60 s60Var = (s60) uVar.b(context).a(s60.class);
        long j16 = fp2Var.getLong(1);
        s60Var.getClass();
        if (j16 == 0) {
            return;
        }
        Long lValueOf = Long.valueOf(j16);
        HashMap map = s60Var.f127734d;
        if (!map.containsKey(lValueOf) || map.get(Long.valueOf(j16)) == null) {
            map.put(Long.valueOf(j16), new r60(s60Var, j16));
            ArrayList arrayList3 = new ArrayList();
            LinkedList<hp2> list = fp2Var.getList(5);
            if (list != null) {
                for (hp2 hp2Var : list) {
                    if (n47.a(hp2Var.getInteger(0)) != null) {
                        arrayList3.add(hp2Var);
                    }
                }
            }
            r60 r60Var = (r60) map.get(Long.valueOf(j16));
            if (r60Var != null) {
                r60Var.f127635l = arrayList3;
                r60Var.f127634k = ph5.c0.k(ph5.n0.V(arrayList3));
            }
            r60 r60Var2 = (r60) map.get(Long.valueOf(j16));
            if (r60Var2 != null) {
                r60Var2.g(fp2Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void l(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.l(holder);
        e32.b0 b0Var = e32.b0.f218143a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        e32.c0 c0VarA = b0Var.a(itemView);
        if (c0VarA != null) {
            c0VarA.onDetach();
        }
        Map map = qn2.m.f338209e;
        int iHashCode = holder.hashCode();
        Map map2 = qn2.m.f338211g;
        Animator animator = (Animator) ((LinkedHashMap) map2).get(Integer.valueOf(iHashCode));
        if (animator != null) {
            animator.cancel();
        }
        map2.remove(Integer.valueOf(iHashCode));
        qn2.m.f338210f.remove(Long.valueOf(((BaseFinderFeed) holder.f20435i).getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("ToolbarButtonCarouselAnimationHelper", "removeHolder: " + holder + " is removed", null);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void p0(BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        I(holder, item, holder.getAdapterPosition(), holder.getItemViewType());
        super.p0(item, holder);
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout != null) {
            xm2.h9.d(finderVideoLayout, holder.getAdapterPosition(), null, null, 6, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void q0(long j16, c75.s0 holder) {
        gn2.m videoScaleCleanHelper;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.q0(j16, holder);
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout == null || (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) == null) {
            return;
        }
        videoScaleCleanHelper.g();
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void s0(c75.s0 holder, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.s0(holder, i16, i17, z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "onUnFocusFeedCenter this=" + this + ", toolbarButtonCarouselAnimationHelper=" + this.U.hashCode(), null);
        if (z16) {
            e32.b0 b0Var = e32.b0.f218143a;
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            e32.c0 c0VarA = b0Var.a(itemView);
            if (c0VarA != null) {
                c0VarA.onDetach();
            }
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((p60) zVar.a((AppCompatActivity) context).a(p60.class)).B3(holder);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void v0(c75.s0 holder) {
        f52.d dVar;
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (((sf2.j5) holder.f20435i) == null) {
            return;
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        g52.b bVar = (g52.b) zVar.a((AppCompatActivity) context).e(g52.b.class);
        if (bVar != null) {
            c75.s0 s0Var2 = bVar.B3().f225987f;
            BaseFinderFeed baseFinderFeed = s0Var2 != null ? (BaseFinderFeed) s0Var2.f20435i : null;
            if (baseFinderFeed == null || !((Boolean) ((o32.g) ((oh5.n) a20.P7).getValue()).p()).booleanValue() || baseFinderFeed.getFeedTipsStatus().f329533a.f329519c) {
                return;
            }
            boolean z16 = true;
            baseFinderFeed.getFeedTipsStatus().f329533a.f329517a++;
            long jC = nt0.kc.c();
            boolean z17 = jC - bVar.f236148d > 60000;
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_DISPLAY_AUTO_PLAY_TIPS_TIME_LONG_SYNC;
            boolean z18 = jC - r2VarD.t(y2Var, 0L) > 1800000;
            com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "onCompletePlayMedia, playCount: " + baseFinderFeed.getFeedTipsStatus().f329533a.f329517a + ", enableShowTipsWithEnoughTimeInterval: " + z18 + ", alreadyPlayMoreThanOneMin: " + z17, null);
            if (z18 && z17 && baseFinderFeed.getFeedTipsStatus().f329533a.f329517a >= 2) {
                f52.d dVarB3 = bVar.B3();
                f52.a aVar = f52.a.f225979d;
                f52.a aVar2 = dVarB3.f225986e;
                if (aVar2 == aVar || aVar2 == null) {
                    f52.c cVar = (f52.c) dVarB3.f225985d.get(aVar);
                    if (cVar != null && (s0Var = (dVar = cVar.f225984c).f225987f) != null) {
                        View viewN = s0Var.n(cVar.f225982a);
                        kotlin.jvm.internal.o.f(viewN, "getView(...)");
                        com.tencent.mm.plugin.finder.view.kk kkVar = cVar.f225983b;
                        kkVar.b(viewN);
                        kkVar.setOnDismissListener(new f52.b(dVar));
                    }
                    dVarB3.f225986e = aVar;
                } else {
                    z16 = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "onCompletePlayMedia, tryShow result: " + z16, null);
                if (z16) {
                    rg0.j1.u().d().x(y2Var, Long.valueOf(jC));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void z(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119062i3).getValue()).p()).intValue() != 1) {
            return;
        }
        View viewN = holder.n(R.id.qkb);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "checkHideShareToMoreTips", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullVideoConvert", "checkHideShareToMoreTips", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.B) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SHARE_TO_MORE_GUIDE_INT, 3);
        }
    }
}
