package com.tencent.mm.plugin.wenote.multitask;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.un;
import dl.zl;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ol4.v;
import org.json.JSONException;
import org.json.JSONObject;
import pl4.r;
import vz1.d2;
import vz1.g4;
import wq4.el4;
import wq4.ll0;
import wq4.r30;
import wq4.tl0;
import wq4.vl0;

/* loaded from: classes13.dex */
public final class j implements y34.j {
    @Override // y34.j
    public void I5(Context context, MultiTaskInfo multiTaskInfo) throws JSONException {
        zl zlVar;
        d2 d2VarV;
        un unVar;
        r rVar;
        o.g(multiTaskInfo, "multiTaskInfo");
        el4 el4Var = new el4();
        try {
            el4Var.parseFrom(multiTaskInfo.field_data);
            r30 r30Var = new r30();
            r30Var.set(2, Boolean.TRUE);
            int integer = el4Var.getInteger(0);
            String string = el4Var.getString(1);
            if (integer == 1) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    zlVar = new zl();
                    zlVar.f214749a = jSONObject.getInt("type");
                    zlVar.f214750b = jSONObject.getString("editorId");
                    zlVar.field_localId = jSONObject.getLong("field_localId");
                    zlVar.f214753e = jSONObject.getString("insertJsonData");
                    zlVar.f214754f = jSONObject.getString("exportJsonData");
                    zlVar.f214755g = jSONObject.getBoolean("isInsert");
                    String string2 = jSONObject.getString("bundleData");
                    if (o.b(string2, "")) {
                        zlVar.f214756h = null;
                    } else {
                        o.d(string2);
                        Bundle bundle = new Bundle();
                        try {
                            JSONObject jSONObject2 = new JSONObject(string2);
                            Iterator<String> itKeys = jSONObject2.keys();
                            o.f(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                o.e(next, "null cannot be cast to non-null type kotlin.String");
                                String str = next;
                                bundle.putString(str, jSONObject2.getString(str));
                            }
                        } catch (Exception e16) {
                            m2.n("MicroMsg.NoteMultiTaskHelper", e16, "jsonToBundle", new Object[0]);
                            bundle = null;
                        }
                        zlVar.f214756h = bundle;
                    }
                    zlVar.f214757i = jSONObject.getInt("itemType");
                    zlVar.f214758j = jSONObject.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    zlVar.f214759k = jSONObject.getInt("intdata");
                    zlVar.f214760l = jSONObject.getBoolean("showShare");
                    zlVar.field_favProto = new tl0();
                    String string3 = jSONObject.getString("field_favProto");
                    if (!x8.K0(string3)) {
                        zlVar.field_favProto.parseFrom(Base64.decode(string3, 0));
                    }
                    zlVar.f214761m = new vl0();
                    String string4 = jSONObject.getString("reportInfo");
                    if (!x8.K0(string4)) {
                        zlVar.f214761m.parseFrom(Base64.decode(string4, 0));
                    }
                    zlVar.f214752d = a3.f181960a;
                } catch (Exception e17) {
                    m2.n("MicroMsg.NoteMultiTaskHelper", e17, "parse NotifyWNNoteOperationEvent", new Object[0]);
                    zlVar = null;
                }
                if (zlVar == null) {
                    m2.e("MicroMsg.NoteMultiTaskHelper", "NotifyWNNoteOperationEvent data is null", null);
                    return;
                }
                try {
                    zlVar.f214756h.putByteArray("key_multi_task_common_info", r30Var.toByteArray());
                } catch (Exception e18) {
                    m2.n("MicroMsg.WebMultiTaskHelper", e18, "onTaskBarItemClicked", new Object[0]);
                }
                if (zlVar.f214749a == 9 && (d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(zlVar.field_localId)) != null) {
                    zlVar.f214750b = d2VarV.field_xml;
                    Bundle bundle2 = new Bundle();
                    ll0 ll0Var = d2VarV.field_favProto.G;
                    o.f(ll0Var, "getNoteInfo(...)");
                    bundle2.putString("noteauthor", ll0Var.f404199d);
                    bundle2.putString("noteeditor", ll0Var.f404200e);
                    bundle2.putLong("edittime", d2VarV.field_updateTime);
                    zlVar.f214756h = bundle2;
                    zlVar.field_favProto = d2VarV.field_favProto;
                    zlVar.f214749a = 2;
                }
                NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
                notifyWNNoteOperationEvent.f51900g = zlVar;
                notifyWNNoteOperationEvent.e();
                return;
            }
            if (integer == 2) {
                try {
                    JSONObject jSONObject3 = new JSONObject(string);
                    unVar = new un();
                    unVar.f214264a = jSONObject3.getLong("msgId");
                    unVar.f214269f = jSONObject3.getString("talker");
                    unVar.f214265b = jSONObject3.getString("noteXmlStr");
                    unVar.f214267d = jSONObject3.getBoolean("showShare");
                    unVar.f214270g = jSONObject3.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                    unVar.f214266c = a3.f181960a;
                } catch (Exception e19) {
                    m2.n("MicroMsg.NoteMultiTaskHelper", e19, "parseOpenNoteFromSessionEventData", new Object[0]);
                    unVar = null;
                }
                if (unVar == null) {
                    m2.e("MicroMsg.NoteMultiTaskHelper", "OpenNoteFromSessionEvent data is null", null);
                    return;
                }
                Bundle bundle3 = new Bundle();
                unVar.f214271h = bundle3;
                bundle3.putByteArray("key_multi_task_common_info", r30Var.toByteArray());
                OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
                openNoteFromSessionEvent.f51947g = unVar;
                openNoteFromSessionEvent.e();
                return;
            }
            if (integer != 3) {
                return;
            }
            m2.j("MicroMsg.NoteMultiTaskHelper", "click WNNoteBanner", null);
            try {
                rVar = new r();
                JSONObject jSONObject4 = new JSONObject(string);
                rVar.f328390d = jSONObject4.getBoolean("topIsOpenFromSession");
                rVar.f328391e = jSONObject4.getLong("topLocalId");
                rVar.f328392f = jSONObject4.getLong("topMsgId");
                rVar.f328393g = jSONObject4.getString("topMsgTalker");
                rVar.f328394h = jSONObject4.getBoolean("isChatRoom");
                rVar.f328395i = jSONObject4.getString("topTitle");
                rVar.f328396m = jSONObject4.getString("topNoteXml");
                rVar.f328397n = jSONObject4.getInt("topLastPosition");
                rVar.f328398o = jSONObject4.getInt("topLastOffset");
                rVar.f328393g = jSONObject4.getString("topMsgTalker");
            } catch (Exception e26) {
                m2.n("MicroMsg.NoteMultiTaskHelper", e26, "parseWNNoteKeepTopItem", new Object[0]);
                rVar = null;
            }
            if (rVar == null) {
                m2.e("MicroMsg.NoteMultiTaskHelper", "WNNoteKeepTopItem data is null", null);
                return;
            }
            Bundle bundle4 = new Bundle();
            bundle4.putByteArray("key_multi_task_common_info", r30Var.toByteArray());
            if (rVar.f328390d) {
                m2.j("MicroMsg.NoteMultiTaskHelper", "isOpenFromSession: true", null);
                v vVar = new v();
                vVar.f320566p = nl4.f.A2(rVar);
                vVar.f320567q = 3;
                vVar.f320562i.f320570b = rVar.f328394h ? 3 : 2;
                ((ol4.f) ol4.f.aa()).f320551d = vVar;
                vl0 vl0Var = new vl0();
                vl0Var.f412605d = 8;
                vVar.s(rVar.f328396m, Long.valueOf(rVar.f328392f), rVar.f328393g, true, a3.f181960a, rVar.f328397n, rVar.f328398o, vl0Var, bundle4);
                return;
            }
            m2.j("MicroMsg.NoteMultiTaskHelper", "isOpenFromSession: false", null);
            ol4.o oVar = new ol4.o();
            oVar.f320566p = nl4.f.A2(rVar);
            oVar.f320567q = 3;
            oVar.f320562i.f320570b = 1;
            ((ol4.f) ol4.f.aa()).f320551d = oVar;
            vl0 vl0Var2 = new vl0();
            vl0Var2.f412605d = 8;
            oVar.t(rVar.f328391e, a3.f181960a, rVar.f328396m, Boolean.TRUE, rVar.f328397n, rVar.f328398o, vl0Var2, null, bundle4.getByteArray("key_multi_task_common_info"));
        } catch (Exception e27) {
            m2.e("MicroMsg.NoteMultiTaskHelper", e27.getMessage(), null);
        }
    }

    @Override // y34.j
    public void b0(MultiTaskInfo multiTaskInfo) {
        o.g(multiTaskInfo, "multiTaskInfo");
    }

    @Override // y34.j
    public void h0(MultiTaskInfo multiTaskInfo) {
        o.g(multiTaskInfo, "multiTaskInfo");
    }
}
