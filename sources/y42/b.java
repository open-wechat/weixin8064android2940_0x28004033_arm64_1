package y42;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.TouchableLayout;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t42.j7;
import t42.z7;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class b extends r {

    /* renamed from: m */
    public long f429480m;

    /* renamed from: n */
    public long f429481n;

    /* renamed from: o */
    public long f429482o;

    /* renamed from: q */
    public a f429484q;

    /* renamed from: r */
    public a f429485r;

    /* renamed from: u */
    public boolean f429488u;

    /* renamed from: v */
    public boolean f429489v;

    /* renamed from: w */
    public boolean f429490w;

    /* renamed from: p */
    public final List f429483p = new ArrayList();

    /* renamed from: s */
    public final List f429486s = ph5.c0.k(5, 58, 2, 1, 52);

    /* renamed from: t */
    public final List f429487t = ph5.c0.i(".ui.AppBrandPluginUI", ".launching.AppBrandLaunchProxyUI", ".ui.SnsAdNativeLandingPagesPreviewUI");

    /* JADX WARN: Code restructure failed: missing block: B:401:0x01d3, code lost:
    
        if ((r6 != null && r6.getNative_type() == 34) != false) goto L402;
     */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0392  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(c75.s0 r51, android.view.View r52, y42.l0 r53, int r54) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.b.B(c75.s0, android.view.View, y42.l0, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:350:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(android.view.View r62, y42.l0 r63, java.lang.String r64) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.b.C(android.view.View, y42.l0, java.lang.String):void");
    }

    public final void D(View view, j0 j0Var) {
        if (j0Var.f429581l <= 0 || j0Var.f429582m <= 0) {
            Integer numValueOf = Integer.valueOf(view.getMeasuredWidth());
            Integer numValueOf2 = Integer.valueOf(view.getMeasuredHeight());
            j0Var.f429581l = numValueOf.intValue();
            j0Var.f429582m = numValueOf2.intValue();
        }
    }

    @Override // y42.k, y42.u2
    public void a(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ((ArrayList) this.f429483p).add(Integer.valueOf(i16));
    }

    @Override // y42.k, y42.u2
    public void f(c75.s0 holder, View jumpView, l0 infoEx, g42.f event) {
        a aVar;
        a aVar2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(event, "event");
        super.f(holder, jumpView, infoEx, event);
        long j16 = event.f258917b;
        int i16 = event.f236016d;
        if (i16 == 1) {
            a aVar3 = this.f429484q;
            if (aVar3 == null) {
                aVar3 = new a(event.f236022j);
                this.f429485r = aVar3;
            }
            aVar = aVar3.f429471a == event.f236022j ? aVar3 : null;
            if (aVar != null) {
                aVar.f429472b = j16;
                return;
            }
            return;
        }
        if (i16 == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f429482o < 500) {
                return;
            }
            this.f429482o = jCurrentTimeMillis;
            a aVar4 = this.f429484q;
            if (aVar4 != null) {
                aVar = aVar4.f429471a == event.f236022j ? aVar4 : null;
                if (aVar != null) {
                    aVar.f429474d++;
                    return;
                }
                return;
            }
            return;
        }
        if (i16 == 3) {
            a aVar5 = this.f429484q;
            if (aVar5 != null) {
                aVar = aVar5.f429471a == event.f236022j ? aVar5 : null;
                if (aVar != null) {
                    aVar.f429475e.add(Integer.valueOf(event.f236020h));
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 6) {
            if (i16 == 11 && (aVar2 = this.f429484q) != null) {
                aVar = aVar2.f429471a == event.f236022j ? aVar2 : null;
                if (aVar != null) {
                    long j17 = aVar.f429472b;
                    if (j17 > 0) {
                        aVar.f429473c += j16 - j17;
                        aVar.f429472b = 0L;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        a aVar6 = this.f429484q;
        if (aVar6 != null) {
            aVar = aVar6.f429471a == event.f236022j ? aVar6 : null;
            if (aVar != null) {
                long j18 = aVar.f429472b;
                if (j18 > 0) {
                    aVar.f429473c += j16 - j18;
                    aVar.f429472b = 0L;
                }
            }
        }
    }

    @Override // y42.k, y42.u2
    public void g(c75.s0 holder, View jumpView, l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.g(holder, jumpView, infoEx);
        C(jumpView, infoEx, "UnFocus");
    }

    @Override // y42.k, y42.u2
    public void h(String activityName, l0 infoEx, View jumpView) {
        kotlin.jvm.internal.o.g(activityName, "activityName");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        super.h(activityName, infoEx, jumpView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdHardJumperEventHandler", "startActivity, activityName=".concat(activityName), null);
        Iterator it = this.f429487t.iterator();
        while (it.hasNext()) {
            if (wk5.n0.y(activityName, (String) it.next(), false)) {
                this.f429490w = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0100  */
    @Override // y42.r, y42.k, y42.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(c75.s0 r51, android.view.View r52, y42.l0 r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.b.i(c75.s0, android.view.View, y42.l0):void");
    }

    @Override // y42.k, y42.u2
    public void j(View jumpView, l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.j(jumpView, infoEx);
        C(jumpView, infoEx, "OnPause");
    }

    @Override // y42.k, y42.u2
    public void k(c75.s0 holder, View jumpView, l0 infoEx) throws JSONException {
        String str;
        Class cls;
        String str2;
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.k(holder, jumpView, infoEx);
        if (kotlin.jvm.internal.o.b(infoEx.f429619i, "timeline")) {
            k0 k0Var = infoEx.f429618h;
            j0 j0Var = k0Var instanceof j0 ? (j0) k0Var : null;
            StringBuilder sb6 = new StringBuilder("onRealShow feedId=");
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            sb6.append(baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null);
            sb6.append(" isSkipNextRealShow=");
            sb6.append(this.f429489v);
            sb6.append(", cache=");
            sb6.append(j0Var);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdHardJumperEventHandler", sb6.toString(), null);
            if (j0Var == null) {
                return;
            }
            Context context = jumpView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
            long itemId = baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSkipNextRealShow", this.f429489v);
            d05.u uVar = d05.u.f207372a;
            Context context2 = jumpView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var = (com.tencent.mm.plugin.finder.viewmodel.component.x1) uVar.b(context2).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
            if (x1Var != null) {
                str = "getContext(...)";
                cls = com.tencent.mm.plugin.finder.viewmodel.component.x1.class;
                x1Var.B3(itemId, "reportStartExpose-component", jSONObject, j0Var.f429667i);
            } else {
                str = "getContext(...)";
                cls = com.tencent.mm.plugin.finder.viewmodel.component.x1.class;
            }
            if (this.f429489v) {
                this.f429489v = false;
                return;
            }
            if (this.f429480m <= 0) {
                this.f429480m = SystemClock.uptimeMillis();
            }
            z7 z7Var = infoEx.f429606J;
            boolean z16 = z7Var != null ? z7Var.f361404a : false;
            D(jumpView, j0Var);
            Context context3 = jumpView.getContext();
            String str3 = str;
            kotlin.jvm.internal.o.f(context3, str3);
            jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
            if (jzVar2 == null || (str2 = jzVar2.f126832o) == null) {
                str2 = "";
            }
            String str4 = str2;
            Context context4 = jumpView.getContext();
            kotlin.jvm.internal.o.f(context4, str3);
            j7 j7Var = (j7) uVar.b(context4).e(j7.class);
            long j16 = j7Var != null ? j7Var.f361025y : 0L;
            String str5 = this.f429682j;
            int i17 = kotlin.jvm.internal.o.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str5) ? 2 : kotlin.jvm.internal.o.b("TWO_FLOW", str5) ? 4 : kotlin.jvm.internal.o.b("single_comment", str5) ? 5 : 1;
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            Context context5 = jumpView.getContext();
            kotlin.jvm.internal.o.f(context5, str3);
            lf0.g gVar = j0Var.f429664f;
            int i18 = j0Var.f429581l;
            int i19 = j0Var.f429582m;
            int i26 = TouchableLayout.f200170d;
            int i27 = TouchableLayout.f200171e;
            String str6 = j0Var.f429668j;
            long j17 = j0Var.f429667i;
            int i28 = infoEx.f429632v;
            z7 z7Var2 = infoEx.f429606J;
            boolean z17 = z7Var2 != null && z7Var2.f361406c == 2;
            int i29 = infoEx.f429633w;
            boolean z18 = infoEx.f429634x;
            int i36 = infoEx.f429635y;
            Object obj = holder.f20435i;
            BaseFinderFeed baseFinderFeed3 = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            f3.Sf(f3Var, context5, itemId, i16, 0, str4, false, false, gVar, i18, i19, 0, i26, i27, str6, j17, j16, i17, 0, 0, 0, 0, null, z16, i28, z17, i29, z18, i36, 0, null, (baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (object_extend = feedObject2.getObject_extend()) == null) ? null : (zc2) object_extend.getCustom(4), 0.0f, null, -1606549504, 1, null);
            Context context6 = jumpView.getContext();
            kotlin.jvm.internal.o.f(context6, str3);
            com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var2 = (com.tencent.mm.plugin.finder.viewmodel.component.x1) uVar.b(context6).e(cls);
            if (x1Var2 != null) {
                BaseFinderFeed baseFinderFeed4 = infoEx.f429616f;
                x1Var2.f128243e.put(Long.valueOf(baseFinderFeed4 != null ? baseFinderFeed4.getItemId() : 0L), Boolean.TRUE);
            }
        }
    }

    @Override // y42.k
    public void r(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.r(holder, jumpView, infoEx);
        infoEx.G = false;
        infoEx.H = false;
    }

    @Override // y42.r, y42.k
    public void s(c75.s0 holder, View jumpView, l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.s(holder, jumpView, infoEx);
        StringBuilder sb6 = new StringBuilder("onClickDo feedId=");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        sb6.append(baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdHardJumperEventHandler", sb6.toString(), null);
        B(holder, jumpView, infoEx, 0);
    }
}
