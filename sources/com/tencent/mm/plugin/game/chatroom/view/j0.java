package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class j0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: e, reason: collision with root package name */
    public final fu2.a f130774e;

    /* renamed from: f, reason: collision with root package name */
    public final fu2.a f130775f;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ChatRoomListView f130779m;

    /* renamed from: d, reason: collision with root package name */
    public final List f130773d = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f130776g = false;

    /* renamed from: h, reason: collision with root package name */
    public final List f130777h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final Map f130778i = new HashMap();

    public j0(ChatRoomListView chatRoomListView) {
        this.f130779m = chatRoomListView;
        this.f130774e = new fu2.a(1, null, false, chatRoomListView.Y1.getString(R.string.fod));
        this.f130775f = new fu2.a(3, null, false, chatRoomListView.Y1.getString(R.string.fox));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((CopyOnWriteArrayList) this.f130773d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((fu2.a) ((CopyOnWriteArrayList) this.f130773d).get(i16)).f233636a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r31, int r32) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.j0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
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
            com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView r2 = r3.f130779m
            if (r5 == r0) goto L37
            r0 = 2
            if (r5 == r0) goto L24
            r0 = 3
            if (r5 == r0) goto L37
            r0 = 4
            if (r5 == r0) goto L11
            r4 = 0
            goto L4a
        L11:
            com.tencent.mm.plugin.game.chatroom.view.e1 r5 = new com.tencent.mm.plugin.game.chatroom.view.e1
            android.content.Context r0 = r2.Y1
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 2131498559(0x7f0c163f, float:1.8620743E38)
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.j0.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.h3");
    }

    public final ChatroomData v(int i16) {
        fu2.a aVar;
        List list = this.f130773d;
        if (i16 >= ((CopyOnWriteArrayList) list).size() || i16 < 0 || (aVar = (fu2.a) ((CopyOnWriteArrayList) list).get(i16)) == null) {
            return null;
        }
        return j1.b(aVar);
    }

    public void w() {
        ChatRoomListView chatRoomListView = this.f130779m;
        if (chatRoomListView.f130500f2 == null) {
            return;
        }
        List list = this.f130773d;
        fu2.a aVar = this.f130774e;
        int iIndexOf = ((CopyOnWriteArrayList) list).indexOf(aVar);
        fu2.a aVar2 = this.f130775f;
        int iIndexOf2 = ((CopyOnWriteArrayList) list).indexOf(aVar2);
        if (iIndexOf >= 0) {
            aVar.f233640e = chatRoomListView.f130500f2;
            aVar2.f233640e = null;
            aVar2.f233639d = chatRoomListView.Y1.getString(R.string.fox);
        } else {
            aVar.f233640e = null;
            aVar2.f233640e = chatRoomListView.f130500f2;
            aVar2.f233639d = chatRoomListView.Y1.getString(R.string.fou);
        }
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
        if (iIndexOf2 >= 0) {
            notifyItemChanged(iIndexOf2);
        }
    }

    public synchronized void x(List list) {
        if (list != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f130773d);
            LinkedList linkedList2 = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList2.add(new fu2.a(2, (MyChatroomInfo) it.next()));
            }
            int iIndexOf = ((CopyOnWriteArrayList) this.f130773d).indexOf(this.f130774e);
            int iIndexOf2 = ((CopyOnWriteArrayList) this.f130773d).indexOf(this.f130775f);
            if (iIndexOf2 < 0) {
                iIndexOf2 = ((CopyOnWriteArrayList) this.f130773d).size();
            }
            if (list.size() == 0) {
                ((CopyOnWriteArrayList) this.f130773d).removeAll(((CopyOnWriteArrayList) this.f130773d).subList(0, iIndexOf2));
            } else {
                if (iIndexOf < 0) {
                    ((CopyOnWriteArrayList) this.f130773d).add(0, this.f130774e);
                    ((CopyOnWriteArrayList) this.f130773d).addAll(1, linkedList2);
                } else {
                    ((CopyOnWriteArrayList) this.f130773d).removeAll(((CopyOnWriteArrayList) this.f130773d).subList(1, iIndexOf2));
                    ((CopyOnWriteArrayList) this.f130773d).addAll(1, linkedList2);
                }
                if (!this.f130776g) {
                    this.f130776g = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("GroupNum", linkedList2.size());
                    } catch (JSONException unused) {
                    }
                    com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                    ChatRoomListView chatRoomListView = this.f130779m;
                    fVar.k(1001L, 0L, 1L, 0L, chatRoomListView.f130498d2, chatRoomListView.f130497c2, "", "", jSONObject.toString());
                }
            }
            androidx.recyclerview.widget.h0.a(new h0(this.f130779m, linkedList, this.f130773d), true).a(new i0(this));
            w();
        }
    }

    public synchronized void y(List list) {
        boolean z16;
        int iIndexOf = ((CopyOnWriteArrayList) this.f130773d).indexOf(this.f130775f);
        if (iIndexOf >= 0) {
            List list2 = this.f130773d;
            ((CopyOnWriteArrayList) list2).removeAll(((CopyOnWriteArrayList) list2).subList(iIndexOf, ((CopyOnWriteArrayList) list2).size()));
        }
        ChatRoomListView chatRoomListView = this.f130779m;
        chatRoomListView.h1(chatRoomListView.f130495a2);
        ((CopyOnWriteArrayList) this.f130773d).add(this.f130775f);
        w();
        if (x8.L0(list)) {
            z16 = false;
        } else {
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(new fu2.a(4, (ChatroomRecInfo) it.next()));
            }
            z16 = linkedList.size() != 0;
            ((CopyOnWriteArrayList) this.f130773d).addAll(linkedList);
            notifyDataSetChanged();
        }
        if (z16) {
            this.f130779m.f130495a2.a();
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            ChatRoomListView chatRoomListView2 = this.f130779m;
            fVar.k(1002L, 0L, 1L, 0L, chatRoomListView2.f130498d2, chatRoomListView2.f130497c2, "", "", "");
        } else {
            View view = this.f130779m.f130495a2.f130487n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ChatRoomListView chatRoomListView3 = this.f130779m;
        chatRoomListView3.addFooterView(chatRoomListView3.f130495a2);
    }
}
