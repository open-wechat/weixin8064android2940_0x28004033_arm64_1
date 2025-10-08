package of2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.y;
import dz0.w6;
import gl.dd;
import gl.r4;
import ht4.l0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.f0;
import oh5.n;
import wq4.l61;
import wq4.p82;
import wq4.tq0;
import wq4.u51;
import wq4.w82;
import wq4.x82;

/* loaded from: classes2.dex */
public final class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ c f319295a;

    /* renamed from: b */
    public final /* synthetic */ int f319296b;

    /* renamed from: c */
    public final /* synthetic */ List f319297c;

    public b(c cVar, int i16, List list) {
        this.f319295a = cVar;
        this.f319296b = i16;
        this.f319297c = list;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object next;
        c cVar;
        int i16;
        Object next2;
        int i17;
        Object next3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i18 = fVar.f66520a;
        int i19 = fVar.f66521b;
        StringBuilder sb6 = new StringBuilder("requestDiffData: ");
        sb6.append(i18);
        sb6.append(", ");
        sb6.append(i19);
        sb6.append(", scene=");
        c cVar2 = this.f319295a;
        sb6.append(cVar2.f319298a);
        sb6.append(" tabIndex=");
        sb6.append(this.f319296b);
        m2.j("CgiFinderBatchGetMentionInfo", sb6.toString(), null);
        if (i18 == 0 && i19 == 0) {
            int i26 = 1;
            w82 w82Var = (w82) ((tq0) fVar.f66523d).getCustom(1);
            if (w82Var != null) {
                m2.j("CgiFinderBatchGetMentionInfo", "FinderMentionList size " + w82Var.getList(0).size(), null);
                o.f(w82Var.getList(0), "getMentions(...)");
                if (!r3.isEmpty()) {
                    LinkedList<p82> list = w82Var.getList(0);
                    o.f(list, "getMentions(...)");
                    for (p82 p82Var : list) {
                        int iIntValue = ((Number) ((g) ((n) a20.P9).getValue()).p()).intValue();
                        int i27 = 34;
                        int i28 = cVar2.f319298a;
                        List list2 = this.f319297c;
                        if (iIntValue == i26) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    i17 = i28;
                                    next3 = null;
                                    break;
                                }
                                next3 = it.next();
                                i17 = i28;
                                if (p82Var.getLong(i27) == ((sf2.g) next3).f355358d.field_svrMentionId) {
                                    break;
                                }
                                i28 = i17;
                                i27 = 34;
                            }
                            sf2.g gVar = (sf2.g) next3;
                            if (gVar != null) {
                                dd ddVar = gVar.f355358d;
                                if ((ddVar.field_followFlag == p82Var.getInteger(35) && ddVar.field_extFlag == p82Var.getInteger(10) && o.b(ddVar.field_thankInfo, (x82) p82Var.getCustom(38)) && o.b(ddVar.field_help_promotion_info, (u51) p82Var.getCustom(54))) ? false : true) {
                                    m2.j("CgiFinderBatchGetMentionInfo", "requestDiffData update mentionId: " + ddVar.field_svrMentionId + ", extFlag: " + ddVar.field_extFlag + "->" + p82Var.getInteger(10) + ", followFlag: " + ddVar.field_followFlag + "->" + p82Var.getInteger(35) + ", thankInfo: " + ddVar.field_thankInfo + "->" + ((x82) p82Var.getCustom(38)), null);
                                }
                                ddVar.field_followFlag = p82Var.getInteger(35);
                                ddVar.field_extFlag = p82Var.getInteger(10);
                                ddVar.field_thankInfo = (x82) p82Var.getCustom(38);
                                ddVar.field_finderIdentity = (l61) p82Var.getCustom(40);
                                ddVar.field_thankIconType = p82Var.getInteger(52);
                                ddVar.field_help_promotion_info = (u51) p82Var.getCustom(54);
                                ddVar.field_svrMention = p82Var;
                                int i29 = i17;
                                m2.j("Finder.FinderMentionLogic", "updateMention mentionId=" + ddVar.field_svrMentionId + " success=" + ((w6) n0.c(w6.class)).Rd(i29 != 1 ? i29 != 2 ? 0 : 1 : 2).update(ddVar.systemRowid, ddVar), null);
                            }
                            cVar = cVar2;
                            i16 = 1;
                        } else {
                            Iterator it5 = list2.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                                if (p82Var.getLong(34) == ((sf2.g) next).f355358d.field_svrMentionId) {
                                    break;
                                }
                            }
                            sf2.g gVar2 = (sf2.g) next;
                            if (gVar2 != null) {
                                int integer = p82Var.getInteger(35);
                                dd ddVar2 = gVar2.f355358d;
                                ddVar2.field_followFlag = integer;
                                ddVar2.field_thankIconType = p82Var.getInteger(52);
                                i16 = 1;
                                l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(i28 != 1 ? i28 != 2 ? 0 : 1 : 2);
                                char c16 = i28 != 1 ? i28 != 2 ? (char) 0 : (char) 1 : (char) 2;
                                int i36 = r4.T2;
                                String str = c16 == 1 ? "WxIdentityMsg" : "FinderIdentityMsg";
                                StringBuilder sb7 = new StringBuilder("UPDATE ");
                                sb7.append(str);
                                sb7.append(" SET followFlag=");
                                sb7.append(ddVar2.field_followFlag);
                                sb7.append(" WHERE id=");
                                cVar = cVar2;
                                sb7.append(ddVar2.field_id);
                                String string = sb7.toString();
                                m2.j("Finder.FinderMentionLogic", "updateMentionFollowFlag sql:" + string + ", success:" + l0VarRd.execSQL(str, string) + ", flag:" + ddVar2.field_followFlag, null);
                            } else {
                                cVar = cVar2;
                                i16 = 1;
                            }
                            Iterator it6 = list2.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it6.next();
                                if ((p82Var.getLong(34) == ((sf2.g) next2).f355358d.field_svrMentionId ? i16 : 0) != 0) {
                                    break;
                                }
                            }
                            sf2.g gVar3 = (sf2.g) next2;
                            if (gVar3 != null) {
                                StringBuilder sb8 = new StringBuilder("requestDiffData updateExtFlag mentionId=");
                                dd ddVar3 = gVar3.f355358d;
                                sb8.append(ddVar3.field_svrMentionId);
                                sb8.append(" originalFlag=");
                                sb8.append(ddVar3.field_extFlag);
                                sb8.append(" newFlag=");
                                sb8.append(p82Var.getInteger(10));
                                m2.j("CgiFinderBatchGetMentionInfo", sb8.toString(), null);
                                ddVar3.field_extFlag = p82Var.getInteger(10);
                                ddVar3.field_thankIconType = p82Var.getInteger(52);
                                y.f214881a.l(ddVar3, i28);
                            }
                        }
                        i26 = i16;
                        cVar2 = cVar;
                    }
                    v.V(new a(cVar2));
                }
            }
        }
        return f0.f319900a;
    }
}
