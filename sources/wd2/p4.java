package wd2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dz0.na;
import pp2.m7;
import pp2.n7;
import wq4.ic2;

/* loaded from: classes.dex */
public final class p4 extends UIComponent implements com.tencent.mm.modelbase.u0, n7 {

    /* renamed from: d */
    public final String f391022d;

    /* renamed from: e */
    public final int f391023e;

    /* renamed from: f */
    public final int f391024f;

    /* renamed from: g */
    public final int f391025g;

    /* renamed from: h */
    public final int f391026h;

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.i1 f391027i;

    /* renamed from: m */
    public ic2 f391028m;

    /* renamed from: n */
    public String f391029n;

    /* renamed from: o */
    public di5.r f391030o;

    /* renamed from: p */
    public di5.a f391031p;

    /* renamed from: q */
    public m7 f391032q;

    /* renamed from: r */
    public final kd2.g0 f391033r;

    /* renamed from: s */
    public kotlinx.coroutines.e1 f391034s;

    /* renamed from: t */
    public Intent f391035t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f391022d = "FinderLivePostUIC";
        this.f391023e = 10001;
        this.f391024f = 10002;
        this.f391025g = CodecError.CONFIG_SURFACE_NULL;
        this.f391026h = CodecError.CONFIG_SURFACE_NOT_VALID;
        this.f391029n = "";
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        this.f391033r = new kd2.g0((MMFragmentActivity) activity2, 0, 0L, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0404  */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void B3(wd2.p4 r38, int r39, int r40, kd2.h r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.p4.B3(wd2.p4, int, int, kd2.h):void");
    }

    public void C3(Intent intent, boolean z16) {
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j(this.f391022d, "FinderLive.entrance,live btn click ignoreSheet=" + z16, null);
        this.f391035t = intent;
        if (!com.tencent.mm.sdk.platformtools.w4.s(getActivity())) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getActivity());
            r1Var.g(getActivity().getResources().getString(R.string.dls));
            r1Var.n(getActivity().getResources().getString(R.string.vi));
            r1Var.l(i4.f390907a);
            r1Var.o();
            return;
        }
        if (x8.K0(np2.c.e(getContext()))) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_router_to_profile", false);
            intent2.putExtra("key_create_scene", 3);
            ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).ob(getContext(), getIntent());
            z17 = false;
        } else {
            z17 = true;
        }
        if (z17) {
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            if (bVarV2 != null && bVarV2.E0()) {
                md2.j4.f304079a.O();
            } else {
                d05.e.launchUI$default(this, null, null, new h4(this, z16, intent != null ? intent.getIntExtra("POST_BTN_CLICK_SCENE_KEY", 0) : 0, null), 3, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3(wq4.ic2 r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L47
            r1 = 20
            java.util.LinkedList r1 = r6.getList(r1)
            if (r1 == 0) goto L47
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()
            r3 = r2
            wq4.tz4 r3 = (wq4.tz4) r3
            r4 = 1
            com.tencent.mm.protobuf.f r3 = r3.getCustom(r4)
            com.tencent.mm.protocal.protobuf.FinderContact r3 = (com.tencent.mm.protocal.protobuf.FinderContact) r3
            if (r3 == 0) goto L2a
            java.lang.String r3 = r3.getUsername()
            goto L2b
        L2a:
            r3 = r0
        L2b:
            android.app.Activity r4 = r5.getContext()
            java.lang.String r4 = np2.c.e(r4)
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            if (r3 == 0) goto Lf
            goto L3b
        L3a:
            r2 = r0
        L3b:
            wq4.tz4 r2 = (wq4.tz4) r2
            if (r2 == 0) goto L47
            r1 = 5
            com.tencent.mm.protobuf.f r1 = r2.getCustom(r1)
            wq4.gu2 r1 = (wq4.gu2) r1
            goto L48
        L47:
            r1 = r0
        L48:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "setPrepareResp wxaShopInfo appId:"
            r2.<init>(r3)
            if (r1 == 0) goto L57
            r3 = 0
            java.lang.String r1 = r1.getString(r3)
            goto L58
        L57:
            r1 = r0
        L58:
            r2.append(r1)
            r1 = 44
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = r5.f391022d
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            r5.f391028m = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.p4.D3(wq4.ic2):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        rg0.j1.d().a(6653, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f391022d, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        di5.r rVar = this.f391030o;
        if (rVar != null) {
            rVar.E(Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var instanceof g32.t4 ? (g32.t4) n1Var : null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        rg0.j1.d().s(6653, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f391022d = "FinderLivePostUIC";
        this.f391023e = 10001;
        this.f391024f = 10002;
        this.f391025g = CodecError.CONFIG_SURFACE_NULL;
        this.f391026h = CodecError.CONFIG_SURFACE_NOT_VALID;
        this.f391029n = "";
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        this.f391033r = new kd2.g0((MMFragmentActivity) activity, 0, 0L, 6, null);
    }
}
