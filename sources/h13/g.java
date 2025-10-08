package h13;

import android.content.Intent;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.report.service.g0;
import wq4.bn5;
import zc1.k0;

/* loaded from: classes.dex */
public final class g implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f258060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f258061b;

    public g(j jVar, String str) {
        this.f258060a = jVar;
        this.f258061b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        j jVar = this.f258060a;
        if (i16 != 0 || i17 != 0) {
            Intent intent = new Intent();
            intent.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_SEND_APPMSG_FAIL");
            jVar.getActivity().setResult(-1, intent);
            jVar.getActivity().finish();
            return;
        }
        if ((oVar != null ? oVar.f66621b.f66604a : null) instanceof bn5) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SendShareCoverMsgResp");
            bn5 bn5Var = (bn5) fVar;
            if (bn5Var.f395759d != 0) {
                k0.b(new f(jVar, bn5Var));
                return;
            }
            g0.INSTANCE.c(29977, 5, jVar.f258067f, this.f258061b, jVar.f258066e);
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_SEND_APPMSG_SUCCESS");
            jVar.getActivity().setResult(-1, intent2);
            jVar.getActivity().finish();
        }
    }
}
