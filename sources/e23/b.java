package e23;

import com.tencent.mm.modelbase.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.e;
import f23.c;
import f23.d;
import gf5.x5;
import ht4.i0;
import j13.m;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import wq4.ct3;
import wq4.ed3;
import wq4.ha5;
import wq4.kd;
import wq4.la5;
import wq4.r16;
import wq4.u37;
import wq4.yf5;

/* loaded from: classes10.dex */
public class b extends e {
    @Override // com.tencent.mm.wallet_core.model.e
    public yf5 a() {
        String str = ((a) this.f200528c).f218028q;
        f23.a aVar = new f23.a();
        aVar.field_packet_id = str;
        if (!m.ma().Ba().get(aVar, new String[0])) {
            return null;
        }
        la5 la5VarY0 = f23.a.y0(aVar);
        la5VarY0.f403895i.addAll(m.ma().Fa().x0(((a) this.f200528c).f218028q));
        ed3 ed3Var = new ed3();
        ed3Var.BaseResponse = new kd();
        ed3Var.f398111d = la5VarY0;
        return ed3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e
    public void b(f fVar) {
        int iDelete;
        m2.j("MicroMsg.RedPacketStoryInfoAsyncLoader", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a));
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && ((ed3) fVar.f66523d).f398111d != null) {
            f23.a aVar = new f23.a();
            aVar.field_packet_id = ((a) this.f200528c).f218028q;
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            ((ed3) fVar2).f398111d.G = ((ed3) fVar2).f398112e;
            boolean z16 = m.ma().Ba().get(aVar, new String[0]);
            m2.j("MicroMsg.RedPacketStoryInfoAsyncLoader", "get story info: %s, %s", ((a) this.f200528c).f218028q, Boolean.valueOf(z16));
            com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
            la5 la5Var = ((ed3) fVar3).f398111d;
            String str = ((a) this.f200528c).f218028q;
            int i16 = ((ed3) fVar3).f398112e;
            if (la5Var != null) {
                aVar.field_title = la5Var.f403890d;
                aVar.field_corp_name = la5Var.f403894h;
                aVar.field_action_app_nickname = la5Var.f403899p;
                aVar.field_action_app_username = la5Var.f403898o;
                aVar.field_action_emotion_designer_uin = la5Var.f403903t;
                aVar.field_action_type = la5Var.f403896m;
                aVar.field_action_url = la5Var.f403897n;
                aVar.field_description = la5Var.f403893g;
                aVar.field_logo_url = la5Var.f403891e;
                aVar.field_logo_md5 = la5Var.f403892f;
                aVar.field_action_jump_text = la5Var.f403906w;
                aVar.field_joint_label_text = la5Var.f403908y;
                aVar.field_same_receive_link = la5Var.f403907x;
                aVar.field_action_before_jump_text = la5Var.f403909z;
                aVar.field_action_normal_icon_url = la5Var.A;
                aVar.field_action_dark_icon_url = la5Var.B;
                aVar.field_packet_id = str;
                aVar.field_subtype_id = i16;
                u37 u37Var = la5Var.D;
                if (u37Var != null) {
                    aVar.field_wxapp_info_app_name = u37Var.f411287d;
                    aVar.field_wxapp_info_app_path = u37Var.f411288e;
                    aVar.field_wxapp_info_wording = u37Var.f411289f;
                    aVar.field_wxapp_info_icon_url = u37Var.f411290g;
                }
                ha5 ha5Var = la5Var.f403901r;
                if (ha5Var != null) {
                    aVar.field_detail_dynamic_url = ha5Var.f400666J;
                    aVar.field_detail_atmosphere_pag_url = ha5Var.Q;
                    aVar.field_detail_image_url = ha5Var.f400673m;
                    aVar.field_detail_image_url_md5 = ha5Var.f400674n;
                }
                ct3 ct3Var = la5Var.E;
                if (ct3Var != null) {
                    aVar.field_outer_jump_action_type = ct3Var.f396754d;
                    aVar.field_outer_jump_action_jump_text = ct3Var.f396755e;
                    aVar.field_outer_jump_action_app_username = ct3Var.f396756f;
                    aVar.field_outer_jump_action_jump_newlife = ct3Var.f396757g;
                }
                x5 x5Var = la5Var.F;
                if (x5Var != null) {
                    try {
                        aVar.field_ecs_jump_info_str = new String(x5Var.toByteArray(), StandardCharsets.ISO_8859_1);
                        m2.j("MicroMsg.LocalRedPacketStoryInfo", "[convertFromProto] ecs_jump_info success", null);
                    } catch (IOException e16) {
                        aVar.field_ecs_jump_info_str = "";
                        m2.e("MicroMsg.LocalRedPacketStoryInfo", "[convertFromProto] ecs_jump_info failed :%s", e16.getMessage());
                    }
                } else {
                    aVar.field_ecs_jump_info_str = "";
                }
            }
            aVar.field_update_time = System.currentTimeMillis();
            if (z16) {
                m.ma().Ba().update(aVar, new String[0]);
            } else {
                m.ma().Ba().insert(aVar);
            }
            d dVarFa = m.ma().Fa();
            String str2 = ((a) this.f200528c).f218028q;
            dVarFa.getClass();
            if (x8.K0(str2)) {
                iDelete = -1;
            } else {
                m2.j("MicroMsg.LocalRedPacketStoryInfoStorage", "delete story detail: %s", str2);
                iDelete = dVarFa.f225730d.delete("LocalStoryDetail", "packet_id=?", new String[]{str2});
            }
            m2.j("MicroMsg.RedPacketStoryInfoAsyncLoader", "delete story detail: %s", Integer.valueOf(iDelete));
            com.tencent.mm.protobuf.f fVar4 = fVar.f66523d;
            if (((ed3) fVar4).f398111d.f403895i == null || ((ed3) fVar4).f398111d.f403895i.isEmpty()) {
                m2.s("MicroMsg.RedPacketStoryInfoAsyncLoader", "story detail is empty!!", null);
                return;
            }
            i0 i0Var = m.ma().Fa().f225730d;
            long jB = i0Var != null ? i0Var.b(Thread.currentThread().getId()) : -1L;
            Iterator it = ((ed3) fVar.f66523d).f398111d.f403895i.iterator();
            while (it.hasNext()) {
                r16 r16Var = (r16) it.next();
                String str3 = ((a) this.f200528c).f218028q;
                c cVar = new c();
                if (r16Var != null) {
                    cVar.field_packet_id = str3;
                    cVar.field_height = r16Var.f408648g;
                    cVar.field_width = r16Var.f408649h;
                    cVar.field_media_type = r16Var.f408645d;
                    cVar.field_media_md5 = r16Var.f408647f;
                    cVar.field_media_url = r16Var.f408646e;
                    cVar.field_media_fuzzy_thumbnail_url = r16Var.f408650i;
                    cVar.field_media_fuzzy_thumbnail_md5 = r16Var.f408651m;
                }
                m.ma().Fa().insert(cVar);
            }
            i0 i0Var2 = m.ma().Fa().f225730d;
            if (i0Var2 != null) {
                i0Var2.h(jB);
            }
        }
    }
}
