package nl4;

import android.os.Bundle;
import android.util.Base64;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.un;
import dl.zl;
import org.json.JSONException;
import org.json.JSONObject;
import pl4.r;
import tw4.u7;
import vt.i0;
import vz1.d2;
import vz1.g4;
import wq4.ll0;
import wq4.tl0;
import wq4.vl0;
import wt.e0;
import zh1.h0;

/* loaded from: classes13.dex */
public class g extends h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) throws JSONException {
        zl zlVar;
        d2 d2VarV;
        un unVar;
        r rVar;
        if (ballInfo == null || ballInfo.G == null) {
            return;
        }
        m2.j("MicroMsg.Fav.NoteFloatBallHelper", "handleBallInfoClicked, openNote ballInfo:%s", ballInfo);
        String string = ballInfo.G.getString("eventData");
        int i16 = ballInfo.G.getInt("eventType");
        if (i16 != 1) {
            if (i16 == 2) {
                try {
                    lf0.g gVar = new lf0.g(string);
                    unVar = new un();
                    unVar.f214264a = gVar.getLong("msgId");
                    unVar.f214269f = gVar.getString("talker");
                    unVar.f214265b = gVar.getString("noteXmlStr");
                    unVar.f214267d = gVar.getBoolean("showShare");
                    unVar.f214270g = gVar.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                    unVar.f214266c = a3.f181960a;
                } catch (Exception e16) {
                    m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "parseOpenNoteFromSessionEventData", new Object[0]);
                    unVar = null;
                }
                if (unVar == null) {
                    m2.e("MicroMsg.Fav.NoteFloatBallHelper", "OpenNoteFromSessionEvent data is null", null);
                    return;
                }
                OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
                openNoteFromSessionEvent.f51947g = unVar;
                openNoteFromSessionEvent.e();
                return;
            }
            if (i16 != 3) {
                return;
            }
            m2.j("MicroMsg.Fav.NoteFloatBallHelper", "click WNNoteBanner", null);
            try {
                rVar = new r();
                JSONObject jSONObject = new JSONObject(string);
                rVar.f328390d = jSONObject.getBoolean("topIsOpenFromSession");
                rVar.f328391e = jSONObject.getLong("topLocalId");
                rVar.f328392f = jSONObject.getLong("topMsgId");
                rVar.f328393g = jSONObject.getString("topMsgTalker");
                rVar.f328394h = jSONObject.getBoolean("isChatRoom");
                rVar.f328395i = jSONObject.getString("topTitle");
                rVar.f328396m = jSONObject.getString("topNoteXml");
                rVar.f328397n = jSONObject.getInt("topLastPosition");
                rVar.f328398o = jSONObject.getInt("topLastOffset");
                rVar.f328393g = jSONObject.getString("topMsgTalker");
            } catch (Exception e17) {
                m2.n("MicroMsg.Fav.NoteFloatBallHelper", e17, "parseWNNoteKeepTopItem", new Object[0]);
                rVar = null;
            }
            if (rVar == null) {
                m2.e("MicroMsg.Fav.NoteFloatBallHelper", "WNNoteKeepTopItem data is null", null);
                return;
            } else {
                f.z2(rVar, true);
                return;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            zlVar = new zl();
            zlVar.f214749a = jSONObject2.getInt("type");
            zlVar.f214750b = jSONObject2.getString("editorId");
            zlVar.field_localId = jSONObject2.getLong("field_localId");
            zlVar.f214753e = jSONObject2.getString("insertJsonData");
            zlVar.f214754f = jSONObject2.getString("exportJsonData");
            zlVar.f214755g = jSONObject2.getBoolean("isInsert");
            String string2 = jSONObject2.getString("bundleData");
            if (string2.equals("")) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("openFormFloatBall", true);
                zlVar.f214756h = bundle;
            } else {
                zlVar.f214756h = f.y2(string2);
            }
            zlVar.f214757i = jSONObject2.getInt("itemType");
            zlVar.f214758j = jSONObject2.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
            zlVar.f214759k = jSONObject2.getInt("intdata");
            zlVar.f214760l = jSONObject2.getBoolean("showShare");
            zlVar.field_favProto = new tl0();
            String string3 = jSONObject2.getString("field_favProto");
            if (!x8.K0(string3)) {
                zlVar.field_favProto.parseFrom(Base64.decode(string3, 0));
            }
            zlVar.f214761m = new vl0();
            String string4 = jSONObject2.getString("reportInfo");
            if (!x8.K0(string4)) {
                zlVar.f214761m.parseFrom(Base64.decode(string4, 0));
            }
            zlVar.f214752d = a3.f181960a;
        } catch (Exception e18) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e18, "parse NotifyWNNoteOperationEvent", new Object[0]);
            zlVar = null;
        }
        if (zlVar == null) {
            m2.e("MicroMsg.Fav.NoteFloatBallHelper", "NotifyWNNoteOperationEvent data is null", null);
            return;
        }
        if (zlVar.f214749a == 9 && (d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(zlVar.field_localId)) != null) {
            zlVar.f214750b = d2VarV.field_xml;
            Bundle bundle2 = new Bundle();
            ll0 ll0Var = d2VarV.field_favProto.G;
            if (ll0Var != null) {
                bundle2.putString("noteauthor", ll0Var.f404199d);
                bundle2.putString("noteeditor", ll0Var.f404200e);
            }
            bundle2.putLong("edittime", d2VarV.field_updateTime);
            zlVar.f214756h = bundle2;
            zlVar.field_favProto = d2VarV.field_favProto;
            zlVar.f214749a = 2;
        }
        d2 d2VarV2 = ((o) ((g4) n0.c(g4.class))).Ta().v(zlVar.field_localId);
        long j16 = zlVar.field_localId;
        if (j16 != -1 && d2VarV2 == null) {
            m2.e("MicroMsg.Fav.NoteFloatBallHelper", "innerGoToFavItemInfo favItemInfo id deleted", null);
            u7.makeText(a3.f181960a, R.string.h_s, 0).show();
            ((i0) ((e0) n0.c(e0.class))).da().P(ballInfo);
        } else {
            if (j16 == -1) {
                zlVar.f214759k = 4;
            }
            NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
            notifyWNNoteOperationEvent.f51900g = zlVar;
            notifyWNNoteOperationEvent.e();
        }
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }
}
