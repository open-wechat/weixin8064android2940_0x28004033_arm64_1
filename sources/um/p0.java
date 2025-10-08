package um;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ShareRoomHistoryStatStruct;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.chatroom.ui.uic.SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import nt0.b2;
import r53.i3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w0 f374209d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(w0 w0Var) {
        super(1);
        this.f374209d = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        w0 w0Var = this.f374209d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            w0Var.M3();
            w0Var.K3().n().setOnClickListener(new l0(w0Var));
            w0Var.K3().s().setOnClickListener(new m0(w0Var));
            cp3.a.f205208n = new cp3.a();
            cp3.a aVarA = cp3.a.a();
            String strI3 = w0Var.I3();
            ShareRoomHistoryStatStruct shareRoomHistoryStatStruct = aVarA.f205209a;
            shareRoomHistoryStatStruct.f57439d = shareRoomHistoryStatStruct.b("RoomId", strI3, true);
            shareRoomHistoryStatStruct.f57461z = b2.C(strI3) ? 1 : 0;
            if (!d3.A4(w0Var.I3()) || b2.C(w0Var.I3()) || ((u1) ((i3) j1.s(i3.class))).Ka().N2(w0Var.I3()) <= 0) {
                w0Var.K3().n().setVisibility(8);
                cp3.a.a().f205209a.f57440e = 0;
            } else {
                w0Var.K3().n().setVisibility(0);
                cp3.a.a().f205209a.f57440e = 1;
            }
            ((SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1) ((oh5.n) w0Var.f374239t).getValue()).alive();
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.c)) {
            cp3.a aVarA2 = cp3.a.a();
            ArrayList arrayList = new ArrayList(state.f419610o);
            aVarA2.getClass();
            long size = arrayList.size();
            ShareRoomHistoryStatStruct shareRoomHistoryStatStruct2 = aVarA2.f205209a;
            shareRoomHistoryStatStruct2.f57442g = size;
            shareRoomHistoryStatStruct2.f57455t = shareRoomHistoryStatStruct2.b("InvitedUsrs", x8.c1(arrayList, ";"), true);
            ft4.e eVar = ((x25.c) dVar2).f233568a;
            if (eVar != null && (eVar instanceof a)) {
                a aVar = (a) eVar;
                if (aVar.f419584a) {
                    if (aVar.f374153b || aVar.f374154c) {
                        e1.x(w0Var.getActivity(), w0Var.getString(R.string.htx), "", w0Var.getString(R.string.l_e), n0.f374203d);
                        cp3.a.a().f205218j++;
                    } else if (aVar.f374155d) {
                        e1.x(w0Var.getActivity(), w0Var.getString(R.string.htw), "", w0Var.getString(R.string.l_e), o0.f374206d);
                        cp3.a.a().f205219k++;
                        cp3.a.a().f205217i++;
                    }
                }
            }
        }
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", x8.c1(a0Var.f419579b, ","));
            ChatroomInfoUI.LocalHistoryInfo localHistoryInfo = new ChatroomInfoUI.LocalHistoryInfo();
            dm.g gVar = w0Var.f374234o;
            if (gVar != null) {
                localHistoryInfo.f60790d = gVar.field_fileId;
                localHistoryInfo.f60791e = gVar.field_aesKey;
                localHistoryInfo.f60792f = gVar.field_filemd5;
                localHistoryInfo.f60793g = (int) gVar.field_fileLength;
                localHistoryInfo.f60794h = w0Var.f374228f;
            }
            dm.g gVar2 = w0Var.f374238s;
            if (gVar2 != null) {
                localHistoryInfo.f60795i = gVar2.field_fileId;
                localHistoryInfo.f60796m = gVar2.field_aesKey;
                localHistoryInfo.f60797n = gVar2.field_filemd5;
                localHistoryInfo.f60798o = (int) gVar2.field_fileLength;
                localHistoryInfo.f60799p = w0Var.f374228f;
            }
            intent.putExtra("select_record_msg_info", localHistoryInfo);
            intent.putExtra("select_record_fake_msg_id", ((g73.a) w0Var.f374233n.first).f236580a);
            w0Var.getActivity().setResult(-1, intent);
            w0Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
