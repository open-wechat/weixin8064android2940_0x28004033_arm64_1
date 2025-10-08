package com.tencent.mm.plugin.mv.ui.shake;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.pluginsdk.ui.tools.i0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import da3.j2;
import java.lang.reflect.InvocationTargetException;
import nt0.k2;
import q90.z4;
import r90.s4;
import tw4.c1;
import wq4.i72;
import wq4.j72;
import wq4.rh4;
import x50.o0;
import y50.r0;

/* loaded from: classes9.dex */
public class d implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142124a;

    public d(MusicMainUINew musicMainUINew) {
        this.f142124a = musicMainUINew;
    }

    @Override // tw4.c1
    public void l(int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapE0;
        MusicMainUINew musicMainUINew = this.f142124a;
        if (i16 == 0) {
            i72 i72VarA = musicMainUINew.F.a(musicMainUINew.getContext());
            rn0.q qVar = new rn0.q();
            qVar.f347435i = 76;
            qVar.f347423f = i72VarA.getString(0);
            qVar.f347427g = i72VarA.getString(1);
            qVar.Y = i72VarA.getString(12);
            qVar.f347439j = i72VarA.getString(4) != null ? i72VarA.getString(4) : "";
            qVar.f347443k = "";
            qVar.U = i72VarA.getString(2) != null ? i72VarA.getString(2) : "";
            qVar.V = "";
            qVar.f347415d = "wx5aa333606550dfd5";
            i0 i0Var = new i0();
            i0Var.f181228b = i72VarA.getString(8);
            i0Var.f181229c = i72VarA.getString(6);
            i0Var.f181242p = i72VarA.getString(18);
            i0Var.f181232f = i72VarA.getString(8);
            i0Var.f181228b = i72VarA.getString(8);
            i0Var.f181229c = i72VarA.getString(6);
            i0Var.f181234h = i72VarA.getString(1);
            i0Var.f181235i = i72VarA.getString(7);
            i0Var.f181236j = i72VarA.getString(9);
            i0Var.f181237k = String.valueOf(i72VarA.getLong(11));
            i0Var.f181238l = i72VarA.getString(13);
            i0Var.f181240n = i72VarA.getInteger(14);
            i0Var.f181239m = i72VarA.getString(12);
            i0Var.f181241o = ((j72) i72VarA.getCustom(17)) != null ? ((j72) i72VarA.getCustom(17)).getString(0) : "";
            i0Var.f181243q = "wx485a97c844086dc9";
            qVar.f(i0Var);
            String strT = rn0.q.t(qVar, null, null);
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", strT);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            d0 d0Var = d0.f142125a;
            d0.f142126b.f57403q = 0L;
            d0Var.a(254);
            oq4.l.v(musicMainUINew.getContext(), ".ui.transmit.MsgRetransmitUI", intent, 1);
            return;
        }
        if (i16 != 1) {
            return;
        }
        i72 i72VarA2 = musicMainUINew.F.a(musicMainUINew.getContext());
        rh4 rh4Var = new rh4();
        iv0.r rVar = musicMainUINew.f142092n;
        rh4Var.set(4, i72VarA2.getString(1));
        rh4Var.set(5, i72VarA2.getString(7));
        rh4Var.set(7, i72VarA2.getString(9));
        rh4Var.set(8, Long.valueOf(i72VarA2.getLong(11)));
        rh4Var.set(9, i72VarA2.getString(13));
        rh4Var.set(10, Integer.valueOf(i72VarA2.getInteger(14)));
        rh4Var.set(6, i72VarA2.getString(12));
        rh4Var.set(12, ((j72) i72VarA2.getCustom(17)) != null ? ((j72) i72VarA2.getCustom(17)).getString(0) : "");
        rh4Var.set(11, i72VarA2.getString(18));
        rh4Var.set(17, "wx485a97c844086dc9");
        d0 d0Var2 = d0.f142125a;
        d0.f142126b.f57403q = 0L;
        d0Var2.a(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR);
        AppCompatActivity context = musicMainUINew.getContext();
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = rVar.f272616p;
        wXMusicObject.musicDataUrl = rVar.f272614n;
        String str = rVar.f272615o;
        wXMusicObject.musicLowBandUrl = str;
        wXMusicObject.musicLowBandDataUrl = str;
        wXMusicObject.songAlbumUrl = i72VarA2.getString(8);
        wXMusicObject.songLyric = i72VarA2.getString(6);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.title = i72VarA2.getString(0);
        wXMediaMessage.description = rVar.f272611h;
        wXMediaMessage.messageExt = i72VarA2.getString(12) != null ? i72VarA2.getString(12) : "";
        ((o0) ((r0) n0.c(r0.class))).getClass();
        String strF = j2.f(rVar);
        if (strF == null || !w6.k(strF)) {
            bitmapE0 = null;
        } else {
            Float fValueOf = Float.valueOf(context.getResources().getDimension(R.dimen.f36678hg));
            bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(strF, fValueOf.intValue(), fValueOf.intValue(), 0.0f);
        }
        if (bitmapE0 != null) {
            wXMediaMessage.thumbData = x8.a(bitmapE0, true);
        } else {
            wXMediaMessage.thumbData = x8.a(com.tencent.mm.sdk.platformtools.x.X(oj.C() ? R.drawable.ar6 : R.drawable.ar7), true);
        }
        Intent intent2 = new Intent();
        Bundle bundle = new Bundle();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        req.toBundle(bundle);
        intent2.putExtra("Ksnsupload_timeline", bundle);
        intent2.putExtra("Ksnsupload_musicid", rVar.f272608e);
        ds.i0 i0Var2 = (ds.i0) n0.c(ds.i0.class);
        ((o0) ((r0) n0.c(r0.class))).getClass();
        if (((cs.c) i0Var2).Ia(j2.d(rVar))) {
            intent2.putExtra("Ksnsupload_appid", "wx5aa333606550dfd5");
        }
        ((o0) ((r0) n0.c(r0.class))).getClass();
        intent2.putExtra("Ksnsupload_appname", j2.e(rVar));
        String strA = k2.a("music_player");
        k2.d().c(strA, true).i("prePublishId", "music_player");
        intent2.putExtra("reportSessionId", strA);
        intent2.putExtra("Ksnsupload_music_share_object_xml", ((tv0.r) ((z4) ((s4) n0.c(s4.class))).aa(rh4Var)).a());
        intent2.putExtra("Ksnsupload_type", 25);
        intent2.putExtra("need_result", true);
        oq4.l.w((MMActivity) musicMainUINew.getHostActivity(), ".plugin.sns.ui.SnsUploadUI", intent2, 1, new e(musicMainUINew));
    }
}
