package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class x3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: e, reason: collision with root package name */
    public final fu2.a f130940e;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f130946n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ MyChatRoomListView f130947o;

    /* renamed from: d, reason: collision with root package name */
    public final List f130939d = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final fu2.a f130941f = new fu2.a(5, null, false, null, null, new fu2.d(true, false, false));

    /* renamed from: g, reason: collision with root package name */
    public boolean f130942g = false;

    /* renamed from: h, reason: collision with root package name */
    public final List f130943h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final List f130944i = new CopyOnWriteArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f130945m = false;

    public x3(MyChatRoomListView myChatRoomListView, boolean z16) {
        this.f130947o = myChatRoomListView;
        this.f130940e = new fu2.a(1, null, false, myChatRoomListView.Y1.getString(R.string.fod));
        this.f130946n = false;
        this.f130946n = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "MyChatroomAdapter enableCollapse = " + z16, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((CopyOnWriteArrayList) this.f130939d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((fu2.a) ((CopyOnWriteArrayList) this.f130939d).get(i16)).f233636a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws JSONException {
        if (h3Var == null) {
            return;
        }
        ChatroomData chatroomDataV = v(i16);
        List list = this.f130939d;
        int iIndexOf = 0;
        if (chatroomDataV != null && getItemViewType(i16) == 2) {
            iIndexOf = i16 - ((CopyOnWriteArrayList) list).indexOf(this.f130940e);
        }
        int i17 = iIndexOf;
        ChatroomData chatroomDataV2 = v(i16);
        int itemViewType = getItemViewType(i16);
        MyChatRoomListView myChatRoomListView = this.f130947o;
        if (chatroomDataV2 != null) {
            ArrayList arrayList = (ArrayList) this.f130943h;
            if (!arrayList.contains(chatroomDataV2.chatroom_name)) {
                arrayList.add(chatroomDataV2.chatroom_name);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reportStr", chatroomDataV2.report_str);
                } catch (Exception unused) {
                }
                com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                if (itemViewType == 2) {
                    fVar.k(1001L, i17, 1L, 0L, myChatRoomListView.f130599b2, myChatRoomListView.f130598a2, chatroomDataV2.appid, chatroomDataV2.chatroom_name, jSONObject.toString());
                } else if (itemViewType == 4) {
                    fVar.k(1002L, i17, 1L, 0L, myChatRoomListView.f130599b2, myChatRoomListView.f130598a2, chatroomDataV2.appid, chatroomDataV2.chatroom_name, jSONObject.toString());
                }
            }
        }
        fu2.a aVar = (fu2.a) ((CopyOnWriteArrayList) list).get(i16);
        int i18 = MyChatRoomListView.f130597j2;
        myChatRoomListView.getClass();
        ((t0) h3Var).h(aVar, null, i17, myChatRoomListView.f130599b2, myChatRoomListView.f130598a2, myChatRoomListView.f130600c2);
        if (h3Var instanceof w0) {
            fu2.d dVar = ((fu2.a) ((CopyOnWriteArrayList) list).get(i16)).f233641f;
            ((w0) h3Var).i(dVar.f233650a, dVar.f233651b);
            h3Var.itemView.setOnClickListener(new w3(this, i16, h3Var, dVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.h3 onCreateViewHolder(android.view.ViewGroup r4, int r5) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView r2 = r3.f130947o
            if (r5 == r0) goto L37
            r0 = 2
            if (r5 == r0) goto L24
            r0 = 3
            if (r5 == r0) goto L37
            r0 = 5
            if (r5 == r0) goto L11
            r4 = 0
            goto L4a
        L11:
            com.tencent.mm.plugin.game.chatroom.view.w0 r5 = new com.tencent.mm.plugin.game.chatroom.view.w0
            android.content.Context r0 = r2.Y1
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 2131497224(0x7f0c1108, float:1.8618035E38)
            android.view.View r4 = r0.inflate(r2, r4, r1)
            r5.<init>(r4)
            goto L49
        L24:
            com.tencent.mm.plugin.game.chatroom.view.v0 r5 = new com.tencent.mm.plugin.game.chatroom.view.v0
            android.content.Context r0 = r2.Y1
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 2131498187(0x7f0c14cb, float:1.8619988E38)
            android.view.View r4 = r0.inflate(r2, r4, r1)
            r5.<init>(r4)
            goto L49
        L37:
            com.tencent.mm.plugin.game.chatroom.view.i1 r5 = new com.tencent.mm.plugin.game.chatroom.view.i1
            android.content.Context r0 = r2.Y1
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 2131493554(0x7f0c02b2, float:1.8610591E38)
            android.view.View r4 = r0.inflate(r2, r4, r1)
            r5.<init>(r4)
        L49:
            r4 = r5
        L4a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.x3.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.h3");
    }

    public final ChatroomData v(int i16) {
        fu2.a aVar;
        List list = this.f130939d;
        if (i16 >= ((CopyOnWriteArrayList) list).size() || i16 < 0 || (aVar = (fu2.a) ((CopyOnWriteArrayList) list).get(i16)) == null) {
            return null;
        }
        return j1.b(aVar);
    }

    public void w(boolean z16) {
        List list = this.f130939d;
        ((CopyOnWriteArrayList) list).clear();
        ((CopyOnWriteArrayList) list).add(this.f130940e);
        this.f130945m = z16;
        MyChatRoomListView myChatRoomListView = this.f130947o;
        fu2.a aVar = this.f130941f;
        List list2 = this.f130944i;
        if (z16) {
            aVar.f233641f.f233650a = true;
            ((CopyOnWriteArrayList) list).addAll(list2);
            notifyItemRangeInserted(4, ((CopyOnWriteArrayList) list2).size() - 3);
            myChatRoomListView.getClass();
        } else {
            ((CopyOnWriteArrayList) list).addAll(((CopyOnWriteArrayList) list2).subList(0, 3));
            aVar.f233641f.f233650a = false;
            androidx.recyclerview.widget.h3 h3VarO0 = myChatRoomListView.o0(3);
            if (h3VarO0 != null) {
                h3VarO0.itemView.getGlobalVisibleRect(new Rect());
            }
            myChatRoomListView.getClass();
            notifyItemRangeRemoved(4, ((CopyOnWriteArrayList) list2).size() - 3);
        }
        ((CopyOnWriteArrayList) list).add(aVar);
        notifyItemChanged(((CopyOnWriteArrayList) list).size() - 1);
    }

    public synchronized void x(List list) {
        if (list != null) {
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(new fu2.a(2, (MyChatroomInfo) it.next()));
            }
            this.f130947o.getClass();
            ((CopyOnWriteArrayList) this.f130939d).clear();
            if (list.size() != 0) {
                ((CopyOnWriteArrayList) this.f130939d).add(0, this.f130940e);
                ((CopyOnWriteArrayList) this.f130944i).clear();
                ((CopyOnWriteArrayList) this.f130944i).addAll(linkedList);
                if (list.size() <= 3 || !this.f130946n) {
                    ((CopyOnWriteArrayList) this.f130939d).addAll(linkedList);
                } else {
                    if (this.f130941f.f233641f.f233650a) {
                        ((CopyOnWriteArrayList) this.f130939d).addAll(1, linkedList);
                    } else {
                        ((CopyOnWriteArrayList) this.f130939d).addAll(1, linkedList.subList(0, 3));
                        long j16 = 0;
                        for (int i16 = 3; i16 < list.size(); i16++) {
                            j16 += ((MyChatroomInfo) list.get(i16)).unread_msg_count;
                        }
                        if (j16 > 0) {
                            this.f130941f.f233641f.f233651b = true;
                        }
                    }
                    ((CopyOnWriteArrayList) this.f130939d).add(this.f130941f);
                }
                if (!this.f130942g) {
                    this.f130942g = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("GroupNum", linkedList.size());
                    } catch (JSONException unused) {
                    }
                    com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                    MyChatRoomListView myChatRoomListView = this.f130947o;
                    fVar.k(1001L, 0L, 1L, 0L, myChatRoomListView.f130599b2, myChatRoomListView.f130598a2, "", "", jSONObject.toString());
                }
            }
            notifyDataSetChanged();
        }
    }
}
