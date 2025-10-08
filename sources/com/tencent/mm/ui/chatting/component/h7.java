package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.repairer.config.chatting.RepairerConfigUseNewDraftNotify;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

@ym.c(exportInterface = hx4.u1.class)
/* loaded from: classes7.dex */
public class h7 extends a implements hx4.u1 {

    /* renamed from: g */
    public String f187485g;

    /* renamed from: i */
    public String f187487i;

    /* renamed from: m */
    public long f187488m;

    /* renamed from: o */
    public String f187490o;

    /* renamed from: r */
    public final Boolean f187493r;

    /* renamed from: s */
    public Boolean f187494s;

    /* renamed from: t */
    public ln4.a f187495t;

    /* renamed from: u */
    public final at4.a f187496u;

    /* renamed from: v */
    public i7 f187497v;

    /* renamed from: e */
    public boolean f187483e = false;

    /* renamed from: f */
    public boolean f187484f = false;

    /* renamed from: h */
    public boolean f187486h = false;

    /* renamed from: n */
    public long f187489n = -1;

    /* renamed from: p */
    public wn4.e f187491p = null;

    /* renamed from: q */
    public wn4.e f187492q = null;

    public h7() {
        this.f187493r = Boolean.valueOf(qy1.d.g().c(new RepairerConfigUseNewDraftNotify()) == 1);
        this.f187494s = Boolean.FALSE;
        this.f187495t = null;
        this.f187496u = new at4.a() { // from class: com.tencent.mm.ui.chatting.component.h7$$a
            /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
            @Override // at4.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onChanged(java.lang.Object r8) {
                /*
                    r7 = this;
                    l73.d r8 = (l73.d) r8
                    com.tencent.mm.ui.chatting.component.h7 r0 = r7.f187498d
                    r0.getClass()
                    java.lang.String r1 = r8.f296393b
                    nx4.c r2 = r0.f186947d
                    java.lang.String r2 = r2.v()
                    boolean r1 = com.tencent.mm.sdk.platformtools.x8.D0(r1, r2)
                    if (r1 == 0) goto L9d
                    nx4.c r1 = r0.f186947d
                    com.tencent.mm.ui.chatting.BaseChattingUIFragment r1 = r1.f315264l
                    java.lang.String r1 = r1.f186524e
                    java.lang.String r2 = r8.f296395d
                    boolean r1 = com.tencent.mm.sdk.platformtools.x8.D0(r2, r1)
                    if (r1 != 0) goto L9d
                    ln4.a r1 = r0.f187495t
                    r2 = 0
                    ln4.a r3 = r8.f296394c
                    if (r3 != 0) goto L2d
                    if (r1 != 0) goto L2d
                    goto L70
                L2d:
                    if (r3 == 0) goto L72
                    if (r1 != 0) goto L32
                    goto L72
                L32:
                    java.lang.String r4 = r3.k()
                    java.lang.String r5 = r1.k()
                    boolean r4 = com.tencent.mm.sdk.platformtools.x8.m(r4, r5)
                    if (r4 == 0) goto L72
                    ln4.c r4 = r3.m()
                    if (r4 == 0) goto L4f
                    long r4 = r4.k()
                    java.lang.Long r4 = java.lang.Long.valueOf(r4)
                    goto L50
                L4f:
                    r4 = r2
                L50:
                    ln4.c r5 = r1.m()
                    if (r5 == 0) goto L5f
                    long r5 = r5.k()
                    java.lang.Long r5 = java.lang.Long.valueOf(r5)
                    goto L60
                L5f:
                    r5 = r2
                L60:
                    boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
                    if (r4 == 0) goto L72
                    boolean r4 = r3.p()
                    boolean r1 = r1.p()
                    if (r4 != r1) goto L72
                L70:
                    r1 = 0
                    goto L73
                L72:
                    r1 = 1
                L73:
                    if (r1 == 0) goto L9d
                    java.lang.Boolean r8 = java.lang.Boolean.TRUE
                    r0.f187494s = r8
                    r0.l0(r3)
                    r0.f187495t = r3
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r1 = "draft info changed,will reset draft ui when next resume,new draft is "
                    r8.<init>(r1)
                    ln4.a r0 = r0.f187495t
                    if (r0 != 0) goto L8c
                    java.lang.String r0 = "null"
                    goto L90
                L8c:
                    java.lang.String r0 = r0.toString()
                L90:
                    r8.append(r0)
                    java.lang.String r8 = r8.toString()
                    java.lang.String r0 = "MicroMsg.ChattingUI.DraftComponent"
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r2)
                    goto La0
                L9d:
                    r8.toString()
                La0:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.h7$$a.onChanged(java.lang.Object):void");
            }
        };
        this.f187497v = i7.hide;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        ((at4.g) ((oh5.n) l73.c.f296390a.b().f182645b).getValue()).removeObserver(this.f187496u);
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        if (this.f187493r.booleanValue()) {
            ((at4.g) ((oh5.n) l73.c.f296390a.b().f182645b).getValue()).uiObserve(this.f186947d.f315264l, this.f187496u);
        }
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (i16 == 212) {
            if (intent == null) {
                return;
            }
            hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
            String stringExtra = intent.getStringExtra("select_raw_user_name");
            String stringExtra2 = intent.getStringExtra("Select_Conv_User");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                ((LinkedList) ((n8) k0Var).f187816e.T.f180051c).add("");
                this.f187483e = false;
                return;
            }
            n8 n8Var = (n8) k0Var;
            ((LinkedList) n8Var.f187816e.T.f180051c).add(stringExtra2);
            n8Var.f187816e.q(this.f186947d.v(), stringExtra, stringExtra2);
            this.f187483e = true;
            n8Var.r0();
            return;
        }
        if (i16 == 229 && intent != null) {
            com.tencent.mm.storage.e2 e2VarG0 = ((com.tencent.mm.storage.f2) nt0.n8.b().m()).G0(this.f186947d.v());
            hx4.k0 k0Var2 = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
            String stringExtra3 = intent.getStringExtra("KSelectUserList");
            String[] strArrSplit = stringExtra3.split(",");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "update at Someone record from chatroom", null);
            ((c90.d) ((d90.s0) bv4.n0.c(d90.s0.class))).aa(this.f186947d.v(), stringExtra3);
            for (String str : strArrSplit) {
                String string = str.equals("notify@all") ? this.f186947d.q().getString(R.string.a6j, "") : nt0.b2.r(e2VarG0, str, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "atSomeOne username:%s, DisplayName:%s", str, string);
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    ((LinkedList) ((n8) k0Var2).f187816e.T.f180051c).add("");
                } else {
                    n8 n8Var2 = (n8) k0Var2;
                    ((LinkedList) n8Var2.f187816e.T.f180051c).add(string);
                    n8Var2.f187816e.q(this.f186947d.v(), str, string);
                    this.f187483e = true;
                }
            }
            ((n8) k0Var2).r0();
        }
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        n8 n8Var = (n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class));
        this.f187485g = n8Var.f187816e.getLastText();
        this.f187488m = n8Var.f187816e.getLastQuoteMsgId();
        this.f187491p = n8Var.f187816e.getLastPartialQuoteText();
        this.f187490o = n8Var.f187816e.getLastQuoteMsgTalker();
        i0();
    }

    @Override // ym.d
    public boolean a0(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 67) {
            hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
            if (keyEvent.getAction() == 0) {
                if (((n8) k0Var).f187816e.getCharAtCursor() == '\u2005') {
                    this.f187484f = true;
                } else {
                    this.f187484f = false;
                }
            }
            if (keyEvent.getAction() == 1 && this.f187484f) {
                this.f187484f = false;
                ChatFooter chatFooter = ((n8) k0Var).f187816e;
                String strV = this.f186947d.v();
                int selectionStart = chatFooter.getSelectionStart();
                String strSubstring = chatFooter.getLastText().substring(0, selectionStart);
                int iLastIndexOf = strSubstring.lastIndexOf(64);
                if (iLastIndexOf < strSubstring.length() && iLastIndexOf >= 0) {
                    chatFooter.setLastText(strSubstring.substring(0, iLastIndexOf) + chatFooter.getLastText().substring(selectionStart));
                    chatFooter.f179719m.setSelection(iLastIndexOf);
                    int i17 = 0;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strSubstring)) {
                        int i18 = -1;
                        while (true) {
                            int iIndexOf = strSubstring.indexOf(8197, i18);
                            if (iIndexOf == -1) {
                                break;
                            }
                            i18 = iIndexOf + 1;
                            i17++;
                        }
                        i17++;
                    }
                    com.tencent.mm.pluginsdk.ui.chat.i4 i4Var = chatFooter.T;
                    LinkedList linkedList = (LinkedList) i4Var.f180053e.get(strV);
                    String strSubstring2 = strSubstring.substring(iLastIndexOf + 1, selectionStart);
                    if (linkedList != null && linkedList.size() >= i17) {
                        int i19 = i17 - 1;
                        if (((HashMap) linkedList.get(i19)).containsKey(strSubstring2)) {
                            linkedList.remove(i19);
                            i4Var.f180053e.put(strV, linkedList);
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean b(String str, Long l16) {
        if (l16 == null || l16.longValue() <= 0) {
            return false;
        }
        if (sn0.g0.S1(str, l16.longValue()) != null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.DraftComponent", "checkQuoteMsgIdValid msgInfo is null, quoteMsgId:%d", l16);
        return false;
    }

    public void i0() {
        int length;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v())) {
            return;
        }
        n8 n8Var = (n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class));
        if (n8Var.f187816e != null) {
            boolean z16 = true;
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f187485g) && this.f187488m == 0) {
                String str = this.f187485g;
                String lastText = n8Var.f187816e.getLastText();
                if (str != lastText && (str == null || lastText == null || !str.equals(lastText))) {
                    z16 = false;
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "clear footer last text", null);
                    n8Var.f187816e.setLastText(this.f187485g);
                }
                if (n8Var.f187816e.getLastQuoteMsgId() != this.f187488m) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "clear footer last quote msg", null);
                    n8Var.f187816e.J0(this.f187490o, this.f187488m, null);
                }
                if (((jd) ((hx4.t0) this.f186947d.f315255c.a(hx4.t0.class))).f187607e) {
                    n8Var.f187816e.setHint(this.f186947d.q().getString(R.string.b6o));
                    return;
                } else if (n8Var.f187816e.getIsVoiceInputPanleShow()) {
                    n8Var.D0();
                    return;
                } else {
                    k0();
                    return;
                }
            }
            boolean z17 = n8Var.f187816e.getMode() == 1 && com.tencent.mm.sdk.platformtools.x8.K0(n8Var.f187823o);
            boolean z18 = ((tg) ((hx4.l1) this.f186947d.f315255c.a(hx4.l1.class))).f188144g;
            if (!z17 || z18) {
                k0();
            } else {
                j0();
            }
            n8Var.f187816e.J0(this.f187490o, this.f187488m, this.f187491p);
            boolean z19 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187076s;
            if ((this.f186947d.A() || z19) && this.f187483e) {
                this.f187483e = false;
                List<String> atSomebodyList = n8Var.f187816e.getAtSomebodyList();
                if (atSomebodyList != null && atSomebodyList.size() > 0) {
                    int insertPos = n8Var.f187816e.getInsertPos();
                    if (insertPos > this.f187485g.length()) {
                        insertPos = this.f187485g.length();
                    }
                    String strSubstring = this.f187485g.substring(0, insertPos);
                    int i16 = insertPos;
                    int i17 = 0;
                    for (String str2 : atSomebodyList) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            if (i17 > 0) {
                                strSubstring = strSubstring + "@" + str2 + '\u2005';
                                length = str2.length() + 2;
                            } else {
                                strSubstring = strSubstring + str2 + '\u2005';
                                length = str2.length() + 1;
                            }
                            i16 += length;
                        }
                        i17++;
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strSubstring);
                    String str3 = this.f187485g;
                    sb6.append(str3.substring(insertPos, str3.length()));
                    String string = sb6.toString();
                    n8Var.f187816e.setLastContent(string);
                    n8Var.f187816e.K0(string, i16, false);
                    ((LinkedList) n8Var.f187816e.T.f180051c).clear();
                    j0();
                }
            } else {
                n8Var.f187816e.setLastContent(this.f187485g);
                n8Var.f187816e.setLastText(this.f187485g);
                if (this.f187493r.booleanValue()) {
                    if ((!com.tencent.mm.sdk.platformtools.x8.K0(this.f187485g) || this.f187488m != 0) && com.tencent.mm.sdk.platformtools.x8.K0(n8Var.f187823o)) {
                        n8Var.B0();
                        if (!z18) {
                            this.f186947d.I(true, true, false);
                        }
                    }
                } else if ((!com.tencent.mm.sdk.platformtools.x8.K0(this.f187485g) || this.f187488m != 0) && !z18 && com.tencent.mm.sdk.platformtools.x8.K0(n8Var.f187823o)) {
                    n8Var.B0();
                    this.f186947d.I(true, true, false);
                }
            }
            n8Var.D0();
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f187485g) || !this.f187486h) {
                return;
            }
            y6 y6Var = (y6) ((hx4.c0) this.f186947d.f315255c.a(hx4.c0.class));
            y6Var.f188368o = true;
            iw0.i iVar = y6Var.f188365i;
            if (iVar != null) {
                iVar.f273169p = true;
                SpeechInputLayout speechInputLayout = iVar.f273156c;
                if (speechInputLayout != null) {
                    speechInputLayout.d(1);
                }
            }
        }
    }

    public final void j0() {
        hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
        if (((n8) k0Var).f187816e == null) {
            return;
        }
        ChatFooter chatFooter = ((n8) k0Var).f187816e;
        chatFooter.getClass();
        chatFooter.postDelayed(new com.tencent.mm.pluginsdk.ui.chat.d3(chatFooter), 500L);
    }

    public final void k0() {
        hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
        if (((n8) k0Var).f187816e == null) {
            return;
        }
        boolean z16 = this.f187497v == i7.show;
        ChatFooter chatFooter = ((n8) k0Var).f187816e;
        chatFooter.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "withoutLastText: ", null);
        chatFooter.h0();
        chatFooter.w0(z16);
    }

    public final void l0(ln4.a aVar) {
        if (aVar == null) {
            this.f187485g = "";
            this.f187487i = "";
            this.f187486h = false;
            this.f187488m = 0L;
            this.f187489n = 0L;
            this.f187490o = "";
            this.f187491p = null;
            this.f187492q = null;
            return;
        }
        String strK = aVar.k();
        this.f187485g = strK;
        this.f187487i = strK;
        this.f187486h = aVar.p();
        if (aVar.m() == null) {
            this.f187488m = 0L;
            this.f187489n = 0L;
            this.f187490o = "";
            this.f187491p = null;
            this.f187492q = null;
            return;
        }
        long jK = aVar.m().k();
        this.f187488m = jK;
        this.f187489n = jK;
        this.f187490o = aVar.m().m();
        wn4.e eVarO = aVar.m().o();
        this.f187491p = eVarO;
        this.f187492q = eVarO;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (this.f187494s.booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "will reset draft to ui", null);
            this.f187494s = Boolean.FALSE;
            i0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:374:0x067f  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.h7.x():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        String str;
        String str2;
        String str3;
        this.f187494s = Boolean.FALSE;
        this.f187497v = i7.hide;
        if (this.f186947d.s() != null) {
            ln4.a aVar = new ln4.a();
            sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
            String strV = this.f186947d.v();
            ww.m mVar2 = (ww.m) mVar;
            mVar2.getClass();
            ln4.a aVarAa = mVar2.aa(strV);
            LinkedList linkedListO = aVarAa != null ? aVarAa.o() : null;
            if (linkedListO != null) {
                aVar.t(linkedListO);
            }
            com.tencent.mm.ui.chatting.component.biz.a aVar2 = (com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class));
            if (aVar2.f187075r) {
                aVar.r(bu0.x2.Fa().R0(aVar2.o0()).field_editingMsg);
            } else {
                str = "";
                if (((w2) ((hx4.r) this.f186947d.f315255c.a(hx4.r.class))).t()) {
                    pp2.k5 k5Var = (pp2.k5) bv4.n0.c(pp2.k5.class);
                    String strV2 = this.f186947d.v();
                    ((com.tencent.mm.plugin.finder.service.w1) k5Var).getClass();
                    if (!(strV2.length() == 0)) {
                        if (!com.tencent.mm.storage.d3.O3(strV2)) {
                            throw new RuntimeException("sessionId[" + strV2 + "] is not session");
                        }
                        String str4 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc().O0(strV2).field_editingMsg;
                        if (str4 != null) {
                            str = str4;
                        }
                    }
                    aVar.r(str);
                } else if (((u3) ((hx4.v) this.f186947d.f315255c.a(hx4.v.class))).s()) {
                    dw2.a0 a0Var = (dw2.a0) bv4.n0.c(dw2.a0.class);
                    String strV3 = this.f186947d.v();
                    ((iw2.q) a0Var).getClass();
                    if (com.tencent.mm.storage.d3.T3(strV3)) {
                        z = true;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
                    }
                    if (z && (str3 = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya().G0(strV3).field_editingMsg) != null) {
                        str = str3;
                    }
                    aVar.r(str);
                } else if (((r6) ((hx4.b0) this.f186947d.f315255c.a(hx4.b0.class))).E()) {
                    s44.x0 x0Var = (s44.x0) bv4.n0.c(s44.x0.class);
                    String strV4 = this.f186947d.v();
                    ((b54.a0) x0Var).getClass();
                    if (!(strV4.length() == 0) && (str2 = e54.x.f218689d.n().G0(strV4).field_editingMsg) != null) {
                        str = str2;
                    }
                    aVar.r(str);
                } else if (aVar2.w0()) {
                    String str5 = rj1.z0.fa().O0(this.f186947d.v()).field_editingMsg;
                    aVar.r(str5 != null ? str5 : "");
                } else {
                    com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
                    if (p3VarP != null) {
                        if (this.f187493r.booleanValue()) {
                            ln4.a aVarA = l73.c.f296390a.a(this.f186947d.v());
                            if (aVarA != null) {
                                aVar = aVarA;
                            } else {
                                aVar.r(p3VarP.J0());
                                aVar.u(p3VarP.k2().booleanValue());
                                if (p3VarP.K0() != 0) {
                                    ln4.c cVar = new ln4.c();
                                    cVar.p(p3VarP.K0());
                                    cVar.r(p3VarP.l1());
                                    cVar.s(p3VarP.l2());
                                    aVar.s(cVar);
                                }
                            }
                        } else {
                            aVar.r(p3VarP.J0());
                            aVar.u(p3VarP.k2().booleanValue());
                            if (p3VarP.K0() != 0) {
                                ln4.c cVar2 = new ln4.c();
                                cVar2.p(p3VarP.K0());
                                cVar2.r(p3VarP.l1());
                                cVar2.s(p3VarP.l2());
                                aVar.s(cVar2);
                            }
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DraftComponent", "doCreate draft info is %s", aVar);
            this.f187495t = aVar;
            l0(aVar);
        }
    }
}
