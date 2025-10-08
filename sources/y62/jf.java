package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import wq4.gk1;
import wq4.hu1;
import wq4.ny2;
import wq4.q04;
import wq4.v61;

/* loaded from: classes3.dex */
public final class jf extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431012m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f431013n;

    /* renamed from: o, reason: collision with root package name */
    public ny2 f431014o;

    /* renamed from: p, reason: collision with root package name */
    public int f431015p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431012m = "LiveGameModePreviewController";
        this.f431015p = -1;
    }

    public final oe2.l1 N3(String str) {
        q04 q04Var = new q04();
        String str2 = str == null ? "" : str;
        Pattern patternCompile = Pattern.compile("&?token=[^&]*");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str2).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(strReplaceAll.getBytes()));
        q04Var.set(0, str);
        q04Var.set(1, str);
        String strK = j42.k.k(strReplaceAll);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        return new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
    }

    public final Bitmap O3() {
        return this.f431013n;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099 A[PHI: r0
  0x0099: PHI (r0v9 java.lang.String) = (r0v7 java.lang.String), (r0v11 java.lang.String) binds: [B:36:0x008a, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String P3(wq4.ny2 r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getGameBgUrl live_cover_url="
            r0.<init>(r1)
            r1 = 3
            com.tencent.mm.protobuf.f r2 = r8.getCustom(r1)
            wq4.sx2 r2 = (wq4.sx2) r2
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L17
            java.lang.String r2 = r2.getString(r3)
            goto L18
        L17:
            r2 = r4
        L18:
            r0.append(r2)
            java.lang.String r2 = ", default_live_cover_url = "
            r0.append(r2)
            com.tencent.mm.protobuf.f r2 = r8.getCustom(r3)
            wq4.zw2 r2 = (wq4.zw2) r2
            r5 = 9
            if (r2 == 0) goto L2f
            java.lang.String r2 = r2.getString(r5)
            goto L30
        L2f:
            r2 = r4
        L30:
            r0.append(r2)
            java.lang.String r2 = ", icon_url = "
            r0.append(r2)
            com.tencent.mm.protobuf.f r2 = r8.getCustom(r3)
            wq4.zw2 r2 = (wq4.zw2) r2
            r6 = 2
            if (r2 == 0) goto L46
            java.lang.String r2 = r2.getString(r6)
            goto L47
        L46:
            r2 = r4
        L47:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = r7.f431012m
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)
            com.tencent.mm.protobuf.f r0 = r8.getCustom(r1)
            wq4.sx2 r0 = (wq4.sx2) r0
            r1 = 0
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.getString(r3)
            if (r0 == 0) goto L71
            int r2 = r0.length()
            if (r2 <= 0) goto L6a
            r2 = r3
            goto L6b
        L6a:
            r2 = r1
        L6b:
            if (r2 == 0) goto L6e
            goto L6f
        L6e:
            r0 = r4
        L6f:
            if (r0 != 0) goto L99
        L71:
            com.tencent.mm.protobuf.f r0 = r8.getCustom(r3)
            wq4.zw2 r0 = (wq4.zw2) r0
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.getString(r5)
            if (r0 == 0) goto L89
            int r2 = r0.length()
            if (r2 <= 0) goto L86
            r1 = r3
        L86:
            if (r1 == 0) goto L89
            goto L8a
        L89:
            r0 = r4
        L8a:
            if (r0 != 0) goto L99
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r3)
            wq4.zw2 r8 = (wq4.zw2) r8
            if (r8 == 0) goto L9a
            java.lang.String r4 = r8.getString(r6)
            goto L9a
        L99:
            r4 = r0
        L9a:
            if (r4 != 0) goto L9e
            java.lang.String r4 = ""
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.jf.P3(wq4.ny2):java.lang.String");
    }

    public final void Q3(String str) {
        gj0.c cVarA;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431012m, "onGameChange bitmapUrl=" + str, null);
        boolean zR3 = ((zd2.x0) business(zd2.x0.class)).R3();
        d05.u uVar = d05.u.f207372a;
        if (zR3) {
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).P).getValue());
            String strA = com.tencent.mm.ui.tools.ub.a(str, "andblur=true");
            kotlin.jvm.internal.o.f(strA, "safelyUrlConcatParam(...)");
            cVarA = m1Var.a(N3(strA));
        } else {
            cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(N3(str));
        }
        bf bfVar = new bf(this);
        cVarA.getClass();
        cVarA.f247285d = bfVar;
        cVarA.f();
    }

    public final void R3(hu1 hu1Var) {
        int i16;
        View viewF3 = F3(R.id.opb);
        if (viewF3 == null) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.T1(hu1Var) || ((zd2.x0) business(zd2.x0.class)).R3()) {
            if (this.f431015p == -1) {
                this.f431015p = com.tencent.mm.ui.nk.c(B3());
            }
            View viewF32 = F3(R.id.opb);
            if (viewF32 != null) {
                k4Var.g(this.f431012m, viewF32, false, false, this.f431015p);
            }
            i16 = 0;
        } else {
            i16 = 8;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGameModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/controller/LiveGameModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S3() {
        hu1 hu1Var;
        String string;
        boolean zP4 = ((zd2.v0) business(zd2.v0.class)).P4();
        boolean zR3 = ((zd2.x0) business(zd2.x0.class)).R3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f431012m, "#setupCoverForScreenCastGame isLiveBefore=" + zP4 + " isScreenCastGameMode=" + zR3, null);
        if (zP4 || !zR3 || (hu1Var = ((zd2.x0) business(zd2.x0.class)).f444318r) == null) {
            return;
        }
        ny2 ny2Var = this.f431014o;
        if (ny2Var != null) {
            R3(hu1Var);
            Q3(P3(ny2Var));
            return;
        }
        gk1 gk1Var = ((zd2.v0) business(zd2.v0.class)).f444216s2;
        if (gk1Var == null || (string = gk1Var.getString(2)) == null) {
            return;
        }
        String str = string.length() > 0 ? string : null;
        if (str != null) {
            ma5.g gVarJ = new i62.v(str, 0, false, null, false, null, 60, null).j();
            gVarJ.m((MMActivity) B3());
            gVarJ.K(new Cif(this, str, hu1Var));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431012m, "#onLiveStart", null);
        S3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431012m, "#onViewMount", null);
        ld2.u.p(this, null, null, new df(this, null), 3, null);
        ld2.u.p(this, null, null, new ff(this, null), 3, null);
        ld2.u.p(this, null, null, new hf(this, null), 3, null);
        S3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
    }
}
