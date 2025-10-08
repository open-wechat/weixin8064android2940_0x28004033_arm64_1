package m52;

import android.content.Intent;
import b32.s1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeAction;
import di5.p;
import dz0.na;
import kotlin.jvm.internal.o;
import oh5.f0;
import tw4.u7;
import wq4.gu2;
import zd2.v0;

/* loaded from: classes.dex */
public final class e implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMActivity f302684a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f302685b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f302686c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f302687d;

    public e(MMActivity mMActivity, String str, p pVar, tb2.e eVar) {
        this.f302684a = mMActivity;
        this.f302685b = str;
        this.f302686c = pVar;
        this.f302687d = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            s1 s1VarB = b32.h.f11556a.b(this.f302685b);
            FinderContact finderContactI = s1VarB != null ? b32.d.i(s1VarB) : null;
            p pVar = this.f302686c;
            if (finderContactI == null) {
                pVar.invoke(LiveSelectNoticeAction.NONE, null);
            } else {
                m mVarC = n0.c(na.class);
                o.f(mVarC, "getService(...)");
                na naVar = (na) mVarC;
                MMActivity mMActivity = this.f302684a;
                Intent intent = new Intent();
                intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
                q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                na.g4(naVar, mMActivity, intent, finderContactI, 0, false, bVarV2 != null ? (gu2) bVarV2.D0().getCustom(22) : null, Boolean.valueOf(((v0) this.f302687d.a(v0.class)).W4()), null, true, new d(pVar), 144, null);
            }
        } else {
            u7.makeText(this.f302684a, R.string.msg_net_error, 0).show();
        }
        return f0.f319900a;
    }
}
