package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public class pb extends o2 {

    /* renamed from: J */
    public final Set f195092J;
    public final boolean K;
    public final wu0.g L;

    public pb(Context context, String str, com.tencent.mm.ui.q9 q9Var) {
        super(context, q9Var);
        this.f195092J = new HashSet();
        boolean zA = pz4.l0.f331997a.a();
        this.K = zA;
        if (zA) {
            wu0.f fVar = new wu0.f();
            fVar.f417299t = true;
            fVar.f417289j = 132;
            fVar.f417290k = 132;
            fVar.f417294o = R.drawable.bgo;
            this.L = fVar.a();
        }
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void E() {
        Cursor cursorJ = j();
        if (cursorJ != null) {
            qb qbVar = null;
            if (!cursorJ.isClosed() && cursorJ.moveToFirst()) {
                HashSet hashSet = new HashSet();
                do {
                    int columnIndex = cursorJ.getColumnIndex("talker");
                    String string = columnIndex >= 0 ? cursorJ.getString(columnIndex) : null;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                        hashSet.add(string);
                    }
                } while (cursorJ.moveToNext());
                qb qbVar2 = new qb(null);
                if (!hashSet.isEmpty()) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (com.tencent.mm.storage.d3.z3(str)) {
                            qbVar2.f195158a++;
                        } else {
                            if (str == null) {
                                str = "";
                            }
                            if (str.startsWith("gh_")) {
                                qbVar2.f195159b++;
                            } else {
                                qbVar2.f195160c++;
                            }
                        }
                    }
                }
                qbVar = qbVar2;
            }
            if (qbVar != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, 4, null, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), String.format(Locale.US, "%d:%d:%d", Integer.valueOf(qbVar.f195159b), Integer.valueOf(qbVar.f195158a), Integer.valueOf(qbVar.f195160c)), null, 0, 0, 0, 0, pz4.o0.f332003b);
            }
        }
        super.E();
    }

    @Override // com.tencent.mm.ui.conversation.o2, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        com.tencent.mm.storage.p3 p3Var;
        String str;
        View view2 = super.getView(i16, view, viewGroup);
        n2 n2Var = (n2) view2.getTag();
        String strB = null;
        boolean z16 = this.K;
        if (z16) {
            com.tencent.mm.storage.p3 p3Var2 = (com.tencent.mm.storage.p3) getItem(i16);
            ImageView imageView = n2Var.f194985b;
            String strL1 = p3Var2.l1();
            String strJ = p3Var2.j();
            List list = w55.j.f389080a;
            if ("offline_scan_result".equals(strL1)) {
                imageView.setImageResource(R.drawable.c0b);
            } else if (strL1 != null && !((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(strL1) && !TextUtils.isEmpty(strJ)) {
                Map mapC = com.tencent.mm.sdk.platformtools.da.c(strJ, "msg", null);
                if (com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.type"), 0) != 1 ? com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.show_icon_and_display_name"), 0) == 0 ? !strL1.startsWith("follow_live") || (str = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.title.avatar")) == null : (str = (String) mapC.get(".msg.appmsg.mmreader.template_header.icon_url")) == null : (str = (String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.app.avatar_url")) == null) {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    vu0.a.b().h(str, imageView, this.L);
                }
            }
        }
        if (n2Var.f194986c.getText() == null) {
            return view2;
        }
        String string = n2Var.f194986c.getText().toString();
        if (com.tencent.mm.storage.d3.z3(string)) {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(string);
            if (b5VarDa != null) {
                strB = b5VarDa.field_nickname;
            }
        } else {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(string);
            Context context = view2.getContext();
            if (z16 && (p3Var = (com.tencent.mm.storage.p3) getItem(i16)) != null) {
                strB = w55.j.b(p3Var.l1(), p3Var.j(), context);
            }
            if (TextUtils.isEmpty(strB)) {
                strB = strC;
            }
        }
        if (!(string != null ? string : "").equals(strB)) {
            n2Var.f194986c.setText(strB);
        }
        return view2;
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        Cursor cursorJ;
        c();
        com.tencent.mm.storage.w8 w8Var = (com.tencent.mm.storage.w8) nt0.n8.b().w();
        try {
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = w8Var.f183875e;
            if (z16) {
                sb6.append("SELECT message.content,subquery.talker,subquery.msgId,subquery.createTime,subquery.digest FROM (");
            }
            sb6.append("SELECT talker,msgId,MAX(createTime) AS createTime,digest FROM NotifyMessageRecord WHERE talker IS NOT NULL AND LENGTH(talker) > 0 AND talker != 'notifymessage' GROUP BY talker ORDER BY createTime DESC");
            if (z16) {
                sb6.append(") AS subquery LEFT JOIN message AS message ON message.msgId = subquery.msgId");
            }
            cursorJ = w8Var.f183874d.j(sb6.toString(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[getNotifyMsgConversationCursor] exception %s", e16.toString());
        }
        if (cursorJ != null) {
            cursorJ.moveToFirst();
        } else {
            cursorJ = null;
        }
        s(cursorJ);
        com.tencent.mm.ui.q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.conversation.o2, com.tencent.mm.ui.r9
    /* renamed from: t */
    public com.tencent.mm.storage.p3 d(com.tencent.mm.storage.p3 p3Var, Cursor cursor) {
        if (p3Var == null) {
            p3Var = new com.tencent.mm.storage.p3();
        }
        int columnIndex = cursor.getColumnIndex("talker");
        p3Var.e2(columnIndex >= 0 ? cursor.getString(columnIndex) : null);
        if (this.K) {
            int columnIndex2 = cursor.getColumnIndex("content");
            p3Var.t1(columnIndex2 >= 0 ? cursor.getString(columnIndex2) : null);
        }
        int columnIndex3 = cursor.getColumnIndex("createTime");
        p3Var.u1(columnIndex3 >= 0 ? cursor.getLong(columnIndex3) : 0L);
        int columnIndex4 = cursor.getColumnIndex("digest");
        p3Var.v1(columnIndex4 >= 0 ? cursor.getString(columnIndex4) : null);
        p3Var.W1("notifymessage");
        p3Var.Z1(2);
        p3Var.P1(1);
        p3Var.b2(0);
        p3Var.V1(Integer.toString(1));
        p3Var.y1("");
        return p3Var;
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void x(com.tencent.mm.storage.p3 p3Var, boolean z16, int i16, boolean z17, View view) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(p3Var.l1())) {
            return;
        }
        ((HashSet) this.f195092J).add(p3Var.l1());
    }
}
