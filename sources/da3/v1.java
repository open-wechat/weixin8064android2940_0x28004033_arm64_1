package da3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.w6;
import java.util.UUID;
import pp2.f5;
import wq4.kh4;
import wq4.rh4;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class v1 implements y34.j {
    @Override // y34.j
    public void I5(Context context, MultiTaskInfo info) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        kotlin.jvm.internal.o.g(info, "info");
        if (((w6) ((f5) bv4.n0.c(f5.class))).sa()) {
            kh4 kh4Var = new kh4();
            try {
                kh4Var.parseFrom(info.field_data);
                iv0.m.i(iv0.u.b(kh4Var.getInteger(1), kh4Var.getString(2), kh4Var.getString(3), kh4Var.getString(4), kh4Var.getString(5), kh4Var.getString(6), kh4Var.getString(7), kh4Var.getString(8), kh4Var.getString(9), kh4Var.getString(10), kh4Var.getString(11), kh4Var.getString(12), iv0.t.a(kh4Var.getString(8), (rh4) kh4Var.getCustom(0))));
                vh4 vh4Var = new vh4();
                String string13 = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string13, "toString(...)");
                vh4Var.f412525e = string13;
                vh4Var.f412526f = 86;
                vh4Var.f412524d = 7;
                Intent intent = new Intent();
                rh4 rh4Var = (rh4) kh4Var.getCustom(0);
                intent.putExtra("key_scene", 12);
                intent.putExtra("key_mv_feed_id", rh4Var != null ? rh4Var.getString(0) : null);
                intent.putExtra("key_mv_nonce_id", rh4Var != null ? rh4Var.getString(1) : null);
                intent.putExtra("key_mv_cover_url", rh4Var != null ? rh4Var.getString(2) : null);
                intent.putExtra("key_mv_poster", rh4Var != null ? rh4Var.getString(3) : null);
                String str = "";
                if (rh4Var == null || (string = rh4Var.getString(14)) == null) {
                    string = "";
                }
                intent.putExtra("key_mv_song_name", string);
                if (rh4Var == null || (string2 = rh4Var.getString(15)) == null) {
                    string2 = "";
                }
                intent.putExtra("key_mv_song_lyric", string2);
                if (rh4Var == null || (string3 = rh4Var.getString(4)) == null) {
                    string3 = "";
                }
                intent.putExtra("key_mv_singer_name", string3);
                if (rh4Var == null || (string4 = rh4Var.getString(5)) == null) {
                    string4 = "";
                }
                intent.putExtra("key_mv_album_name", string4);
                if (rh4Var == null || (string5 = rh4Var.getString(7)) == null) {
                    string5 = "";
                }
                intent.putExtra("key_mv_music_genre", string5);
                if (rh4Var == null || (string6 = Long.valueOf(rh4Var.getLong(8)).toString()) == null) {
                    string6 = "";
                }
                intent.putExtra("key_mv_issue_date", string6);
                if (rh4Var == null || (string7 = rh4Var.getString(16)) == null) {
                    string7 = "";
                }
                intent.putExtra("key_mv_album_cover_url", string7);
                if (rh4Var == null || (string8 = rh4Var.getString(9)) == null) {
                    string8 = "";
                }
                intent.putExtra("key_mv_identification", string8);
                if (rh4Var == null || (string9 = rh4Var.getString(6)) == null) {
                    string9 = "";
                }
                intent.putExtra("key_mv_extra_info", string9);
                intent.putExtra("key_mv_music_duration", rh4Var != null ? rh4Var.getInteger(10) : 0);
                if (rh4Var == null || (string10 = rh4Var.getString(13)) == null) {
                    string10 = "";
                }
                intent.putExtra("key_mv_thumb_path", string10);
                if (rh4Var == null || (string11 = rh4Var.getString(12)) == null) {
                    string11 = "";
                }
                intent.putExtra("key_mv_music_operation_url", string11);
                if (rh4Var != null && (string12 = rh4Var.getString(11)) != null) {
                    str = string12;
                }
                intent.putExtra("key_mv_song_mid", str);
                intent.putExtra("key_mv_report_data", vh4Var.toByteArray());
                intent.setFlags(268435456);
                oq4.l.j(a3.f181960a, "mv", ".ui.MusicMvMainUI", intent, null);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicPlayerMultiTaskHelper", "MusicMultiTaskData parse failed", null);
            }
        }
    }

    @Override // y34.j
    public void b0(MultiTaskInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // y34.j
    public void h0(MultiTaskInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
    }
}
