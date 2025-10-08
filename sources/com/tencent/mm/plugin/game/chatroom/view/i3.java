package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class i3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public int f130759d = 0;

    /* renamed from: e */
    public List f130760e = new LinkedList();

    /* renamed from: f */
    public final List f130761f = new LinkedList();

    /* renamed from: g */
    public final Map f130762g = new ConcurrentHashMap();

    /* renamed from: h */
    public final Map f130763h = new ConcurrentHashMap();

    /* renamed from: i */
    public final Set f130764i = new HashSet();

    /* renamed from: m */
    public final bu2.h f130765m = new bu2.h();

    /* renamed from: n */
    public final Set f130766n = new HashSet();

    /* renamed from: o */
    public final List f130767o = new ArrayList();

    /* renamed from: p */
    public boolean f130768p = false;

    /* renamed from: q */
    public long f130769q = -1;

    /* renamed from: r */
    public final /* synthetic */ GameChatListView f130770r;

    public i3(GameChatListView gameChatListView) {
        this.f130770r = gameChatListView;
    }

    public static boolean v(i3 i3Var, ChatroomMsgPack chatroomMsgPack) {
        if (chatroomMsgPack != null) {
            du2.h hVar = i3Var.f130770r.f130563k2;
            if (hVar != null) {
                String str = chatroomMsgPack.from_username;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                String str2 = ((hu2.e) hVar).field_userName;
                if (str.equals(str2 != null ? str2 : "")) {
                    return true;
                }
            }
        } else {
            i3Var.getClass();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x022b A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x025f A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ac A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02b2 A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c0 A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02c4 A[Catch: all -> 0x02ea, TryCatch #0 {, blocks: (B:131:0x000c, B:142:0x002e, B:134:0x0013, B:135:0x0017, B:137:0x001d, B:143:0x0031, B:145:0x0039, B:148:0x0041, B:153:0x004b, B:155:0x0050, B:160:0x005a, B:161:0x005c, B:163:0x006b, B:167:0x0075, B:170:0x007f, B:172:0x0087, B:177:0x00c2, B:210:0x020c, B:212:0x022b, B:214:0x0231, B:216:0x023b, B:218:0x025f, B:219:0x026d, B:225:0x028d, B:227:0x0295, B:229:0x02ac, B:230:0x02ae, B:232:0x02b2, B:233:0x02b8, B:235:0x02c0, B:237:0x02d9, B:236:0x02c4, B:178:0x00d1, B:179:0x0104, B:181:0x010c, B:184:0x0122, B:186:0x0128, B:187:0x0140, B:188:0x0149, B:190:0x016d, B:191:0x0176, B:193:0x0194, B:194:0x019b, B:195:0x01ad, B:197:0x01b3, B:198:0x01b8, B:200:0x01c2, B:202:0x01cd, B:204:0x01ef, B:206:0x01f5, B:203:0x01d0, B:207:0x0200, B:208:0x0206), top: B:243:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void w(com.tencent.mm.plugin.game.chatroom.view.i3 r16, java.util.List r17, int r18, long r19, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.i3.w(com.tencent.mm.plugin.game.chatroom.view.i3, java.util.List, int, long, java.util.List):void");
    }

    public final long A() {
        long j16 = this.f130769q;
        if (j16 != -1) {
            return j16;
        }
        for (int size = this.f130760e.size() - 1; size >= 1; size--) {
            long j17 = ((ChatroomMsgPack) this.f130760e.get(size)).seq;
            GameChatListView gameChatListView = this.f130770r;
            if (j17 > gameChatListView.f130566n2 && ((ChatroomMsgPack) this.f130760e.get(size - 1)).seq <= gameChatListView.f130566n2) {
                return ((ChatroomMsgPack) this.f130760e.get(size)).seq;
            }
        }
        return this.f130769q;
    }

    public final String C(List list) {
        StringBuffer stringBuffer = new StringBuffer("[");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((ChatroomMsgPack) it.next()).seq);
            stringBuffer.append(",");
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public final void F(List list, List list2) {
        GameChatListView gameChatListView = this.f130770r;
        if (gameChatListView.f130558f2 == 1) {
            long j16 = 0;
            long j17 = Database.DictDefaultMatchValue;
            for (int i16 = 0; i16 < list.size(); i16++) {
                long j18 = ((ChatroomMsgPack) list.get(i16)).seq;
                if (j18 > j16) {
                    j16 = j18;
                }
                if (j18 < j17) {
                    j17 = j18;
                }
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) it.next();
                if (chatroomMsgPack.channel_id == gameChatListView.f130558f2) {
                    if (!gameChatListView.f130564l2 && list.size() != 0) {
                        long j19 = chatroomMsgPack.seq;
                        if (j19 < j17 || j19 > j16) {
                        }
                    }
                    list.add(chatroomMsgPack);
                } else {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (chatroomMsgPack.seq == ((ChatroomMsgPack) it5.next()).seq) {
                                it5.remove();
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void G(long j16) {
        for (k3 k3Var : this.f130770r.A2) {
            if (k3Var.f130796a.seq == j16) {
                k3Var.f130797b = true;
                return;
            }
        }
    }

    public final List H(List list, List list2) {
        MsgOptions msgOptions;
        ArrayList arrayList = new ArrayList();
        if (!x8.L0(list) && !x8.L0(list2)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) it.next();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    ChatroomMsgPack chatroomMsgPack2 = (ChatroomMsgPack) it5.next();
                    if (chatroomMsgPack.seq == chatroomMsgPack2.seq && ((msgOptions = chatroomMsgPack2.msg_options) == null || msgOptions.cli_local_data == null)) {
                        list2.set(list2.indexOf(chatroomMsgPack2), chatroomMsgPack);
                        arrayList.add(Long.valueOf(chatroomMsgPack.seq));
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void I(String str, int i16) {
        MsgOptions msgOptions;
        com.tencent.mm.protobuf.g gVar;
        if (!x8.K0(str) && ((ConcurrentHashMap) this.f130762g).containsKey(str)) {
            ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) ((ConcurrentHashMap) this.f130762g).get(str);
            int iIndexOf = this.f130760e.indexOf(chatroomMsgPack);
            if (iIndexOf >= 0 && (msgOptions = chatroomMsgPack.msg_options) != null && (gVar = msgOptions.cli_local_data) != null) {
                long jB = rj.u.b(gVar.g());
                on0.l lVar = bu2.y.f18087a;
                MsgOptions msgOptions2 = chatroomMsgPack.msg_options;
                long j16 = i16 | (((int) ((jB >> 4) & (-1))) << 4);
                byte[] bArr = new byte[8];
                for (int i17 = 0; i17 < 8; i17++) {
                    bArr[i17] = (byte) (j16 >> (i17 * 8));
                }
                byte[] bArr2 = new byte[8];
                for (int i18 = 0; i18 < 8; i18++) {
                    bArr2[i18] = bArr[7 - i18];
                }
                msgOptions2.cli_local_data = new com.tencent.mm.protobuf.g(bArr2, 0, 8);
                this.f130760e.set(iIndexOf, chatroomMsgPack);
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public void J() {
        HashSet hashSet = (HashSet) this.f130764i;
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "updateUserStateInViewScope size:%d", Integer.valueOf(hashSet.size()));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            lu2.x xVar = (lu2.x) it.next();
            ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
            if (chatroomMsgPack != null) {
                MsgContent msgContent = chatroomMsgPack.msg_content;
            }
            GameChatListView gameChatListView = this.f130770r;
            Map map = gameChatListView.f130556d2;
            if (map != null) {
                HashMap map2 = (HashMap) xVar.T;
                map2.clear();
                map2.putAll(map);
            }
            xVar.V = gameChatListView.f130562j2;
            xVar.A();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f130760e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) this.f130760e.get(i16);
        return bu2.x.a(chatroomMsgPack.msg_type, chatroomMsgPack.msg_sub_type);
    }

    /* JADX WARN: Removed duplicated region for block: B:310:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x04da  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r38, int r39) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.i3.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.h3 onCreateViewHolder(android.view.ViewGroup r8, int r9) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r7 = this;
            com.tencent.mm.plugin.game.chatroom.view.GameChatListView r0 = r7.f130770r
            android.content.Context r0 = r0.Z1
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 2131496899(0x7f0c0fc3, float:1.8617376E38)
            r2 = 0
            android.view.View r8 = r0.inflate(r1, r8, r2)
            java.lang.String r0 = "GameChatRoom.GameChatItemVH"
            java.util.Map r1 = bu2.x.f18086a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r3)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 != 0) goto L28
            lu2.x r0 = new lu2.x
            r0.<init>(r8, r9)
            goto L89
        L28:
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.Class<android.view.View> r5 = android.view.View.class
            r4[r2] = r5     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            r6 = 1
            r4[r6] = r5     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            r1.setAccessible(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            r3[r2] = r8     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            r3[r6] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            java.lang.Object r1 = r1.newInstance(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            lu2.x r1 = (lu2.x) r1     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.InstantiationException -> L5c java.lang.IllegalAccessException -> L6b java.lang.NoSuchMethodException -> L7a
            r0 = r1
            goto L89
        L4d:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "err_4:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
            goto L88
        L5c:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "err_3:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
            goto L88
        L6b:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "err_2:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
            goto L88
        L7a:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "err_1:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
        L88:
            r0 = 0
        L89:
            if (r0 != 0) goto L90
            lu2.x r0 = new lu2.x
            r0.<init>(r8, r9)
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.i3.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.h3");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(androidx.recyclerview.widget.h3 h3Var) {
        lu2.x xVar = (lu2.x) h3Var;
        ((HashSet) this.f130764i).remove(xVar);
        super.onViewRecycled(xVar);
    }

    public final void x(int i16, boolean z16, boolean z17) {
        if (this.f130770r.f130558f2 == 0) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            e3 e3Var = new e3(this, i16, z16, z17);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(e3Var, 200L, false);
        }
    }

    public final void y(int i16) {
        if (i16 == 1) {
            GameChatListView gameChatListView = this.f130770r;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(gameChatListView, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            gameChatListView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(gameChatListView, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            return;
        }
        if (i16 == 2) {
            GameChatListView gameChatListView2 = this.f130770r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(gameChatListView2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            gameChatListView2.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(gameChatListView2, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        GameChatListView gameChatListView3 = this.f130770r;
        if (i16 == 3) {
            if (gameChatListView3.Y1.getItemCount() > 0) {
                int itemCount = gameChatListView3.Y1.getItemCount() - 1;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(itemCount));
                Collections.reverse(arrayList3);
                ie0.a.d(gameChatListView3, arrayList3.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                gameChatListView3.Z0(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(gameChatListView3, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                return;
            }
            return;
        }
        if (i16 == 4 && gameChatListView3.Y1.getItemCount() > 0) {
            int itemCount2 = gameChatListView3.Y1.getItemCount() - 1;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(itemCount2));
            Collections.reverse(arrayList4);
            ie0.a.d(gameChatListView3, arrayList4.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            gameChatListView3.b1(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(gameChatListView3, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$GameChatRoomAdapter", "doScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
