package w12;

import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;

/* loaded from: classes2.dex */
public final class a {
    public a(i iVar) {
    }

    public final List a() {
        Intent intent = b.f388323b;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_activity_jump_info_list") : null;
        List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : list) {
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            if (bArr == null) {
                finderJumpInfo = null;
            } else {
                try {
                    finderJumpInfo.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            if (finderJumpInfo != null) {
                arrayList.add(finderJumpInfo);
            }
        }
        return arrayList;
    }

    public final void b(Intent intent, Intent intent2) {
        int intExtra = intent.getIntExtra("key_activity_type", 0);
        boolean booleanExtra = intent.getBooleanExtra("saveActivity", false);
        if (intExtra == 102 && booleanExtra) {
            intent2.putExtra("saveActivity", true);
            intent2.putExtra("key_activity_type", 102);
            String stringExtra = intent.getStringExtra("key_user_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
            intent2.putExtra("key_user_name", stringExtra);
            String stringExtra2 = intent.getStringExtra("key_nick_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            intent2.putExtra("key_nick_name", stringExtra2);
            String stringExtra3 = intent.getStringExtra("key_cover_url");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            intent2.putExtra("key_cover_url", stringExtra3);
            String stringExtra4 = intent.getStringExtra("key_avatar_url");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            intent2.putExtra("key_avatar_url", stringExtra4);
            intent2.putExtra("key_topic_id", intent.getLongExtra("key_topic_id", 0L));
            String stringExtra5 = intent.getStringExtra("key_activity_name");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            intent2.putExtra("key_activity_name", stringExtra5);
            String stringExtra6 = intent.getStringExtra("key_activity_desc");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            intent2.putExtra("key_activity_desc", stringExtra6);
            String stringExtra7 = intent.getStringExtra("key_activity_post_wording");
            intent2.putExtra("key_activity_post_wording", stringExtra7 != null ? stringExtra7 : "");
            intent2.putExtra("key_activity_end_time", intent.getLongExtra("key_activity_end_time", 0L));
            intent2.putExtra("key_activity_src_type", "key_scene_from_profile");
            Serializable serializableExtra = intent.getSerializableExtra("key_activity_jump_info_list");
            if (serializableExtra != null) {
                intent2.putExtra("key_activity_jump_info_list", serializableExtra);
            }
            intent2.putExtra("key_activity_display_mask", intent.getLongExtra("key_activity_display_mask", 0L));
            byte[] byteArrayExtra = intent.getByteArrayExtra("key_wording_info");
            if (byteArrayExtra != null) {
                intent2.putExtra("key_wording_info", byteArrayExtra);
            }
        }
    }
}
