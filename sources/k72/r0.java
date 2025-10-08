package k72;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import md2.k4;
import od2.x4;
import tw4.u7;
import wq4.cp1;
import wq4.dp1;
import wq4.gq1;
import wq4.xq1;

/* loaded from: classes9.dex */
public final class r0 extends d72.b implements d72.e {

    /* renamed from: m */
    public ke2.j f286873m;

    /* renamed from: n */
    public ke2.k0 f286874n;

    /* renamed from: o */
    public String f286875o;

    /* renamed from: p */
    public String f286876p;

    /* renamed from: q */
    public x4 f286877q;

    /* renamed from: r */
    public Integer f286878r;

    /* renamed from: s */
    public final Map f286879s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f286879s = new LinkedHashMap();
    }

    public static final void N3(r0 r0Var, int i16, gq1 gq1Var, String str) {
        LinkedList list;
        LinkedList list2;
        dp1 dp1Var;
        r0Var.getClass();
        cp1 cp1Var = gq1Var.f400153p;
        if (cp1Var != null && (list2 = cp1Var.getList(0)) != null && (dp1Var = (dp1) ph5.n0.X(list2)) != null) {
            ((ae2.j) r0Var.business(ae2.j.class)).G3(dp1Var);
        }
        ((ae2.g) r0Var.business(ae2.g.class)).L3("modCgi_" + i16 + '_' + str, gq1Var.f400148h);
        ae2.g gVar = (ae2.g) r0Var.business(ae2.g.class);
        StringBuilder sb6 = new StringBuilder("modCgi_");
        sb6.append(i16);
        String string = sb6.toString();
        LinkedList song_info_list = gq1Var.f400145e;
        kotlin.jvm.internal.o.f(song_info_list, "song_info_list");
        gVar.J3(string, song_info_list, gq1Var.f400146f);
        ((ae2.g) r0Var.business(ae2.g.class)).K3("modCgi_" + i16 + '_' + str, gq1Var.f400149i);
        StringBuilder sb7 = new StringBuilder("mod handleResp, modType: ");
        sb7.append(i16);
        sb7.append(" all_wait_song_size: ");
        sb7.append(gq1Var.f400152o);
        sb7.append(" self_wait_song_size: ");
        sb7.append(gq1Var.f400150m);
        sb7.append(" guide: ");
        cp1 cp1Var2 = gq1Var.f400153p;
        sb7.append((cp1Var2 == null || (list = cp1Var2.getList(0)) == null) ? null : (dp1) ph5.n0.X(list));
        m2.j("FinderLiveRequestSongController", sb7.toString(), null);
        ((ae2.g) r0Var.business(ae2.g.class)).f2623x = gq1Var.f400152o;
        ((ae2.g) r0Var.business(ae2.g.class)).f2622w = gq1Var.f400150m;
    }

    public static /* synthetic */ Object T3(r0 r0Var, int i16, int i17, boolean z16, Continuation continuation, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 1;
        }
        if ((i18 & 4) != 0) {
            z16 = false;
        }
        return r0Var.S3(i16, i17, z16, continuation);
    }

    public static /* synthetic */ Object Y3(r0 r0Var, int i16, String str, String str2, String str3, boolean z16, xq1 xq1Var, Continuation continuation, int i17, Object obj) {
        return r0Var.W3(i16, str, (i17 & 4) != 0 ? "" : str2, (i17 & 8) != 0 ? null : str3, (i17 & 16) != 0 ? false : z16, (i17 & 32) != 0 ? null : xq1Var, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(int r20, wq4.hq1 r21, boolean r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.O3(int, wq4.hq1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(od2.x4 r18, wq4.gq1 r19, di5.a r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.P3(od2.x4, wq4.gq1, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String Q3(String str) {
        if (str.length() == 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(UUID.randomUUID());
            sb6.append('_');
            sb6.append(System.currentTimeMillis());
            return sb6.toString();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f286879s;
        Object string = linkedHashMap.get(str);
        if (string == null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(UUID.randomUUID());
            sb7.append('_');
            sb7.append(System.currentTimeMillis());
            string = sb7.toString();
            linkedHashMap.put(str, string);
        }
        return (String) string;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object R3(com.tencent.mm.protobuf.g r16, boolean r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.R3(com.tencent.mm.protobuf.g, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object S3(int r17, int r18, boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.S3(int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U3(java.lang.Integer r12, java.lang.Integer r13, com.tencent.mm.protobuf.g r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.U3(java.lang.Integer, java.lang.Integer, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean V3() {
        return k4.f304092a.A1();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object W3(int r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, wq4.xq1 r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.W3(int, java.lang.String, java.lang.String, java.lang.String, boolean, wq4.xq1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object X3(int r12, wq4.sq1 r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof k72.h0
            if (r0 == 0) goto L13
            r0 = r15
            k72.h0 r0 = (k72.h0) r0
            int r1 = r0.f286789f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f286789f = r1
            goto L18
        L13:
            k72.h0 r0 = new k72.h0
            r0.<init>(r11, r15)
        L18:
            r8 = r0
            java.lang.Object r15 = r8.f286787d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f286789f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5a
        L28:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L30:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.String r3 = r13.f410092d
            java.lang.String r15 = "song_mid"
            kotlin.jvm.internal.o.f(r3, r15)
            java.lang.String r4 = r13.f410093e
            wq4.vq1 r13 = r13.f410100o
            if (r13 == 0) goto L48
            wq4.uq1 r13 = r13.f412736d
            if (r13 == 0) goto L48
            java.lang.String r13 = r13.f411871e
            goto L49
        L48:
            r13 = 0
        L49:
            r5 = r13
            r7 = 0
            r9 = 32
            r10 = 0
            r8.f286789f = r2
            r1 = r11
            r2 = r12
            r6 = r14
            java.lang.Object r15 = Y3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L5a
            return r0
        L5a:
            oh5.l r15 = (oh5.l) r15
            java.lang.Object r12 = r15.f319907d
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.X3(int, wq4.sq1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean a4(int i16) {
        if (k4.f304092a.B1()) {
            return true;
        }
        v0 v0VarD3 = D3();
        if (v0VarD3 != null && v0VarD3.V()) {
            if (((zd2.v0) business(zd2.v0.class)).f444226u) {
                return true;
            }
            u7.makeText(B3(), B3().getResources().getString(R.string.mka), 0).show();
            return false;
        }
        u7.makeText(B3(), B3().getResources().getString(R.string.dwr), 0).show();
        ke2.k0 k0Var = this.f286874n;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(k0Var, false, 1, null);
        }
        this.f286874n = null;
        ke2.j jVar = this.f286873m;
        if (jVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(jVar, false, 1, null);
        }
        this.f286873m = null;
        aj0.b bVar = aj0.b.G3;
        Bundle bundle = new Bundle();
        if (i16 != -1) {
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", i16);
        }
        L3(bVar, bundle);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b4(java.lang.String r12, java.lang.String r13, wq4.xq1 r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof k72.j0
            if (r0 == 0) goto L13
            r0 = r15
            k72.j0 r0 = (k72.j0) r0
            int r1 = r0.f286807f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f286807f = r1
            goto L18
        L13:
            k72.j0 r0 = new k72.j0
            r0.<init>(r11, r15)
        L18:
            r8 = r0
            java.lang.Object r15 = r8.f286805d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f286807f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r15)
            goto L47
        L28:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L30:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = 1
            r4 = 0
            r6 = 0
            r9 = 20
            r10 = 0
            r8.f286807f = r2
            r1 = r11
            r2 = r15
            r3 = r12
            r5 = r13
            r7 = r14
            java.lang.Object r15 = Y3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L47
            return r0
        L47:
            oh5.l r15 = (oh5.l) r15
            java.lang.Object r12 = r15.f319907d
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.b4(java.lang.String, java.lang.String, wq4.xq1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c4(od2.x4 r6, wq4.xq1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof k72.k0
            if (r0 == 0) goto L13
            r0 = r8
            k72.k0 r0 = (k72.k0) r0
            int r1 = r0.f286815g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f286815g = r1
            goto L18
        L13:
            k72.k0 r0 = new k72.k0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f286813e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f286815g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r6 = r0.f286812d
            od2.x4 r6 = (od2.x4) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = r6.f318682a
            if (r8 == 0) goto L54
            r6.f318691j = r4
            java.lang.String r2 = r6.f318683b
            r0.f286812d = r6
            r0.f286815g = r4
            java.lang.Object r8 = r5.b4(r8, r2, r7, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            wq4.gq1 r8 = (wq4.gq1) r8
            if (r8 == 0) goto L51
            r6.f318690i = r4
            return r8
        L51:
            r7 = 0
            r6.f318691j = r7
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.c4(od2.x4, wq4.xq1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d4(java.lang.String r19, com.tencent.mm.protobuf.g r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.d4(java.lang.String, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e4(java.lang.String r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.r0.e4(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f4(int i16) throws Resources.NotFoundException {
        ke2.k0 k0Var = this.f286874n;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(k0Var, false, 1, null);
        }
        this.f286874n = null;
        ke2.j jVar = new ke2.j(B3(), this, i16);
        this.f286873m = jVar;
        com.tencent.mm.plugin.finder.live.widget.d0.J(jVar, null, false, 0, 7, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        m2.j("FinderLiveRequestSongController", "onLiveEnd", null);
        ke2.j jVar = this.f286873m;
        if (jVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(jVar, false, 1, null);
        }
        ke2.k0 k0Var = this.f286874n;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(k0Var, false, 1, null);
        }
        this.f286873m = null;
        this.f286874n = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        m2.j("FinderLiveRequestSongController", "onViewUnmount", null);
        ke2.j jVar = this.f286873m;
        if (jVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(jVar, false, 1, null);
        }
        ke2.k0 k0Var = this.f286874n;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(k0Var, false, 1, null);
        }
        this.f286873m = null;
        this.f286874n = null;
    }
}
