package c45;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import c90.r0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.mm.ui.mvvm.uic.conversation.recent.d1;
import d05.j0;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.w2;
import d90.e1;
import java.util.List;
import java.util.Set;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class f extends c {
    @Override // c45.b
    public Intent c(Context context, int i16, String content, Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
        if (i16 == 8) {
            b8 b8VarP3 = ((u1) ((i3) j1.s(i3.class))).Ka().P3(content);
            if (x8.K0(b8VarP3.f183259a)) {
                m2.e("MicroMsg.ForwardCardConfig", "getView : parse possible friend msg failed", null);
            }
            int i17 = b8VarP3.f183275q;
            Set set = b2.f314095a;
            boolean zC3 = d3.C3(i17);
            long longExtra = retransmitIntent.getLongExtra("Retr_Msg_Id", -1L);
            if (!zC3 && longExtra > 0) {
                ((r0) ((e1) n0.c(e1.class))).getClass();
                Intent intent = new Intent(context, (Class<?>) MvvmContactListUI.class);
                String string = context.getString(R.string.ig7);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                intent.putExtra("titile", string);
                j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.d.class);
                j0.a(intent, j4.class);
                j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.r0.class);
                j0.a(intent, d1.class);
                j0.a(intent, l3.class);
                j0.a(intent, w2.class);
                j0.a(intent, l2.class);
                j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.class);
                j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.q.class);
                j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.f.class);
                intent.putExtra("INTENT_KEY_PUSH_DOWN_OUT_ANIMATION", true);
                intent.putExtra("KOrientation", 1);
                intent.putExtra("Select_Conv_Type", 7);
                return intent;
            }
        }
        return super.c(context, i16, content, retransmitIntent);
    }

    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ex4.a aVar = new ex4.a();
        param.a(aVar);
        String stringExtra = intent.getStringExtra("Select_Talker_Name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.p(stringExtra);
        if (!x8.K0(param.d())) {
            rn4.a aVar2 = new rn4.a();
            aVar2.fromXml(param.d());
            aVar.o(aVar2);
        }
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return g10.g.class;
    }

    @Override // c45.b
    public Class f() {
        return h10.g.class;
    }

    @Override // c45.b
    public int g() {
        return 42;
    }

    @Override // c45.b
    public Class h() {
        return ex4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(8);
    }

    @Override // c45.b
    public void k(Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
        if (retransmitIntent.getBooleanExtra("Select_Send_Card", false)) {
            retransmitIntent.putExtra("Retr_Msg_Type", 8);
        }
    }
}
