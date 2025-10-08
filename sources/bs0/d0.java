package bs0;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.MJMaasVersion;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateSnsFeedInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.i5;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.mj_template.sns.compose.widget.x4;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import dz0.w6;
import fk2.k2;
import j1.d5;
import j1.p4;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ls0.g5;
import org.json.JSONException;
import os0.l2;
import pp2.f5;
import rg0.j1;
import wq4.a72;
import wq4.bb2;
import wq4.v64;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class d0 extends as0.y {
    public final u2 A;

    /* renamed from: o */
    public gi3.c f17600o;

    /* renamed from: p */
    public boolean f17601p;

    /* renamed from: q */
    public final Intent f17602q;

    /* renamed from: r */
    public final String f17603r;

    /* renamed from: s */
    public final oh5.g f17604s;

    /* renamed from: t */
    public final oh5.g f17605t;

    /* renamed from: u */
    public final oh5.g f17606u;

    /* renamed from: v */
    public final u2 f17607v;

    /* renamed from: w */
    public final oh5.g f17608w;

    /* renamed from: x */
    public final t f17609x;

    /* renamed from: y */
    public final l7 f17610y;

    /* renamed from: z */
    public final oh5.g f17611z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f17602q = new Intent();
        StringBuilder sb6 = new StringBuilder();
        rg0.m mVarB = j1.b();
        sb6.append(rj.v.a(mVarB != null ? mVarB.h() : 0));
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        this.f17603r = sb6.toString();
        this.f17604s = oh5.h.a(y.f17700d);
        oh5.i iVar = oh5.i.f319905f;
        this.f17605t = oh5.h.b(iVar, new r(this));
        this.f17606u = oh5.h.b(iVar, new v(this));
        this.f17607v = r4.c(Boolean.TRUE, null, 2, null);
        this.f17608w = oh5.h.b(iVar, new s(this));
        this.f17609x = new t(this, activity);
        l7 l7Var = new l7(getMainScope(), ph5.p0.f327427d, ph5.b0.c(x4.f66211e), false, false, false, false, 64, null);
        l7Var.f65971k = new c0(this, null);
        this.f17610y = l7Var;
        this.f17611z = oh5.h.a(new u(this));
        this.A = r4.c(0, null, 2, null);
    }

    public static final void I3(d0 d0Var) {
        l7 l7Var = d0Var.f17610y;
        l5 l5Var = (l5) ph5.n0.Y(l7Var.b(), 1);
        if (l5Var != null) {
            l7Var.e(l5Var.f65955a);
            d0Var.O3(true, false);
        }
        super.g1();
    }

    @Override // d05.o
    public Intent A3() {
        return K3().f65664f ? this.f17602q : getIntent();
    }

    @Override // as0.y
    public oh5.l B3() {
        d5 d5Var;
        MJMusicInfo mJMusicInfo;
        String strA = this.f17610y.a();
        es0.b1 b1Var = this.f8906h;
        String musicID = (b1Var == null || (d5Var = b1Var.f223351b) == null || (mJMusicInfo = (MJMusicInfo) d5Var.getValue()) == null) ? null : mJMusicInfo.getMusicID();
        if (musicID == null) {
            musicID = "";
        }
        return new oh5.l(strA, musicID);
    }

    @Override // as0.y
    public void D3() {
        ComponentCallbacks2 context = getContext();
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar != null) {
            if (J3()) {
                Activity context2 = getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context2).c(os0.l.class))).f65685o = false;
            } else {
                int iYa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_recomend_fallback_type, v55.y.RepairerConfig_Maas_FinderFallBack_Int, 0);
                m2.j("FinderMaasXConfigImpl", "finder fallback " + iYa, null);
                if (iYa == 2) {
                    Activity context3 = getContext();
                    kotlin.jvm.internal.o.g(context3, "context");
                    d05.z zVar2 = d05.z.f207384a;
                    if (!(context3 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((MaasSdkUIC) ((os0.l) zVar2.a((AppCompatActivity) context3).c(os0.l.class))).f65685o = false;
                    kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new q(this, null), 3, null);
                } else {
                    Activity context4 = getContext();
                    kotlin.jvm.internal.o.g(context4, "context");
                    d05.z zVar3 = d05.z.f207384a;
                    if (!(context4 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    androidx.lifecycle.j0 j0Var = ((MaasSdkUIC) ((os0.l) zVar3.a((AppCompatActivity) context4).c(os0.l.class))).f65681h;
                    final l7 l7Var = this.f17610y;
                    j0Var.observe(yVar, new androidx.lifecycle.k0() { // from class: bs0.k
                        @Override // androidx.lifecycle.k0
                        public void onChanged(Object obj) {
                            List p06 = (List) obj;
                            kotlin.jvm.internal.o.g(p06, "p0");
                            l7Var.d(p06);
                        }
                    });
                    Activity context5 = getContext();
                    kotlin.jvm.internal.o.g(context5, "context");
                    if (!(context5 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((MaasSdkUIC) ((os0.l) zVar3.a((AppCompatActivity) context5).c(os0.l.class))).f65680g.observe(yVar, new l(this));
                }
            }
        }
        List list = K3().f65662d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GalleryItem$MediaItem) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        MMComposeView mMComposeView = (MMComposeView) ((oh5.n) this.f8902d).getValue();
        int iH = nk.h(mMComposeView.getContext());
        Context context6 = mMComposeView.getContext();
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        d05.z zVar4 = d05.z.f207384a;
        if (!(context6 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        mMComposeView.setContent(q1.i.c(-1637040323, true, new p(this, iH, (os0.l) zVar4.a((AppCompatActivity) context6).c(os0.l.class), arrayList2)));
    }

    @Override // as0.y
    public void E3(String path, String str) throws JSONException {
        kotlin.jvm.internal.o.g(path, "path");
        if (K3().f65664f) {
            N3(true, path);
        } else {
            super.E3(path, str);
        }
    }

    public final boolean J3() {
        String str = (String) ((oh5.n) this.f17611z).getValue();
        if (str == null || str.length() == 0) {
            bb2 bb2Var = (bb2) this.f17606u.getValue();
            String string = bb2Var != null ? bb2Var.getString(12) : null;
            if (string == null || string.length() == 0) {
                return false;
            }
        }
        return true;
    }

    public final MaasAlbumMultiTemplateRequestParams K3() {
        return (MaasAlbumMultiTemplateRequestParams) this.f17605t.getValue();
    }

    public final MMMusicManager L3() {
        return (MMMusicManager) this.f17608w.getValue();
    }

    public final void M3() {
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "launchMMEditorUI", null);
        this.f17601p = true;
        gi3.e.f247261c.f247262a = this.f17600o;
        Activity context = getContext();
        int i16 = MMRecordUI.f146413s;
        Intent intent = new Intent(context, (Class<?>) MMRecordUI.class);
        intent.putExtras(getContext().getIntent());
        Activity context2 = getContext();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context2, arrayList.toArray(), "com/tencent/mm/mj_template/album_template/multi_template/MaasAlbumMultiTemplateOverlayUIC", "launchMMEditorUI", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void N3(boolean z16, String str) throws JSONException {
        byte[] bArrC;
        String string;
        Object next;
        a72 a72Var;
        d5 d5Var;
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "performSnsPost() called with: isVideo = " + z16, null);
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = K3().f65666h;
        if (maasAlbumTemplateSnsFeedInfo == null) {
            maasAlbumTemplateSnsFeedInfo = new MaasAlbumTemplateSnsFeedInfo("", 0, null, 0L, 0L, true);
        }
        if (z16) {
            w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
            Activity context = getContext();
            String str2 = maasAlbumTemplateSnsFeedInfo.f65669d;
            int i16 = maasAlbumTemplateSnsFeedInfo.f65670e;
            a72 a72Var2 = new a72();
            byte[] bArr = maasAlbumTemplateSnsFeedInfo.f65671f;
            if (bArr == null) {
                a72Var = null;
            } else {
                try {
                    a72Var2.parseFrom(bArr);
                    a72Var = a72Var2;
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            long j16 = maasAlbumTemplateSnsFeedInfo.f65672g;
            long j17 = maasAlbumTemplateSnsFeedInfo.f65673h;
            vt2 vt2Var = new vt2();
            oh5.l lVarB3 = B3();
            vt2Var.f412819d = (String) lVarB3.f319907d;
            vt2Var.f412820e = 1;
            vt2Var.f412821f = MJMaasVersion.VERSION_NUMBER_INT_VALUE;
            vt2Var.f412823h = getIntent().getIntExtra("key_maas_entrance", 0);
            es0.b1 b1Var = this.f8906h;
            if ((b1Var == null || (d5Var = b1Var.f223353d) == null || ((Boolean) d5Var.getValue()).booleanValue()) ? false : true) {
                m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "performSnsPost has music id", null);
                vt2Var.f412825m = (String) lVarB3.f319908e;
            }
            ((rj2.p) eVar).sb(context, str, str2, i16, a72Var, j16, j17, vt2Var, this.f17602q, false);
            return;
        }
        w00.e eVar2 = (w00.e) bv4.n0.c(w00.e.class);
        Activity context2 = getContext();
        List list = K3().f65662d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GalleryItem$MediaItem) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        if (((Boolean) L3().f65646q.f223353d.getValue()).booleanValue()) {
            bArrC = null;
        } else {
            MMMusicManager mMMusicManagerL3 = L3();
            String musicID = ((MJMusicInfo) ((p4) mMMusicManagerL3.f65639g).getValue()).getMusicID();
            kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
            Integer numG = wk5.h0.g(musicID);
            int iIntValue = numG != null ? numG.intValue() : -1;
            Iterator it5 = ((ArrayList) mMMusicManagerL3.f65641i).iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (((v64) next).f412285d == iIntValue) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            bArrC = ah0.v.C((v64) next);
        }
        a72 a72Var3 = new a72();
        byte[] bArr2 = maasAlbumTemplateSnsFeedInfo.f65671f;
        if (bArr2 == null) {
            a72Var3 = null;
        } else {
            try {
                a72Var3.parseFrom(bArr2);
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
            }
        }
        long j18 = maasAlbumTemplateSnsFeedInfo.f65672g;
        long j19 = maasAlbumTemplateSnsFeedInfo.f65673h;
        rj2.p pVar = (rj2.p) eVar2;
        pVar.getClass();
        kotlin.jvm.internal.o.g(context2, "context");
        String desc = maasAlbumTemplateSnsFeedInfo.f65669d;
        kotlin.jvm.internal.o.g(desc, "desc");
        if (arrayList2.isEmpty()) {
            m2.e("FinderPublishFeatureService", "postSnsPhotosDirectly: image path list is empty", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("postSnsPhotosDirectly: desc=");
        sb6.append(desc);
        sb6.append(" videoSource=");
        sb6.append(maasAlbumTemplateSnsFeedInfo.f65670e);
        sb6.append(" location=");
        if (a72Var3 == null || (string = a72Var3.getString(3)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(' ');
        m2.j("FinderPublishFeatureService", sb6.toString(), null);
        Intent intent = new Intent();
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(4, 29, 74, intent);
        intent.putExtra("key_finder_post_router", 6);
        intent.putExtra("key_finder_post_from", 20);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(j1.b().j());
        sb7.append('_');
        boolean z17 = x8.f182599a;
        sb7.append(System.currentTimeMillis());
        String string2 = sb7.toString();
        intent.putExtra("edit_id", string2);
        intent.putExtra("post_id", string2);
        intent.putExtra("postType", 2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList2);
        intent.putExtra("postMediaList", arrayList3);
        ArrayList arrayListD = ph5.c0.d(2);
        int size = arrayList2.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayListD.add(2);
        }
        intent.putExtra("postTypeList", arrayListD);
        intent.putExtra("isLongVideoPost", false);
        intent.putExtra("saveDesc", desc);
        intent.putExtra("KEY_SHOW_FINDER_ACTION_BAR_TITLE", true);
        intent.putExtra("KEY_SNS_SERVER_FEED_ID", j18);
        intent.putExtra("KEY_SNS_LOCAL_FEED_ID", j19);
        if (bArrC != null) {
            intent.putExtra("MEDIA_EXTRA_MUSIC", bArrC);
        }
        if (a72Var3 != null) {
            pVar.sa(intent, a72Var3);
        }
        k2 k2Var = k2.f230402a;
        k2Var.V(k2Var.i(context2, 16, false));
        k2Var.A(4);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).de(context2, intent);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        pVar.vb(true, j18, strYa == null ? "" : strYa, j19, true, false);
    }

    public final void O3(boolean z16, boolean z17) {
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "switchMaasPreview() called with: maasPreview = " + z16, null);
        ((p4) this.f17607v).setValue(Boolean.valueOf(z16));
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MaasSdkUIC maasSdkUIC = (MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class));
        m2.j("MaasMultiTemplate.MaasSdkUIC", "setMaasPreview() called with: maasPreview = " + z16, null);
        maasSdkUIC.f65695y = z16;
        kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new l2(z16, maasSdkUIC, null), 3, null);
        if (K3().f65664f) {
            if (!z16) {
                getActivity().getLifecycle().a(L3());
                L3().b();
                return;
            }
            getActivity().getLifecycle().c(L3());
            MMMusicManager mMMusicManagerL3 = L3();
            mMMusicManagerL3.getClass();
            m2.j("MicroMsg.MMMusicManager", "pausePlay: ", null);
            rs0.h hVar = mMMusicManagerL3.f65642m;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    public final boolean P3(l7 l7Var) {
        return (l7Var.a().length() > 0) && !kotlin.jvm.internal.o.b(l7Var.a(), "@@no_template@@");
    }

    @Override // os0.k
    public void f(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "onSdkError ".concat(msg), null);
        M3();
        getContext().finish();
    }

    @Override // as0.y, os0.k
    public void g1() {
        if (K3().f65664f) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new x(this, null), 3, null);
        } else {
            super.g1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0089  */
    @Override // as0.y, com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateBefore(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bs0.d0.onCreateBefore(android.os.Bundle):void");
    }

    @Override // as0.y, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        i5 i5Var = j5.f65901m;
        j5.f65903o.clear();
        if (K3().f65663e) {
            m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "manage sdk, release", null);
            g5.x(g5.f299614a, false, false, 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        if (this.f8908m || !this.f17601p) {
            return;
        }
        F3(2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f17601p) {
            m2.j("MicroMsg.MaasMovieSessionManager", "setReportScene: 2, field: " + ms0.a.f306466b, null);
            ms0.a.f306466b = 2;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        if (K3().f65664f) {
            contentView.setBackgroundColor(getColor(R.color.rn));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            int iC = nk.c(getActivity());
            ((p4) this.A).setValue(Integer.valueOf(iC));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    @Override // as0.y, os0.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object y3(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof bs0.j
            if (r0 == 0) goto L13
            r0 = r11
            bs0.j r0 = (bs0.j) r0
            int r1 = r0.f17626g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17626g = r1
            goto L18
        L13:
            bs0.j r0 = new bs0.j
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f17624e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f17626g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f17623d
            bs0.d0 r0 = (bs0.d0) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L40
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L35:
            kotlin.ResultKt.throwOnFailure(r11)
            r0.f17623d = r10
            r0.f17626g = r4
            if (r3 != r1) goto L3f
            return r1
        L3f:
            r0 = r10
        L40:
            com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams r11 = r0.K3()
            boolean r11 = r11.f65663e
            if (r11 == 0) goto L5a
            r11 = 0
            java.lang.String r0 = "MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC"
            java.lang.String r1 = "manage sdk, init"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r11)
            ls0.g5 r4 = ls0.g5.f299614a
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            ls0.g5.s(r4, r5, r6, r7, r8, r9)
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bs0.d0.y3(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
