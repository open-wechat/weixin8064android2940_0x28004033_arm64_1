package s72;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bz3;
import wq4.ff2;
import wq4.le2;
import wq4.se2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class l8 extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public final String f353113e;

    /* renamed from: f, reason: collision with root package name */
    public IListener f353114f;

    /* renamed from: g, reason: collision with root package name */
    public se2 f353115g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f353116h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353113e = "Live.LiveShareBtnController";
    }

    @Override // u42.c
    public void C3() {
        v42.e eVar = (v42.e) B3(v42.e.class);
        View viewR3 = eVar != null ? ((v32.l) eVar).R3() : null;
        if (viewR3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewR3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewR3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewR3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v42.e eVar2 = (v42.e) B3(v42.e.class);
        View viewS3 = eVar2 != null ? ((v32.l) eVar2).S3() : null;
        if (viewS3 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewS3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewS3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0646  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.l8.D3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G3(android.view.View r9) {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.Class<v42.e> r9 = v42.e.class
            java.lang.Object r9 = r8.B3(r9)
            v42.e r9 = (v42.e) r9
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L32
            v32.l r9 = (v32.l) r9
            u42.g r9 = r9.f369882d
            c75.r r9 = r9.f369891m
            boolean r2 = r9 instanceof com.tencent.mm.plugin.finder.convert.xe
            if (r2 == 0) goto L1e
            com.tencent.mm.plugin.finder.convert.xe r9 = (com.tencent.mm.plugin.finder.convert.xe) r9
            goto L1f
        L1e:
            r9 = r0
        L1f:
            r2 = 1
            if (r9 == 0) goto L2e
            r3 = 4
            int r9 = r9.f98486h
            if (r9 == r3) goto L2c
            if (r9 == r2) goto L2c
            r3 = 3
            if (r9 != r3) goto L2e
        L2c:
            r9 = r2
            goto L2f
        L2e:
            r9 = r1
        L2f:
            if (r9 != r2) goto L32
            goto L33
        L32:
            r2 = r1
        L33:
            if (r2 == 0) goto L94
            long r2 = nt0.kc.c()
            rg0.b0 r9 = rg0.j1.u()
            com.tencent.mm.storage.r2 r9 = r9.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LONG_CLICK_LONG_SYNC
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            r9.x(r4, r5)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r4 = "onMediaLongClick USERINFO_FINDER_LIVE_FEED_LONG_CLICK_LONG_SYNC:"
            r9.<init>(r4)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            java.lang.String r4 = r8.f353113e
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r0)
            u42.g r9 = r8.f369882d
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r9 = r9.f369889h
            boolean r5 = r9 instanceof sf2.f1
            if (r5 == 0) goto L68
            sf2.f1 r9 = (sf2.f1) r9
            goto L69
        L68:
            r9 = r0
        L69:
            if (r9 != 0) goto L6c
            return
        L6c:
            boolean r5 = r9.f355340h
            if (r5 == 0) goto L94
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_FORWARD_GUIDE_LONG_SYNC
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
            r5.x(r6, r7)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "onMediaLongClick USERINFO_FINDER_LIVE_FEED_FORWARD_GUIDE_LONG_SYNC:"
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r0)
            r9.f355340h = r1
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.l8.G3(android.view.View):void");
    }

    @Override // u42.c
    public void I3() {
        View viewS3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        IListener iListener = this.f353114f;
        if (iListener != null) {
            iListener.dead();
        }
        this.f353114f = null;
        v42.e eVar = (v42.e) B3(v42.e.class);
        View viewR3 = eVar != null ? ((v32.l) eVar).R3() : null;
        if (viewR3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewR3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewR3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewR3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v42.e eVar2 = (v42.e) B3(v42.e.class);
        View viewS32 = eVar2 != null ? ((v32.l) eVar2).S3() : null;
        if (viewS32 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewS32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS32.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewS32, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v42.e eVar3 = (v42.e) B3(v42.e.class);
        if (eVar3 != null && (viewS3 = ((v32.l) eVar3).S3()) != null && (viewPropertyAnimatorAnimate = viewS3.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        O3(null);
        e2 e2Var = (e2) A3(e2.class);
        if (e2Var != null) {
            e2Var.N3(42);
        }
    }

    public final boolean M3() {
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        bz3 bz3Var;
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (object_extend = feedObject2.getObject_extend()) == null || (bz3Var = (bz3) object_extend.getCustom(44)) == null || !bz3Var.getBoolean(1)) ? false : true;
    }

    public final void N3(View view, sf2.f1 f1Var, boolean z16) {
        View viewP3;
        View viewP32;
        le2 le2Var;
        se2 se2Var;
        TextView textView = null;
        if (z16) {
            view.setOnClickListener(new f8(this, f1Var, view));
        } else {
            view.setOnClickListener(null);
        }
        zd2 object_extend = f1Var.getFeedObject().getFeedObject().getObject_extend();
        int integer = (object_extend == null || (le2Var = (le2) object_extend.getCustom(12)) == null || (se2Var = (se2) le2Var.getCustom(10)) == null) ? 0 : se2Var.getInteger(1);
        v42.e eVar = (v42.e) B3(v42.e.class);
        TextView textView2 = (eVar == null || (viewP32 = ((v32.l) eVar).P3()) == null) ? null : (TextView) viewP32.findViewById(R.id.i1g);
        if (textView2 != null) {
            textView2.setText((!z16 || integer <= 0) ? view.getContext().getString(R.string.njo) : com.tencent.mm.plugin.finder.assist.w2.g(2, integer));
        }
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.h6i);
        v42.e eVar2 = (v42.e) B3(v42.e.class);
        if (eVar2 != null && (viewP3 = ((v32.l) eVar2).P3()) != null) {
            textView = (TextView) viewP3.findViewById(R.id.i1g);
        }
        if (z16) {
            return;
        }
        int iD = is4.a.d(weImageView.getContext(), R.color.f35821mr);
        weImageView.setIconColor(iD);
        if (textView != null) {
            textView.setTextColor(iD);
        }
    }

    public final void O3(sf2.f1 f1Var) {
        FinderItem feedObject;
        FinderObject feedObject2;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353113e, "[stopLiveLikePolling], id = ".concat(ah0.v.t((f1Var == null || (feedObject = f1Var.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? 0L : feedObject2.getId())), null);
        e2 e2Var = (e2) A3(e2.class);
        if (e2Var != null) {
            e2Var.N3(42);
        }
    }

    public final void P3(FinderObject finderObject, se2 se2Var) {
        le2 le2Var;
        se2 se2Var2;
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend != null && (le2Var = (le2) object_extend.getCustom(12)) != null && (se2Var2 = (se2) le2Var.getCustom(10)) != null && se2Var != null) {
            se2Var2.set(1, Integer.valueOf(se2Var.getInteger(1)));
            se2Var2.set(2, Integer.valueOf(se2Var.getInteger(2)));
            se2Var2.set(4, Integer.valueOf(se2Var.getInteger(4)));
            se2Var2.set(5, (ff2) se2Var.getCustom(5));
        }
        if (se2Var != null) {
            finderObject.setLikeCount(se2Var.getInteger(1));
            finderObject.setFriendLikeCount(se2Var.getInteger(2));
            finderObject.setForwardCount(se2Var.getInteger(4));
        }
    }

    public final void Q3(FinderObject finderObject, se2 se2Var) {
        le2 le2Var;
        se2 se2Var2;
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend != null && (le2Var = (le2) object_extend.getCustom(12)) != null && (se2Var2 = (se2) le2Var.getCustom(10)) != null && se2Var != null) {
            se2Var2.set(0, Integer.valueOf(se2Var.getInteger(0)));
            se2Var2.set(5, (ff2) se2Var.getCustom(5));
        }
        if (se2Var != null) {
            finderObject.setLikeFlag(se2Var.getInteger(0));
        }
    }

    public final void R3(FinderObject finderObject, se2 se2Var) {
        le2 le2Var;
        se2 se2Var2;
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend != null && (le2Var = (le2) object_extend.getCustom(12)) != null && (se2Var2 = (se2) le2Var.getCustom(10)) != null && se2Var != null) {
            se2Var2.set(3, se2Var.getList(3));
            se2Var2.set(5, (ff2) se2Var.getCustom(5));
        }
        if (se2Var != null) {
            finderObject.setLikeList(se2Var.getList(3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveStart(wq4.v61 r8) {
        /*
            r7 = this;
            u42.g r8 = r7.f369882d
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r8 = r8.f369889h
            boolean r0 = r8 instanceof sf2.f1
            r1 = 0
            if (r0 == 0) goto Lc
            sf2.f1 r8 = (sf2.f1) r8
            goto Ld
        Lc:
            r8 = r1
        Ld:
            if (r8 != 0) goto L10
            return
        L10:
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r8.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.getFeedObject()
            wq4.zd2 r0 = r0.getObject_extend()
            r2 = 0
            if (r0 == 0) goto L31
            r3 = 44
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            wq4.bz3 r0 = (wq4.bz3) r0
            if (r0 == 0) goto L31
            boolean r0 = r0.getBoolean(r2)
            r3 = 1
            if (r0 != r3) goto L31
            goto L32
        L31:
            r3 = r2
        L32:
            if (r3 == 0) goto Ldf
            r7.O3(r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "[startLiveLikePolling], id = "
            r0.<init>(r3)
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r8.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.getFeedObject()
            long r3 = r3.getId()
            java.lang.String r3 = ah0.v.t(r3)
            r0.append(r3)
            java.lang.String r3 = ", pollingData = "
            r0.append(r3)
            wq4.se2 r3 = r7.f353115g
            if (r3 == 0) goto L60
            org.json.JSONObject r3 = ah0.b0.g(r3)
            if (r3 != 0) goto L62
        L60:
            java.lang.String r3 = "null"
        L62:
            r0.append(r3)
            java.lang.String r3 = " data = "
            r0.append(r3)
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r8.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.getFeedObject()
            wq4.zd2 r3 = r3.getObject_extend()
            r4 = 10
            r5 = 12
            if (r3 == 0) goto L91
            com.tencent.mm.protobuf.f r3 = r3.getCustom(r5)
            wq4.le2 r3 = (wq4.le2) r3
            if (r3 == 0) goto L91
            com.tencent.mm.protobuf.f r3 = r3.getCustom(r4)
            wq4.se2 r3 = (wq4.se2) r3
            if (r3 == 0) goto L91
            org.json.JSONObject r3 = ah0.b0.g(r3)
            goto L92
        L91:
            r3 = r1
        L92:
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = r7.f353113e
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            java.lang.Class<s72.e2> r0 = s72.e2.class
            u42.c r0 = r7.A3(r0)
            s72.e2 r0 = (s72.e2) r0
            if (r0 == 0) goto Le2
            wq4.x56 r3 = new wq4.x56
            r3.<init>()
            wq4.se2 r6 = r7.f353115g
            if (r6 != 0) goto Lce
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r8.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r6 = r6.getFeedObject()
            wq4.zd2 r6 = r6.getObject_extend()
            if (r6 == 0) goto Lcf
            com.tencent.mm.protobuf.f r5 = r6.getCustom(r5)
            wq4.le2 r5 = (wq4.le2) r5
            if (r5 == 0) goto Lcf
            com.tencent.mm.protobuf.f r1 = r5.getCustom(r4)
            wq4.se2 r1 = (wq4.se2) r1
            goto Lcf
        Lce:
            r1 = r6
        Lcf:
            r3.set(r2, r1)
            s72.k8 r1 = new s72.k8
            java.lang.Class<wq4.y56> r2 = wq4.y56.class
            r1.<init>(r7, r8, r2)
            r8 = 42
            r0.M3(r8, r3, r1)
            goto Le2
        Ldf:
            r7.O3(r8)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.l8.onLiveStart(wq4.v61):void");
    }
}
