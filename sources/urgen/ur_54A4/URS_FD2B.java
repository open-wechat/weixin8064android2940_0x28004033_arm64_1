package urgen.ur_54A4;

import af2.a;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import d05.z;
import di5.l;
import gf5.lv;
import gf5.po;
import gf5.y30;
import gl.d4;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import n53.a1;
import n53.b1;
import n53.e1;
import n53.f0;
import n53.k;
import n53.m0;
import n53.o0;
import n53.q;
import n53.q0;
import n53.s0;
import n53.v0;
import n53.y0;
import oh5.g;
import ph5.c1;
import qq2.h0;
import rd5.t0;
import we2.u0;
import wq4.al2;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001d\u0010\u001eJ0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J \u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0007J*\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0007JH\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J8\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J:\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0007\u00a8\u0006\u001f"}, d2 = {"Lurgen/ur_54A4/URS_FD2B;", "", "", d4.COL_FINDEROBJECT, "lastBuffer", "relatedListLastBuffer", "", "commentScene", "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_0A82", "modParams", "UR_89D5", "pullType", "UR_E6AE", "redDotInfo", "prefetchData", "UR_2D5E", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "fromSessionId", "longVideoPlayerContext", "UR_2E9C", "topicType", TencentLocation.EXTRA_DIRECTION, "UR_E900", "tabType", "UR_22B7", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class URS_FD2B {
    public static final URS_FD2B INSTANCE = new URS_FD2B();

    private URS_FD2B() {
    }

    public static final void UR_0A82(byte[] finderObject, byte[] lastBuffer, byte[] relatedListLastBuffer, int i16, BaseObjectDef callback) {
        o.g(finderObject, "finderObject");
        o.g(lastBuffer, "lastBuffer");
        o.g(relatedListLastBuffer, "relatedListLastBuffer");
        o.g(callback, "callback");
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new o0(finderObject, lastBuffer, relatedListLastBuffer, i16, lVarA));
    }

    public static final void UR_22B7(int i16, int i17, byte[] lastBuffer, int i18, byte[] bArr, BaseObjectDef callback) {
        o.g(lastBuffer, "lastBuffer");
        o.g(callback, "callback");
        lv lvVar = bArr != null ? (lv) f0.b(bArr, new lv()) : null;
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new s0(i16, i17, lastBuffer, i18, lvVar, lVarA));
    }

    public static final void UR_2D5E(int i16, byte[] bArr, byte[] prefetchData, BaseObjectDef callback) {
        o.g(prefetchData, "prefetchData");
        o.g(callback, "callback");
        po poVar = bArr != null ? (po) f0.b(bArr, new po()) : null;
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new b1(i16, poVar, prefetchData, lVarA));
    }

    public static final void UR_2E9C(byte[] finderObject, int i16, String fromSessionId, int i17, byte[] lastBuffer, byte[] longVideoPlayerContext, int i18, BaseObjectDef callback) {
        o.g(finderObject, "finderObject");
        o.g(fromSessionId, "fromSessionId");
        o.g(lastBuffer, "lastBuffer");
        o.g(longVideoPlayerContext, "longVideoPlayerContext");
        o.g(callback, "callback");
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new q0(finderObject, i16, fromSessionId, i17, lastBuffer, longVideoPlayerContext, i18, lVarA));
    }

    public static final void UR_89D5(byte[] finderObject, byte[] modParams, int i16) {
        Activity activity;
        al2 al2Var;
        o.g(finderObject, "finderObject");
        o.g(modParams, "modParams");
        g gVar = e1.f308954a;
        Object objMa = ((h0) ((n00.o) n0.c(n00.o.class))).Ma();
        if (objMa instanceof AppCompatActivity) {
            activity = (Activity) objMa;
        } else {
            WeakReference weakReferenceK = x.k();
            if (weakReferenceK != null) {
                objMa = weakReferenceK.get();
                activity = (Activity) objMa;
            } else {
                activity = null;
            }
        }
        if (activity == null || activity.isFinishing() || !(activity instanceof AppCompatActivity)) {
            m2.e("MicroMsg.NativeCgiJavaStatic", "modSeeLaterStateWithParams but activity is null", null);
            return;
        }
        try {
            f from = new FinderObject().parseFrom(finderObject);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderObject");
            FinderObject finderObject2 = (FinderObject) from;
            try {
                y30 from2 = new y30().parseFrom(modParams);
                a aVar = new a(FinderItem.Companion.a(finderObject2, 0));
                if (from2.f246295e == 1) {
                    u0.f391426a.a("MicroMsg.NativeCgiJavaStatic", "click", activity, aVar, false, false, 0.0f);
                    return;
                }
                try {
                    al2Var = ((jz) z.f207384a.a((AppCompatActivity) activity).a(jz.class)).J3();
                } catch (Exception e16) {
                    m2.n("MicroMsg.NativeCgiJavaStatic", e16, "modSeeLaterStateWithParams", new Object[0]);
                    al2Var = new al2();
                    al2Var.set(5, 162);
                }
                u0.f391426a.e(activity, aVar.getItemId(), aVar.c0(), true, al2Var, new y0(from2, activity, null), new a1(activity, null));
                v vVar = (v) n0.c(v.class);
                oh5.l[] lVarArr = new oh5.l[4];
                lVarArr[0] = new oh5.l("view_id", "remove_watch_later_card");
                String string = al2Var.getString(1);
                if (string == null) {
                    string = "";
                }
                lVarArr[1] = new oh5.l("finder_context_id", string);
                lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(i16));
                lVarArr[3] = new oh5.l("feed_id", ah0.v.t(aVar.getItemId()));
                ((kq1.a) vVar).Qb("view_clk", null, c1.j(lVarArr), 1, true);
            } catch (Exception unused) {
                m2.e("MicroMsg.NativeCgiJavaStatic", "modSeeLaterStateWithParams but modParams invalid", null);
            }
        } catch (Exception unused2) {
            m2.e("MicroMsg.NativeCgiJavaStatic", "modSeeLaterStateWithParams but finderObject invalid", null);
        }
    }

    public static final void UR_E6AE(int i16, byte[] lastBuffer, BaseObjectDef callback) {
        o.g(lastBuffer, "lastBuffer");
        o.g(callback, "callback");
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new m0(i16, lastBuffer, lVarA));
    }

    public static final void UR_E900(int i16, byte[] finderObject, byte[] lastBuffer, int i17, int i18, BaseObjectDef callback) {
        o.g(finderObject, "finderObject");
        o.g(lastBuffer, "lastBuffer");
        o.g(callback, "callback");
        l lVarA = q.f308980h.a((k) callback);
        lVarA.getClass();
        g gVar = e1.f308954a;
        ((t0) t0.f344539d).a(new v0(i16, finderObject, lastBuffer, i17, i18, lVarA));
    }
}
