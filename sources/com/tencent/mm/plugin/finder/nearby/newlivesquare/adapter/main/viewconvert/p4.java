package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.qa;
import java.util.LinkedList;
import java.util.List;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes2.dex */
public final class p4 extends c75.r {

    /* renamed from: n */
    public static final i4 f114938n = new i4(null);

    /* renamed from: e */
    public final boolean f114939e;

    /* renamed from: f */
    public final int f114940f;

    /* renamed from: g */
    public final float f114941g;

    /* renamed from: h */
    public final rg2.j f114942h;

    /* renamed from: i */
    public final di5.p f114943i;

    /* renamed from: m */
    public ViewGroup f114944m;

    public p4(boolean z16, int i16, float f16, rg2.j jVar, di5.p jumProfileCallback) {
        kotlin.jvm.internal.o.g(jumProfileCallback, "jumProfileCallback");
        this.f114939e = z16;
        this.f114940f = i16;
        this.f114941g = f16;
        this.f114942h = jVar;
        this.f114943i = jumProfileCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c64;
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x055f  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r23, c75.c r24, int r25, int r26, boolean r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 1383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.p4.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("RelatedLivingConvert", "#onViewRecycled holder=" + holder, null);
        o(holder);
    }

    public final void n(c75.s0 s0Var, q04 q04Var, ug2.h0 h0Var) {
        String string;
        String string2;
        String string3;
        String strConcat;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media3;
        FinderMedia finderMedia3;
        ImageView imageView = (ImageView) s0Var.n(R.id.o70);
        s0Var.n(R.id.icp);
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("RelatedLivingConvert", "bindCover return for thumbIv is null.", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.j8k);
        int i16 = this.f114940f;
        float f16 = this.f114941g;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i17 = (int) (i16 * 0.66666d * f16);
        layoutParams.height = i17;
        imageView.setLayoutParams(layoutParams);
        viewGroup.getLayoutParams().height = i17;
        ViewGroup viewGroup2 = this.f114944m;
        ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i16;
        }
        ViewGroup viewGroup3 = this.f114944m;
        ViewGroup.LayoutParams layoutParams3 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (f16 * i16);
        }
        ImageView imageView2 = (ImageView) s0Var.n(R.id.lt1);
        imageView2.getLayoutParams().height = layoutParams.height / 3;
        ImageView imageView3 = (ImageView) s0Var.n(R.id.lt2);
        imageView3.getLayoutParams().height = layoutParams.height / 3;
        ImageView imageView4 = (ImageView) s0Var.n(R.id.lt3);
        imageView4.getLayoutParams().height = layoutParams.height / 3;
        FinderObject finderObject = (FinderObject) ph5.n0.Y(h0Var.f372850t, 0);
        if (finderObject == null || (objectDesc3 = finderObject.getObjectDesc()) == null || (media3 = objectDesc3.getMedia()) == null || (finderMedia3 = (FinderMedia) ph5.n0.X(media3)) == null) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(finderMedia3.getThumbUrl());
            String thumb_url_token = finderMedia3.getThumb_url_token();
            boolean z16 = x8.f182599a;
            if (thumb_url_token == null) {
                thumb_url_token = "";
            }
            sb6.append(thumb_url_token);
            string = sb6.toString();
        }
        List list = h0Var.f372850t;
        FinderObject finderObject2 = (FinderObject) ph5.n0.Y(list, 1);
        if (finderObject2 == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (media2 = objectDesc2.getMedia()) == null || (finderMedia2 = (FinderMedia) ph5.n0.X(media2)) == null) {
            string2 = null;
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(finderMedia2.getThumbUrl());
            String thumb_url_token2 = finderMedia2.getThumb_url_token();
            boolean z17 = x8.f182599a;
            if (thumb_url_token2 == null) {
                thumb_url_token2 = "";
            }
            sb7.append(thumb_url_token2);
            string2 = sb7.toString();
        }
        FinderObject finderObject3 = (FinderObject) ph5.n0.Y(list, 2);
        if (finderObject3 == null || (objectDesc = finderObject3.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
            string3 = null;
        } else {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(finderMedia.getThumbUrl());
            String thumb_url_token3 = finderMedia.getThumb_url_token();
            boolean z18 = x8.f182599a;
            if (thumb_url_token3 == null) {
                thumb_url_token3 = "";
            }
            sb8.append(thumb_url_token3);
            string3 = sb8.toString();
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.w wVar = new oe2.w(string, null, 2, null);
        oe2.o1 o1Var = oe2.o1.f319037s;
        dVarE.c(wVar, imageView2, p1Var.h(o1Var));
        p1Var.e().c(new oe2.w(string2, null, 2, null), imageView3, p1Var.h(o1Var));
        p1Var.e().c(new oe2.w(string3, null, 2, null), imageView4, p1Var.h(o1Var));
        String strConcat2 = h0Var.f381533q;
        String str = strConcat2 == null ? "" : strConcat2;
        if (x8.K0(str)) {
            if (strConcat2 == null) {
                String string4 = q04Var.getString(16);
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = q04Var.getString(20);
                if (string5 == null) {
                    string5 = "";
                }
                strConcat2 = string4.concat(string5);
            }
            str = strConcat2;
        }
        if (x8.K0(str)) {
            String string6 = q04Var.getString(1);
            if (string6 == null) {
                string6 = "";
            }
            String string7 = q04Var.getString(19);
            strConcat = string6.concat(string7 != null ? string7 : "");
        } else {
            strConcat = str;
        }
        jp1 liveInfo = h0Var.getFeedObject().getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            p1Var.e().c(new oe2.z3(strConcat, f40.f119621e), imageView, this.f114939e ? p1Var.h(oe2.o1.f319041w) : p1Var.h(oe2.o1.f319025d));
            return;
        }
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.ye((qa) mVarC, imageView, strConcat, 0, 4, null);
    }

    public final void o(c75.s0 s0Var) {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof j4) && (activityLifecycleCallbacks = ((j4) obj).f114824a) != null) {
            Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }
        s0Var.f20434h = null;
    }
}
