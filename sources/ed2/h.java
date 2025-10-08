package ed2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import l44.a0;
import nt0.w1;
import pp2.w9;
import rn0.q;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f220512a = new h();

    /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(wq4.s12 r22, android.content.Context r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ed2.h.a(wq4.s12, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b(String feedId, jp1 liveInfo) {
        o.g(feedId, "feedId");
        o.g(liveInfo, "liveInfo");
        if (!((a0) n0.c(a0.class)).isTeenMode()) {
            return true;
        }
        m2.j("Finder.LiveTeenModeUtil", "checkAllowTeenModePlay feedId:" + feedId + ", liveId:" + v.t(liveInfo.getLong(0)) + ", permissionFlag:" + liveInfo.getLong(62), null);
        if ((liveInfo.getLong(62) & 1) > 0) {
            m2.j("Finder.LiveTeenModeUtil", "checkAllowTeenModePlay true", null);
            return true;
        }
        boolean zId = ((a0) n0.c(a0.class)).Id(9, "finderlive_feedId_".concat(feedId));
        m2.j("Finder.LiveTeenModeUtil", "checkAllowTeenModePlay hasAuthorization:" + zId, null);
        return zId;
    }

    public final boolean c(Context context, FinderObject finderObject) throws Resources.NotFoundException {
        o.g(context, "context");
        jp1 liveInfo = finderObject != null ? finderObject.getLiveInfo() : null;
        if (finderObject == null || liveInfo == null) {
            m2.j("Finder.LiveTeenModeUtil", "interceptLiveAndSendAuth isTeenMode but finderObject/liveInfo empty, return", null);
            return true;
        }
        h hVar = f220512a;
        if (hVar.b(v.t(finderObject.getId()), liveInfo)) {
            return false;
        }
        long id6 = finderObject.getId();
        String strT = q.t(((f12.m2) ((w9) n0.c(w9.class))).aa(finderObject), null, null);
        o.d(strT);
        hVar.d(context, id6, strT, null);
        m2.j("Finder.LiveTeenModeUtil", "interceptLiveAndSendAuth jumpToAuthorization", null);
        return true;
    }

    public final void d(Context context, long j16, String authContent, String str) throws Resources.NotFoundException {
        s12 s12Var;
        s12 s12Var2;
        o.g(context, "context");
        o.g(authContent, "authContent");
        boolean z16 = x8.f182599a;
        q qVarU = q.u(authContent);
        pp2.c cVar = qVarU != null ? (pp2.c) qVarU.x(pp2.c.class) : null;
        String str2 = "<fromusr>" + w1.s() + "</fromusr><type>49</type><content>" + x8.p(authContent) + "</content>";
        o.f(str2, "toString(...)");
        String strConcat = "finderlive_feedId_".concat(v.t(j16));
        if (!(context instanceof Activity)) {
            a0 a0Var = (a0) n0.c(a0.class);
            String string = context.getResources().getString(R.string.egc);
            Resources resources = context.getResources();
            Object[] objArr = new Object[1];
            if (str == null) {
                str = (cVar == null || (s12Var = cVar.f329411b) == null) ? null : s12Var.getString(4);
                if (str == null) {
                    str = "";
                }
            }
            objArr[0] = str;
            a0Var.he(context, 9, strConcat, string, resources.getString(R.string.egb, objArr), str2);
            return;
        }
        a0 a0Var2 = (a0) n0.c(a0.class);
        Activity activity = (Activity) context;
        String string2 = activity.getResources().getString(R.string.egc);
        Resources resources2 = activity.getResources();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = (cVar == null || (s12Var2 = cVar.f329411b) == null) ? null : s12Var2.getString(4);
            if (str == null) {
                str = "";
            }
        }
        objArr2[0] = str;
        a0Var2.Kb(activity, 9, strConcat, string2, resources2.getString(R.string.egb, objArr2), str2);
    }
}
