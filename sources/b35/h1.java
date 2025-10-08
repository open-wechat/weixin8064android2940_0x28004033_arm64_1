package b35;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.NewGroupRecommendStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import vr.v1;

/* loaded from: classes.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f11742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var) {
        super(1);
        this.f11742d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.i iVar = (x25.i) state.a(x25.i.class);
        if (iVar != null) {
            StringBuilder sb6 = new StringBuilder("CreateGroupStartChattingAction, start: ");
            String str = iVar.f419595b;
            sb6.append(str);
            sb6.append(", finishDirectWhenInactive: ");
            sb6.append(iVar);
            m2.j("MicroMsg.SelectContactCreateGroupStartChattingUIC", sb6.toString(), null);
            i1 i1Var = this.f11742d;
            boolean booleanExtra = i1Var.getActivity().getIntent().getBooleanExtra("group_select_need_result", false);
            long j16 = iVar.f419597d;
            if (booleanExtra) {
                m2.j("MicroMsg.SelectContactCreateGroupStartChattingUIC", "finishWithSelectedUsername " + str, null);
                NewGroupRecommendStruct newGroupRecommendStruct = new NewGroupRecommendStruct();
                newGroupRecommendStruct.f56774e = j16;
                newGroupRecommendStruct.f56779j = 20250909L;
                AppCompatActivity activity = i1Var.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                newGroupRecommendStruct.f56776g = newGroupRecommendStruct.b("create_group_sessionid", ((l1) d05.z.f207384a.a(activity).a(l1.class)).I3(), true);
                newGroupRecommendStruct.f56773d = i1Var.getActivity().getIntent().getIntExtra("from_create_group_scene", 0);
                newGroupRecommendStruct.k();
                Intent intent = new Intent();
                intent.putExtra("Select_Conv_User", str);
                i1Var.getActivity().setResult(-1, intent);
                i1Var.getActivity().finish();
            } else {
                m2.j("MicroMsg.SelectContactCreateGroupStartChattingUIC", "startChatting " + str, null);
                int intExtra = i1Var.getActivity().getIntent().getIntExtra("from_create_group_scene", 0);
                Intent intent2 = new Intent();
                intent2.addFlags(67108864);
                intent2.putExtra("Chat_User", str);
                intent2.putExtra("finish_direct", false);
                if (iVar.f419596c) {
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent2, i1Var.getContext());
                    i1Var.getActivity().finish();
                    NewGroupRecommendStruct newGroupRecommendStruct2 = new NewGroupRecommendStruct();
                    newGroupRecommendStruct2.f56774e = 2L;
                    AppCompatActivity activity2 = i1Var.getActivity();
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    newGroupRecommendStruct2.f56776g = newGroupRecommendStruct2.b("create_group_sessionid", ((l1) d05.z.f207384a.a(activity2).a(l1.class)).I3(), true);
                    newGroupRecommendStruct2.f56779j = 20250909L;
                    newGroupRecommendStruct2.f56773d = intExtra;
                    newGroupRecommendStruct2.k();
                } else {
                    if (((j16 > 5L ? 1 : (j16 == 5L ? 0 : -1)) == 0 || (j16 > 6L ? 1 : (j16 == 6L ? 0 : -1)) == 0) || j16 == 7) {
                        intent2.putExtra("from_create_group_exit_type", j16);
                        intent2.putExtra("from_create_group_scene", intExtra);
                        AppCompatActivity activity3 = i1Var.getActivity();
                        kotlin.jvm.internal.o.g(activity3, "activity");
                        intent2.putExtra("from_create_group_session_id", ((l1) d05.z.f207384a.a(activity3).a(l1.class)).I3());
                        intent2.putExtra("from_create_group_select_num", (String) ((LinkedHashMap) state.D).get("select_num"));
                    }
                    intent2.putExtra("return_to_origin_when_inactive", true);
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent2, i1Var.getContext());
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
