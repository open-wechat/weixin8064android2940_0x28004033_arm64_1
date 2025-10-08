package kd2;

import android.content.Intent;
import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.f9;
import com.tencent.mm.plugin.finder.assist.i9;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.tavkit.component.TAVExporter;
import dz0.na;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.aj1;
import wq4.cr1;
import wq4.cv0;
import wq4.du0;
import wq4.jp1;
import wq4.oz5;
import wq4.rv1;
import wq4.sv1;
import zp2.v0;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a */
    public final MMFragmentActivity f288468a;

    /* renamed from: b */
    public int f288469b;

    /* renamed from: c */
    public long f288470c;

    /* renamed from: d */
    public final String f288471d;

    /* renamed from: e */
    public final int f288472e;

    /* renamed from: f */
    public boolean f288473f;

    /* renamed from: g */
    public final i9 f288474g;

    public g0(MMFragmentActivity context, int i16, long j16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        j16 = (i17 & 4) != 0 ? System.currentTimeMillis() : j16;
        kotlin.jvm.internal.o.g(context, "context");
        this.f288468a = context;
        this.f288469b = i16;
        this.f288470c = j16;
        this.f288471d = "Finder.FinderLivePostHelper";
        this.f288472e = 5000;
        this.f288473f = true;
        this.f288474g = f9.a(i9.f96777f, context, context.getResources().getString(R.string.f9y), 500L, null, 8, null);
    }

    public static Object f(g0 g0Var, int i16, int i17, aj1 aj1Var, Continuation continuation, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 2;
        }
        if ((i18 & 4) != 0) {
            aj1Var = null;
        }
        g0Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        m2.j(g0Var.f288471d, "showErrPage type:" + i16 + ", errCode:" + i17, null);
        Intent intent = new Intent();
        intent.putExtra("LIVE_HELP_TYPE", i16);
        if (aj1Var != null) {
            intent.putExtra("LIVE_ERROR_PAGE", aj1Var.toByteArray());
        }
        v0 v0Var = v0.f446720a;
        Class<?> cls = (Class) ((oh5.n) v0.f446730k).getValue();
        MMFragmentActivity mMFragmentActivity = g0Var.f288468a;
        intent.setClass(mMFragmentActivity, cls);
        ((tc) mMFragmentActivity.startActivityForResult(intent)).f196675a = new d0(rVar, i17);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final boolean a(h hVar) {
        return (hVar != null && hVar.f288475a == 0) && hVar.f288477c != null;
    }

    public final void b(h livePrepareResp) {
        Object next;
        jp1 liveInfo;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(livePrepareResp, "livePrepareResp");
        cv0 cv0Var = livePrepareResp.f288477c;
        FinderObject finderObject = cv0Var != null ? cv0Var.f396795i : null;
        LinkedList linkedList2 = new LinkedList();
        if (cv0Var != null && (linkedList = cv0Var.R) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                LinkedList list = ((sv1) it.next()).getList(0);
                if (list != null) {
                    if (!(!list.isEmpty())) {
                        list = null;
                    }
                    if (list != null) {
                        linkedList2.addAll(list);
                    }
                }
            }
        }
        Iterator it5 = linkedList2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            } else {
                next = it5.next();
                if ((((rv1) next).getInteger(6) & 1) == 1) {
                    break;
                }
            }
        }
        rv1 rv1Var = (rv1) next;
        if (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || liveInfo.getLong(0) == 0) {
            return;
        }
        cr1 cr1Var = (cr1) liveInfo.getCustom(25);
        Intent intentPutExtra = cr1Var != null ? new Intent().putExtra("KEY_PARAMS_LAYER_SHOW_INFO", cr1Var.toByteArray()) : null;
        if (intentPutExtra == null) {
            intentPutExtra = new Intent();
        }
        oz5 oz5Var = cv0Var.f396809t;
        intentPutExtra.putExtra("KEY_PARAMS_LIVE_POST_SPAM_RISK_INFO", oz5Var != null ? oz5Var.toByteArray() : null);
        du0 du0Var = cv0Var.D;
        intentPutExtra.putExtra("KEY_PARAMS_FinderContactLiveInfo", du0Var != null ? du0Var.toByteArray() : null);
        bv4.m mVarC = n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        na naVar = (na) mVarC;
        MMFragmentActivity mMFragmentActivity = this.f288468a;
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId();
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        na.n4(naVar, mMFragmentActivity, id6, objectNonceId, liveInfo, null, rv1Var, null, null, finderObject.getSessionBuffer(), null, intentPutExtra, TAVExporter.VIDEO_EXPORT_WIDTH, null);
    }

    public final void c(Intent intent, cv0 cv0Var, boolean z16) {
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", this.f288469b);
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", this.f288470c);
        ((j0) ((na) n0.c(na.class))).Vc(this.f288468a, cv0Var, intent, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kd2.g0.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object e(h hVar, Continuation continuation) throws Resources.NotFoundException {
        String string;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        String str = hVar != null ? hVar.f288476b : null;
        boolean z16 = str == null || str.length() == 0;
        MMFragmentActivity mMFragmentActivity = this.f288468a;
        if (z16) {
            string = mMFragmentActivity.getResources().getString(R.string.e5_);
        } else if (hVar == null || (string = hVar.f288476b) == null) {
            string = "";
        }
        kotlin.jvm.internal.o.d(string);
        r1 r1Var = new r1(mMFragmentActivity);
        r1Var.g(string);
        r1Var.m(R.string.vi);
        r1Var.a(true);
        r1Var.e(new y(rVar));
        r1Var.o();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0769  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(kd2.h r32, kotlin.coroutines.Continuation r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kd2.g0.g(kd2.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
