package v44;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import b54.x;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.qe;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import d05.z;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class i implements wm.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y44.a f378310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f378311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f378312f;

    public i(y44.a aVar, j jVar, View view) {
        this.f378310d = aVar;
        this.f378311e = jVar;
        this.f378312f = view;
    }

    @Override // wm.q
    public void I4() {
        String str;
        m2.j("MicroMsg.TextStatus.TextStatusConversationClickListener", "onChattingUIEnter", null);
        x xVar = (x) n0.c(x.class);
        y44.a aVar = this.f378310d;
        String str2 = aVar.field_sessionId;
        xVar.getClass();
        if (!(str2 == null || wk5.n0.K(str2))) {
            b64.r rVarDa = xVar.da(str2);
            if (rVarDa != null && ((str = rVarDa.field_nickname) == null || str.length() == 0)) {
            }
            StringBuilder sb6 = new StringBuilder("[checkContactExpired] isNeedGetContact=true sessionId=");
            sb6.append(str2);
            sb6.append(" nickname=");
            sb6.append(rVarDa != null ? rVarDa.field_nickname : null);
            sb6.append(" avatar=");
            sb6.append(rVarDa != null ? rVarDa.field_smallHeadImgUrl : null);
            m2.j("MicroMsg.TextStatus.TextStatusContactService", sb6.toString(), null);
            String str3 = e54.x.f218689d.r().x0(str2).field_talker;
            if (str3 == null) {
                str3 = "";
            }
            m2.j("MicroMsg.TextStatus.TextStatusContactService", "[checkContactExpired] talker=".concat(str3), null);
            x.aa(xVar, new oh5.l(str2, str3), null, null, false, 14, null);
        }
        c54.a aVarN = e54.x.f218689d.n();
        String field_sessionId = aVar.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        aVarN.x0(field_sessionId);
        if (this.f378311e.f378313d.getActivity() != null) {
            y44.k kVar = y44.m.f429761f;
            String field_sessionId2 = aVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
            kVar.d(field_sessionId2, 53);
        }
    }

    @Override // wm.q
    public boolean Z2() {
        m2.j("MicroMsg.TextStatus.TextStatusConversationClickListener", "onChattingUIExit", null);
        jw4.c cVar = new jw4.c(this.f378312f);
        Pattern pattern = ah0.v.f3296a;
        x3.i(cVar, 0L);
        e54.x xVar = e54.x.f218689d;
        c54.a aVarN = xVar.n();
        String field_sessionId = this.f378310d.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        aVarN.x0(field_sessionId);
        FragmentActivity activity = this.f378311e.f378313d.getActivity();
        if (activity == null) {
            return false;
        }
        xVar.t();
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((qe) zVar.a((AppCompatActivity) activity).a(qe.class)).I3(1);
        return false;
    }
}
